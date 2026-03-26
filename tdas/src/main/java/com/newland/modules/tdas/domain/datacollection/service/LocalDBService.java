package com.newland.modules.tdas.domain.datacollection.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.google.gson.Gson;
import com.newland.modules.alarmapi.dto.alarm.ReportDataDto;
import com.newland.modules.alarmapi.dto.alarm.strategy.TargetTagsDto;
import com.newland.modules.alarmapi.enums.AlarmModelEnum;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.geoapi.dto.LocationDto;
import com.newland.modules.managementapi.domain.device.model.DeviceUpdateEntity;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevMonthDao;
import com.newland.modules.tdas.domain.datacenter.dao.SystemParameterDao;
import com.newland.modules.tdas.domain.datacenter.model.StatisticApp;
import com.newland.modules.tdas.domain.datacenter.model.StatisticDev;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;
import com.newland.modules.tdas.domain.datacenter.service.SystemParameterService;
import com.newland.modules.tdas.domain.datacollection.dao.StatusDeviceDao;
import com.newland.modules.tdas.domain.datacollection.entity.*;
import com.newland.modules.tdas.domain.datacollection.entity.annotation.DevStatusAnnotation;
import com.newland.modules.tdas.domain.datacollection.entity.format.DevStatusFormatFactory;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.feign.geo.RemoteGeoApi;
import com.newland.modules.tdas.feign.statistic.RemoteStatisticsReportApi;
import com.newland.modules.tdas.feign.terminal.RemoteDeviceApi;
import com.newland.modules.tdas.feign.terminal.RemoteEstateDeviceApi;
import com.newland.springcloud.rocketmq.starter.properties.GeoConsumerProperties;
import org.apache.commons.lang3.StringUtils;
import org.apache.rocketmq.client.apis.producer.SendReceipt;
import org.apache.rocketmq.client.core.RocketMQClientTemplate;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.fty.web.base.exception.AppBizException;
import org.fty.web.base.util.JacksonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

@Service("localDBService")
public class LocalDBService {

    private static Logger log = LoggerFactory.getLogger(LocalDBService.class);
    public static final DateTimeFormatter FMT_DAY_SHORT = DateTimeFormatter.ofPattern("yyyyMMdd");

    @Autowired
    private RemoteGeoApi remoteGeoApi;

    @Autowired
    private RemoteEstateDeviceApi remoteEstateDeviceApi;

    @Autowired
    private RemoteDeviceApi remoteDeviceApi;

    @Autowired
    private StatusDeviceDao statusDeviceDao;

    @Autowired
    private StatisticDevDao statisticDevDao;

    @Autowired
    private StatisticAppDao statisticAppDao;

    @Autowired
    private StatisticDevMonthDao statisticDevMonthDao;
    @Autowired
    private RemoteStatisticsReportApi remoteStatisticsReportApi;
    @Autowired
    private DeviceOnlineHourDetailService deviceOnlineHourDetailService;
    @Autowired
    private SystemParameterDao systemParameterDao;
    @Autowired
    private SystemParameterService systemParameterService;

    @Autowired
    private DistributedLockHandler distributedLockHandler;

    @Autowired(required = false)
    private RocketMQClientTemplate rocketMQClientTemplate;

    @Value("${message-queue.enable:false}")
    private boolean mqEnable;

    @Autowired
    private GeoConsumerProperties geoConsumerProperties;

    @Autowired
    private MqPublishService mqPublishService;
    /**
     * 发送定位信息
     *
     * @param latLng
     * @param sn
     * @param oid
     */
    private void sendGeoLocation(Item latLng, String sn, String oid, DeviceBindEntity deviceBindEntity) {
        if (Objects.isNull(latLng)) {
            return;
        }
        LatLngEntity latLngEntity = JacksonUtil.str2Obj(latLng.getValue(), new TypeReference<LatLngEntity>() {
        });

        if (latLngEntity == null || StringUtils.isBlank(latLngEntity.getLat())
                || StringUtils.isBlank(latLngEntity.getLng())) {
            return;
        }
        LocationDto locationDto = new LocationDto();
        locationDto.setLat(Double.parseDouble(latLngEntity.getLat()));
        locationDto.setLng(Double.parseDouble(latLngEntity.getLng()));
        locationDto.setOid(oid);
        locationDto.setSn(sn);
        locationDto.setSource("toms");
        locationDto.setOrgId(deviceBindEntity.getOrgId());
        locationDto.setOperatorId(deviceBindEntity.getOperatorId());
        try {
            if (log.isDebugEnabled()) {
                log.debug("send message to geo:" + new Gson().toJson(locationDto));
            }
            //todo 用MQ来发送数据
            if (Objects.nonNull(rocketMQClientTemplate) && mqEnable){
                rocketMQClientTemplate.asyncSendNormalMessage(
                        geoConsumerProperties.locationTarget(),
//                    geoConsumerProperties.getTarget(geoConsumerProperties.getTagLocation()),
                        locationDto,
                        new CompletableFuture<SendReceipt>().whenCompleteAsync(
                                (sendReceipt, throwable) -> {
                                    log.info("MQ发送成功:{}" + sendReceipt.getMessageId().toString());
                                }
                        ));
            }else{
                remoteGeoApi.uploadLocation(locationDto);
            }
        } catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Send lat-lng fail", e));
        }

    }

    /**
     * 保存上传的记录
     *
     * @param oid
     * @param sn
     * @param content
     * @param dataFrom
     * @throws AppBizException
     */
    @Transactional
    public void saveRecord(String oid, String sn, String content, String dataFrom) throws AppBizException {
        DataObj dataObj = JacksonUtil.str2Obj(content, new TypeReference<DataObj>() {
        });
        if (dataObj == null) {
            log.error("上送数据转换失败: {}", StringUtils.defaultString(content));
            return;
        }
        if (StringUtils.isAnyBlank(dataObj.getOid(), dataObj.getSn())) {
            log.error("No sn or oid");
            return;
        }
        if (StringUtils.isAnyBlank(oid, sn)) {
            log.error("No sn or oid");
            return;
        }
        DeviceBindEntity deviceBindInfo = null;
        try {
            deviceBindInfo = remoteEstateDeviceApi.getDeviceBindInfo(sn, oid);
        } catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Does NOT find binding of device", e));
        }
        if (deviceBindInfo == null || deviceBindInfo.getOrgId() == null) {
            log.error("Does NOT find ORGID binding of device");
            return;
        }
        DataObj localData = filterData(dataObj);
        //提取定位信息，发送 地理围栏 服务
        Item latLng = DataObjUtil.fetchDeviceItem(dataObj, "LAT_LNG");
        sendGeoLocation(latLng, sn, oid, deviceBindInfo);

        Boolean lock = distributedLockHandler.tryLock(Const.DISTRIBUTED_LOCK_HEAD + dataObj.getOid()+dataObj.getSn(), Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
        if(!lock){
            log.debug("Operator[{}] device[{}] has sync data.",dataObj.getOid(),dataObj.getSn());
        }
        try {
            //存储终端状态
            StatusDevice statusDevice = saveStatusDevice(localData, deviceBindInfo);
            //保存终端统计状态项目
            StatisticDev statisticDev = saveStatisticDevice(localData, deviceBindInfo);
            // 存储终端上送所在的小时信息
            deviceOnlineHourDetailService.saveOnlineHourDetail(deviceBindInfo, oid, statusDevice.getLastUpdateTime());
            //保存应用统计数据
            saveStatisticApp(localData, deviceBindInfo, dataFrom);
            //保存系统参数
            systemParameterService.saveSystemParameter(dataObj, sn, oid, deviceBindInfo);

            //发送数据给预警平台
            sendStatisticReport(localData, statisticDev, statusDevice, deviceBindInfo);
        }finally {
            distributedLockHandler.freeLock(Const.DISTRIBUTED_LOCK_HEAD + dataObj.getOid()+dataObj.getSn());
        }


    }


    /**
     *
     * @param oid
     * @param sn
     * @param content
     * @param dataFrom
     * @param data
     */
    public void saveRecordAndNotify(String oid, String sn, String content, String dataFrom,String data) throws AppBizException{
        {
            DataObj dataObj = JacksonUtil.str2Obj(content, new TypeReference<DataObj>() {
            });
            if (dataObj == null) {
                log.error("上送数据转换失败: {}", StringUtils.defaultString(content));
                return;
            }
            if (StringUtils.isAnyBlank(dataObj.getOid(), dataObj.getSn())) {
                log.error("No sn or oid");
                return;
            }
            if (StringUtils.isAnyBlank(oid, sn)) {
                log.error("No sn or oid");
                return;
            }
            DeviceBindEntity deviceBindInfo = null;
            try {
                deviceBindInfo = remoteEstateDeviceApi.getDeviceBindInfo(sn, oid);
            } catch (Exception e) {
                log.error(NestedExceptionUtils.buildMessage("Does NOT find binding of device", e));
            }
            if (deviceBindInfo == null || deviceBindInfo.getOrgId() == null) {
                log.error("Does NOT find ORGID binding of device");
                return;
            }

            //将数据发送到MQ，Flink接收
            try {
                mqPublishService.sendTdasDataToFlink(data,oid,deviceBindInfo);
            } catch (Exception e) {
                log.error(NestedExceptionUtils.buildMessage("Tdas data pub to MQ faild", e));
            }


            DataObj localData = filterData(dataObj);
            //提取定位信息，发送 地理围栏 服务
            Item latLng = DataObjUtil.fetchDeviceItem(dataObj, "LAT_LNG");
            sendGeoLocation(latLng, sn, oid, deviceBindInfo);

            Boolean lock = distributedLockHandler.tryLock(Const.DISTRIBUTED_LOCK_HEAD + dataObj.getOid()+dataObj.getSn(), Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
            if(!lock){
                log.debug("Operator[{}] device[{}] has sync data.",dataObj.getOid(),dataObj.getSn());
            }
            try {
                //存储终端状态
                StatusDevice statusDevice = saveStatusDevice(localData, deviceBindInfo);
                //保存终端统计状态项目
                StatisticDev statisticDev = saveStatisticDevice(localData, deviceBindInfo);
                // 存储终端上送所在的小时信息
                deviceOnlineHourDetailService.saveOnlineHourDetail(deviceBindInfo, oid, statusDevice.getLastUpdateTime());
                //保存应用统计数据
                saveStatisticApp(localData, deviceBindInfo, dataFrom);
                //保存系统参数
                systemParameterService.saveSystemParameter(dataObj, sn, oid, deviceBindInfo);

                //发送数据给预警平台
                sendStatisticReport(localData, statisticDev, statusDevice, deviceBindInfo);
            }finally {
                distributedLockHandler.freeLock(Const.DISTRIBUTED_LOCK_HEAD + dataObj.getOid()+dataObj.getSn());
            }


        }
    }

    /**
     * 获取当前时区日期
     *
     * @return
     */
    private String zeroZoneDate() {
        LocalDateTime zeroZone = LocalDateTime.now();
        return zeroZone.format(FMT_DAY_SHORT);
    }

    /**
     * 保存终端统计状态项目
     *
     * @param dataObj
     */
    private StatisticDev saveStatisticDevice(DataObj dataObj, DeviceBindEntity deviceBindInfo) {
        String oid = dataObj.getOid();
        String sn = dataObj.getSn();
        if (StringUtils.isAnyBlank(oid, sn)) {
            log.error("No sn or oid");
            return null;
        }
        String collectDate = dataObj.getCollectionDate();

        if (StringUtils.isBlank(collectDate)) {
            collectDate = zeroZoneDate();
        }
//        String tableHash = Const.dayOddOrEvenFunc.apply(collectDate);
        int tableHash = DatabaseTableSplit.getTableIndex(oid);

        StatisticDev statisticDev;

        statisticDev = statisticDevDao.findStatisticDev(tableHash, oid, sn, collectDate);

        if (statisticDev == null) {
            //写表
            statisticDev = new StatisticDev();
            statisticDev.setOid(oid);
            statisticDev.setOrgId(deviceBindInfo.getOrgId());
            //若商户为空，则填值为-1
            statisticDev.setMerchantId(deviceBindInfo.getMerchantId() != null ? deviceBindInfo.getMerchantId() : -1L);
            //若代理商为空，则填值为-1
            statisticDev.setResellerId(-1L);
            statisticDev.setOs(deviceBindInfo.getOs());
            statisticDev.setModelCode(deviceBindInfo.getModelCode());
            statisticDev.setDevSn(sn);
            statisticDev.setOnlineStatus(1L);
            statisticDev.setCollectionDate(collectDate);
            statisticDev.setSwipCountFirst(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_SWIP_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setContactlessCountFirst(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_CONTACTLESS_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setContactCountFirst(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_CONTACT_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setPrintCountFirst(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "PRINT_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setPrintMetersCountFirst(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "PRINT_MITERS_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setSwipCountLast(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_SWIP_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setContactlessCountLast(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_CONTACTLESS_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setContactCountLast(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_CONTACT_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setPrintCountLast(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "PRINT_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setPrintMetersCountLast(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "PRINT_MITERS_COUNTS"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setDeviceUpTimeToday(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "DEVICE_UP_TIME_HISTORY"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            statisticDev.setDeviceUpTimeHistory(
                    Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "DEVICE_UP_TIME_HISTORY"))
                            .map(Item::getValue).map(Long::new).orElse(0L));
            getSimInfo(dataObj, statisticDev);
            statisticDevDao.saveStatisticDev(tableHash, statisticDev);
        } else {
            statisticDev.setOrgId(deviceBindInfo.getOrgId());
            long cardSwipeCounts = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_SWIP_COUNTS"))
                    .map(Item::getValue).map(Long::new).orElse(0L);
            //更新
            statisticDev.setSwipCountFirst(calFirstVal(statisticDev.getSwipCountFirst(), statisticDev.getSwipCountLast(), cardSwipeCounts));
            statisticDev.setSwipCountLast(cardSwipeCounts);
            long cardContactlessCounts = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_CONTACTLESS_COUNTS"))
                    .map(Item::getValue).map(Long::new).orElse(0L);
            statisticDev.setContactlessCountFirst(calFirstVal(statisticDev.getContactlessCountFirst(), statisticDev.getContactlessCountLast(), cardContactlessCounts));
            statisticDev.setContactlessCountLast(cardContactlessCounts);
            long cardContactCounts = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "CARD_CONTACT_COUNTS"))
                    .map(Item::getValue).map(Long::new).orElse(0L);
            statisticDev.setContactCountFirst(calFirstVal(statisticDev.getContactCountFirst(), statisticDev.getContactCountLast(), cardContactCounts));
            statisticDev.setContactCountLast(cardContactCounts);
            long printCounts = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "PRINT_COUNTS"))
                    .map(Item::getValue).map(Long::new).orElse(0L);
            statisticDev.setPrintCountFirst(calFirstVal(statisticDev.getPrintCountFirst(), statisticDev.getPrintCountLast(), printCounts));
            statisticDev.setPrintCountLast(printCounts);
            long printMitersCounts = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "PRINT_MITERS_COUNTS"))
                    .map(Item::getValue).map(Long::new).orElse(0L);
            statisticDev.setPrintMetersCountFirst(calFirstVal(statisticDev.getPrintMetersCountFirst(), statisticDev.getPrintMetersCountLast(), printMitersCounts));
            statisticDev.setPrintMetersCountLast(printMitersCounts);
            long deviceUpTimeHistory = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "DEVICE_UP_TIME_HISTORY"))
                    .map(Item::getValue).map(Long::new).orElse(0L);
            statisticDev.setDeviceUpTimeToday(calFirstVal(statisticDev.getDeviceUpTimeToday(), statisticDev.getDeviceUpTimeHistory(), deviceUpTimeHistory));
            statisticDev.setDeviceUpTimeHistory(deviceUpTimeHistory);
            getSimInfo(dataObj, statisticDev);
            statisticDevDao.updateStatisticDev(tableHash, statisticDev);
        }


        return statisticDev;
    }

    /**
     * 保存终端状态数据
     *
     * @param dataObj
     */
    private StatusDevice saveStatusDevice(DataObj dataObj, DeviceBindEntity deviceBindInfo) throws AppBizException {

        if (CollectionUtils.isEmpty(dataObj.getDevices())) {
            return null;
        }
        StatusDevice target = new StatusDevice();

        //先从库中取出数据，如果有
        StatusDevice oldData = statusDeviceDao.findDeviceStatus(dataObj.getSn(), dataObj.getOid());
        if (oldData == null) {
            target.setOid(dataObj.getOid());
            target.setDevSn(dataObj.getSn());
        } else {
            BeanUtils.copyProperties(oldData, target);
            target.setLastUpdateTime(oldData.getUpdEpochsecond());
        }

        target.setUpdEpochsecond(Instant.now().getEpochSecond());
        /**
         * 反射 DevStatus的属性，带有注解 DevStatusAnnotation 的字段，需要去上传的属性里寻找数据填充
         *
         */

        for (Field field : StatusDevice.class.getDeclaredFields()) {
            DevStatusAnnotation annotation = field.getAnnotation(DevStatusAnnotation.class);
            if (annotation != null) {
                Item item = DataObjUtil.fetchDeviceItem(dataObj, annotation.uploadItem());
                if (item != null) {
                    //对值做格式化处理，并设置到对应的属性中
                    Object val = Optional.ofNullable(DevStatusFormatFactory.getFormat(annotation.formatter()))
                            .map(format -> format.format(item.getValue(), annotation.maxLen()))
                            .orElse(item.getValue());
                    field.setAccessible(true);
                    try {
                        field.set(target, val);
                    } catch (IllegalAccessException e) {
                        log.error(NestedExceptionUtils.buildMessage("Error when reflect setting", e));
                    }
                }
            }
        }
        //兼容旧版本
        if (StringUtils.isNotBlank(target.getPrinterStatus())) {
            if("normal".equalsIgnoreCase(target.getPrinterStatus())) {
                target.setPrinterStatus("0");
            }else if("out_of_paper".equalsIgnoreCase(target.getPrinterStatus())){
                target.setPrinterStatus("2");
            }else if("exception".equalsIgnoreCase(target.getPrinterStatus())){
                target.setPrinterStatus("-1");
            }else if(target.getPrinterStatus().length() > 8){
                target.setPrinterStatus("-1");
            }
        }
        if(StringUtils.isBlank(target.getDeviceModel())){
            target.setDeviceModel(deviceBindInfo.getModelCode());
        }
        target.setOrgId(deviceBindInfo.getOrgId());
        if (target.getId() != null) {
            statusDeviceDao.updateByPrimaryKey(target);
        } else {
            statusDeviceDao.insertSelective(target);
        }
        sendManagement(oldData, target);
        // 记录旧的信息用于发送给预警平台
        // 如果库里有旧的记录，则记录旧的记录的sim卡序列号和apn
        // 如果没有，则直接记新的信息
        if (oldData != null) {
            target.setOldDefaultApn(oldData.getDefaultApn());
            target.setOldSimCardSn(oldData.getSimCardSn());
        }

        return target;
    }


    /**
     * 保存设备应用信息
     *
     * @param dataObj
     */
    private void saveStatisticApp(DataObj dataObj, DeviceBindEntity deviceBindInfo, String dataFrom) {
        if (CollectionUtils.isEmpty(dataObj.getApps())) {
            return;
        }
        String oid = dataObj.getOid();
        String sn = dataObj.getSn();
        if (StringUtils.isBlank(oid)) {
            log.error("oid is null");
        }
        if (StringUtils.isBlank(sn)) {
            log.error("sn is null");
        }
        final DeviceBindEntity finalDeviceBindEntity = deviceBindInfo;

        final String collectDate = StringUtils.defaultString(dataObj.getCollectionDate(), zeroZoneDate());

        int tableHash = DatabaseTableSplit.getTableIndex(oid);


        String cellularType = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "NETWORK_TYPE"))
                .map(Item::getValue).map(String::new).orElse("");

        //写表
        Consumer<AppItem> saveAppItemConsumer = (appItem) -> {
            StatisticApp statisticApp = new StatisticApp();
            statisticApp.setOid(oid);
            statisticApp.setOrgId(finalDeviceBindEntity.getOrgId());
            //若商户为空，则填值为-1
            statisticApp.setMerchantId(finalDeviceBindEntity.getMerchantId() != null ? finalDeviceBindEntity.getMerchantId() : -1L);
            //若代理商为空，则填值为-1
            statisticApp.setResellerId(-1L);
            statisticApp.setOs(finalDeviceBindEntity.getOs());
            statisticApp.setModelCode(finalDeviceBindEntity.getModelCode());
            statisticApp.setDevSn(sn);
            //statisticApp.setAppName("");
            statisticApp.setAppPackageName(appItem.getPckgName());
            statisticApp.setCollectionDate(collectDate);
            statisticApp.setCellularType(cellularType);
            Long trafficCellular = 0L;
            if (!CollectionUtils.isEmpty(appItem.getStatItems())) {
                for (Item statItem : appItem.getStatItems()) {
                    if (statItem.getItemkey().equalsIgnoreCase("APP_VERSION_NAME")) {
                        //兼容旧版
                        statisticApp.setAppVersion(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_NAME")) {
                        //兼容旧版
                        statisticApp.setAppName(StringUtils.isNoneBlank(statItem.getValue()) ? statItem.getValue() : "");
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_EVENT_UPDATE")) {
                        statisticApp.setUpdateCount(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_EVENT_INSTALL")) {
                        statisticApp.setInstallCount(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                    } else if (statItem.getItemkey().equalsIgnoreCase("5G_TRAFFIC")) {
                        trafficCellular += Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("4G_TRAFFIC")) {
                        trafficCellular += Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("3G_TRAFFIC")) {
                        trafficCellular += Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("2G_TRAFFIC")) {
                        trafficCellular += Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_WIFI_TRAFFIC")) {
                        statisticApp.setTrafficWifiFirst(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_USAGE_COUNTS")) {
                        //旧版时间为毫秒,等终端更新后再变更
                        if (Const.TdasVersion.V1.equalsIgnoreCase(dataFrom)) {
                            statisticApp.setAppUsageFirst(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                            // TODO 临时处理新版应用还未更新到v2情况
                            if (statisticApp.getAppUsageFirst() > 1440) {
                                statisticApp.setAppUsageFirst(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0") / 1000);
                            }
                        } else {
                            statisticApp.setAppUsageFirst(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                            statisticApp.setAppUsageLast(statisticApp.getAppUsageFirst());
                        }
                    }
                }
            }
            statisticApp.setTrafficCellularFirst(trafficCellular);
            statisticApp.setTrafficCellularLast(trafficCellular);
            //一条条存，后面得改批量
            statisticAppDao.saveStatisticApp(tableHash, statisticApp);
        };

        //更新表
        BiConsumer<StatisticApp, AppItem> updateAppItemConsumer = (statApp, appItem) -> {
            Long trafficCellular = 0L;
            //若流量类型不为wifi，则变更蜂窝流量类型
            if (!"1".equals(cellularType)) {
                statApp.setCellularType(cellularType);
            }
            if (!CollectionUtils.isEmpty(appItem.getStatItems())) {
                for (Item statItem : appItem.getStatItems()) {
                    if (statItem.getItemkey().equalsIgnoreCase("APP_EVENT_UPDATE")) {
                        statApp.setUpdateCount(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_EVENT_INSTALL")) {
                        statApp.setInstallCount(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                    } else if (statItem.getItemkey().equalsIgnoreCase("5G_TRAFFIC")) {
                        trafficCellular += Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("4G_TRAFFIC")) {
                        trafficCellular += Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("3G_TRAFFIC")) {
                        trafficCellular += Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("2G_TRAFFIC")) {
                        trafficCellular += Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_WIFI_TRAFFIC")) {
                        statApp.setTrafficWifiLast(statApp.getTrafficWifiLast() + Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_USAGE_COUNTS")) {
                        //等待终端确认，到底是否能总每日增量，如果不能，就只能按日期将错就错
                        // statApp.setAppUsageCount(Long.valueOf(StringUtils.isNotBlank(statItem.getValue())?statItem.getValue():"0"));
                        //旧版时间为毫秒,等终端更新后再变更
                        if (Const.TdasVersion.V1.equalsIgnoreCase(dataFrom)) {
                            statApp.setAppUsageLast(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                            // TODO 临时处理新版应用还未更新到v2情况
                            if (statApp.getAppUsageLast() > 1440) {
                                statApp.setAppUsageLast(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0") / 1000);
                            }
                        } else {
                            Long appUsageCount = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                            if (appUsageCount > statApp.getAppUsageLast()) {
                                statApp.setAppUsageLast(appUsageCount);
                            }
                        }
                    }

                }
                statApp.setTrafficCellularLast(trafficCellular + statApp.getTrafficCellularLast());
                statisticAppDao.updateStatisticApp(tableHash, statApp);
            }
        };

        List<AppItem> appItemList = dataObj.getApps();
        for (AppItem appItem : appItemList) {
            String appVersion = appItem.getStatItems().stream()
                    .filter(item -> item.getItemkey().equalsIgnoreCase("APP_VERSION_NAME"))
                    .findFirst()
                    .map(Item::getValue).orElse("0");
            StatisticApp statisticApp = statisticAppDao.findStatisticApp(tableHash, oid, sn, appItem.getPckgName(), appVersion, collectDate);
            if (statisticApp == null) {
                //写表
                saveAppItemConsumer.accept(appItem);
            } else {
                //更新表
                updateAppItemConsumer.accept(statisticApp, appItem);
            }
        }
    }

    private void getSimInfo(DataObj dataObj, StatisticDev statisticDev) {

        Item simCard = DataObjUtil.fetchDeviceItem(dataObj, "SIM_CARD");
        if (simCard != null && StringUtils.isNotBlank(simCard.getValue())) {
            List<SimCardEntity> simCardList = JacksonUtil.str2Obj(simCard.getValue(), new TypeReference<List<SimCardEntity>>() {
            });
            Integer simStrength = Integer.MIN_VALUE;
            String simOperatorId = statisticDev.getSimOperatorId();
            for (SimCardEntity simCardEntity : simCardList) {
                // 终端取不到信号强度时，会送 Integer.MAX_VALUE 值，这边需要做特殊处理
                // 当终端送这个值时，需要当作没有信号
                if (simCardEntity.getSignalStrength() != null && !simCardEntity.getSignalStrength().equals(Integer.MAX_VALUE)) {
                    if (simCardEntity.getSignalStrength() > simStrength) {
                        simStrength = simCardEntity.getSignalStrength();
                        simOperatorId = simCardEntity.getOperatorId();
                    }
                }
            }
            statisticDev.setSimOperatorId(simOperatorId);
            if (simStrength != Integer.MIN_VALUE) {
                if (statisticDev.getSimSignalStrength() != null) {
                    statisticDev.setSimSignalStrength(statisticDev.getSimSignalStrength() + simStrength);
                } else {
                    statisticDev.setSimSignalStrength(simStrength.doubleValue());
                }
                if (statisticDev.getSimSignalUpTime() != null) {
                    statisticDev.setSimSignalUpTime(statisticDev.getSimSignalUpTime() + 1);
                } else {
                    statisticDev.setSimSignalUpTime(1);
                }
            }
        }
    }

    /**
     * 过滤掉一些无法处理的数据
     *
     * @param dataObj
     * @return
     */
    private DataObj filterData(final DataObj dataObj) {
        DataObj localObj = new DataObj();
        localObj.setOid(dataObj.getOid());
        localObj.setSn(dataObj.getSn());
        localObj.setUploadTime(dataObj.getUploadTime());
        //copy 终端状态属性
        localObj.setDevices(dataObj.getDevices());

        //应用(列出要的，没列的都丢弃)
        localObj.getApps().addAll(DataObjUtil.fetchAppItems(dataObj, Arrays.asList(
                "APP_WIFI_TRAFFIC", "2G_TRAFFIC", "3G_TRAFFIC", "4G_TRAFFIC", "5G_TRAFFIC",
                "APP_EVENT_INSTALL", "APP_EVENT_UPDATE", "APP_USAGE_COUNTS",
                "APP_VERSION_NAME", "APP_NAME", "APP_VERSION_CODE")));
        return localObj;
    }

    private void sendStatisticReport(DataObj dataObj, StatisticDev statisticDev, StatusDevice statusDevice, DeviceBindEntity deviceBindEntity) {
        Map<String, Map<String, Object>> reportData = new HashMap<>();
        Map<String, Object> deviceData = new HashMap<>();
        for (Item device : dataObj.getDevices()) {
            deviceData.put(device.getItemkey(), device.getValue());
        }
        if (StringUtils.isNotBlank(statusDevice.getOldDefaultApn())) {
            deviceData.put(Const.PreWarnAdditionalField.OLD_DEFAULT_APN, statusDevice.getOldDefaultApn());
        }
        if (StringUtils.isNotBlank(statusDevice.getOldSimCardSn())) {
            deviceData.put(Const.PreWarnAdditionalField.OLD_SIM_CARD_SN, statusDevice.getOldSimCardSn());
        }
        deviceData.put(Const.PreWarnAdditionalField.NEW_SIM_CARD_SN, statusDevice.getSimCardSn());

        reportData.put(AlarmModelEnum.HARDWARE.toString(), deviceData);
        Map<String, Object> storageData = new HashMap<>();


        //存储
        ReportDataDto reportDataDto = new ReportDataDto();
        reportDataDto.setModuleName(AlarmModelEnum.STORAGE.toString());
        reportDataDto.setKeyName(AlarmModelEnum.AlarmModelKey.STORAGE.DEFAULT.toString());
        BigDecimal maxValue = new BigDecimal(statusDevice.getStorageTotal() != null ? statusDevice.getStorageTotal() : 0);
        BigDecimal storageAvailable = new BigDecimal(statusDevice.getStorageAvailable() != null ? statusDevice.getStorageAvailable() : 0);
        reportDataDto.setActualValue(maxValue.subtract(storageAvailable).divide(new BigDecimal(Const.STORAGE_UNIT)));
        reportDataDto.setMaxValue(maxValue.divide(new BigDecimal(Const.STORAGE_UNIT)));
        storageData.put(AlarmModelEnum.AlarmModelKey.STORAGE.DEFAULT.toString(), reportDataDto);
        reportData.put(AlarmModelEnum.STORAGE.toString(), storageData);
        String summaryMonth = statisticDev.getCollectionDate().substring(0, 6);
        Long trafficMonth = statisticDevMonthDao.summaryStatisticDev(statisticDev.getOid(), statisticDev.getOrgId(), statisticDev.getDevSn(), summaryMonth);
        trafficMonth = trafficMonth != null ? trafficMonth : 0L;
        int tableHash = DatabaseTableSplit.getTableIndex(statisticDev.getOid());
        Long trafficDay = statisticAppDao.summaryStatisticApp(tableHash, statisticDev.getOid(), statisticDev.getDevSn(), statisticDev.getCollectionDate());
        trafficDay = trafficDay != null ? trafficDay : 0L;
        //流量
        Map<String, Object> trafficData = new HashMap<>();
        ReportDataDto trafficReportDataDto = new ReportDataDto();
        trafficReportDataDto.setModuleName(AlarmModelEnum.TRAFFIC.toString());
        trafficReportDataDto.setKeyName(AlarmModelEnum.AlarmModelKey.TRAFFIC.DEFAULT.toString());
        trafficReportDataDto.setActualValue(new BigDecimal(trafficMonth + trafficDay).divide(new BigDecimal(Const.TRAFFIC_UNIT)));
        trafficReportDataDto.setMaxValue(null);
        trafficData.put(AlarmModelEnum.AlarmModelKey.TRAFFIC.DEFAULT.toString(), trafficReportDataDto);
        reportData.put(AlarmModelEnum.TRAFFIC.toString(), trafficData);

        try {
            TargetTagsDto targetTagsDto = new TargetTagsDto();
            targetTagsDto.setTag1(statisticDev.getOid());
            targetTagsDto.setOperatorId(deviceBindEntity.getOperatorId());
            targetTagsDto.setTag2(String.valueOf(statisticDev.getOrgId()));
            targetTagsDto.setTag3(statisticDev.getOs());
            log.debug("reportData:{}", JacksonUtil.obj2Str(reportData));
            remoteStatisticsReportApi.statisticsDataReport(Const.PLAT_CODE, statisticDev.getDevSn(), targetTagsDto, reportData);
        } catch (Exception e) {
            log.error("Send device [{}] message to alamt error!", statisticDev.getDevSn());
        }
    }

    Long calFirstVal(Long first, Long last, Long newlast) {
        if (last > newlast) {
            return first - last;
        } else {
            return first;
        }
    }

    private void sendManagement(StatusDevice oldObj, StatusDevice newObj) throws AppBizException {
//        log.info("sendManagement,{},{}", new Gson().toJson(oldObj),new Gson().toJson(newObj));
        if (oldObj == null && StringUtils.isNotBlank(newObj.getHardwareConfig())) {
            DeviceUpdateEntity deviceUpdateEntity = new DeviceUpdateEntity();
            deviceUpdateEntity.setHardwareConfig(newObj.getHardwareConfig());
            remoteDeviceApi.updateDeviceBySn(newObj.getDevSn(), newObj.getOid(), deviceUpdateEntity);
        }
    }
}
