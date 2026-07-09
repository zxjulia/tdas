package com.newland.modules.tdas.domain.datacollection.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.google.gson.Gson;
import com.newland.modules.alarmapi.dto.alarm.DataReportWrapper;
import com.newland.modules.alarmapi.dto.alarm.ReportDataDto;
import com.newland.modules.alarmapi.dto.alarm.strategy.TargetTagsDto;
import com.newland.modules.alarmapi.enums.AlarmModelEnum;
import com.newland.modules.authorizationapi.api.OperatorApiService;
import com.newland.modules.authorizationapi.entity.OperatorEntity;
import com.newland.modules.batteryadminapi.dto.BatteryChangeDto;
import com.newland.modules.domain.battery.dto.BatteryInfoDto;
import com.newland.modules.domain.geo.dto.LocationResult;
import com.newland.modules.domain.geo.dto.MapApiUsageDetail;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceInfo;
import com.newland.modules.estatequeryapi.domain.operator.vo.DeviceOnlineCfgVo;
import com.newland.modules.geoapi.dto.GeoLocationRequest;
import com.newland.modules.geoapi.dto.LocationDto;
import com.newland.modules.managementapi.domain.device.model.DeviceBatteryDto;
import com.newland.modules.managementapi.domain.device.model.DeviceUpdateEntity;
import com.newland.modules.managementapi.domain.operator.model.CellTower;
import com.newland.modules.managementapi.domain.operator.model.DeviceGeoLocationRequest;
import com.newland.modules.managementapi.domain.operator.model.DeviceGeoLocationResponse;
import com.newland.modules.managementapi.domain.operator.model.WifiAccessPoint;
import com.newland.modules.reversegeoapi.dto.ReverseGeoDto;
import com.newland.modules.tdas.common.CollectItemEnum;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.common.ItemEnum;
import com.newland.modules.tdas.common.tlv.SimpleTLVPackage;
import com.newland.modules.tdas.common.tlv.TLVPackage;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevMonthDao;
import com.newland.modules.tdas.domain.datacenter.model.LocationActDevMonthly;
import com.newland.modules.tdas.domain.datacenter.model.StatisticApp;
import com.newland.modules.tdas.domain.datacenter.model.StatisticDev;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;
import com.newland.modules.tdas.domain.datacenter.service.LocationActDevMonthlyService;
import com.newland.modules.tdas.domain.datacenter.service.SystemParameterService;
import com.newland.modules.tdas.domain.datacollection.dao.BatteryInfoDao;
import com.newland.modules.tdas.domain.datacollection.dao.ExceptionInfoDao;
import com.newland.modules.tdas.domain.datacollection.dao.StatusDeviceDao;
import com.newland.modules.tdas.domain.datacollection.dao.StorageInfoHistoryDao;
import com.newland.modules.tdas.domain.datacollection.dto.BatteryInfoTerminalDto;
import com.newland.modules.tdas.domain.datacollection.dto.OtaDto;
import com.newland.modules.tdas.domain.datacollection.dto.SecurityTamperDto;
import com.newland.modules.tdas.domain.datacollection.dto.WifiConnectedDto;
import com.newland.modules.tdas.domain.datacollection.entity.*;
import com.newland.modules.tdas.domain.datacollection.entity.annotation.DevStatusAnnotation;
import com.newland.modules.tdas.domain.datacollection.entity.format.DevStatusFormatFactory;
import com.newland.modules.tdas.domain.datacollection.entity.format.LatLngFmt;
import com.newland.modules.tdas.domain.datacollection.enums.AdapterDetectState;
import com.newland.modules.tdas.domain.datacollection.model.BatteryInfo;
import com.newland.modules.tdas.domain.datacollection.model.ExceptionInfo;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.domain.datacollection.model.StorageInfoHistory;
import com.newland.modules.tdas.feign.battery.BatteryAdminApi;
import com.newland.modules.tdas.feign.estate.OperatorConfigApi;
import com.newland.modules.tdas.feign.geo.RemoteGeoApi;
import com.newland.modules.tdas.feign.reverse.RemoteReverseGeoApi;
import com.newland.modules.tdas.feign.statistic.RemoteBatteryInfoApi;
import com.newland.modules.tdas.feign.statistic.RemoteGeoLocationApi;
import com.newland.modules.tdas.feign.statistic.RemoteStatisticsReportApi;
import com.newland.modules.tdas.feign.terminal.DeviceBatteryApiService;
import com.newland.modules.tdas.feign.terminal.OperatorDeviceServiceApi;
import com.newland.modules.tdas.feign.terminal.RemoteDeviceApi;
import com.newland.modules.tdas.feign.terminal.RemoteEstateDeviceApi;
import com.newland.modules.tdas.properties.ExceptionWarn;
import com.newland.modules.tdas.properties.TdasProperties;
import com.newland.modules.tdas.properties.TomsSystemConfiguration;
import com.newland.modules.tdas.utils.BatterySetUtils;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdas.utils.FieldTrimmer;
import com.newland.modules.tdas.utils.JsonParse;
import com.newland.modules.tdasapi.common.LocationSourceEnum;
import com.newland.springcloud.rocketmq.starter.properties.AlarmConsumerProperties;
import com.newland.springcloud.rocketmq.starter.properties.GeoConsumerProperties;
import org.apache.commons.lang3.StringUtils;
import org.apache.rocketmq.client.apis.producer.SendReceipt;
import org.apache.rocketmq.client.core.RocketMQClientTemplate;
import org.apache.tomcat.util.buf.HexUtils;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.fty.web.base.exception.AppBizException;
import org.fty.web.base.util.ISOUtils;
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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

@Service("localDBV3Service")
public class LocalDBV3Service {

    private static Logger log = LoggerFactory.getLogger(LocalDBV3Service.class);
    public static final DateTimeFormatter FMT_DAY_SHORT = DateTimeFormatter.ofPattern("yyyyMMdd");

    @Autowired
    private RemoteGeoApi remoteGeoApi;

    @Autowired
    private RemoteEstateDeviceApi remoteEstateDeviceApi;

    @Autowired
    private StatusDeviceDao statusDeviceDao;

    @Autowired
    private BatteryInfoDao batteryInfoDao;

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
    private RemoteDeviceApi remoteDeviceApi;
    @Autowired
    private OperatorDeviceServiceApi operatorDeviceServiceApi;
    @Autowired
    private LatLngFmt latLngFmt;
    @Autowired
    private SystemParameterService systemParameterService;

    @Autowired
    private DistributedLockHandler distributedLockHandler;

    @Autowired
    private RemoteBatteryInfoApi remoteBatteryInfoApi;
    @Autowired
    private TdasProperties tdasProperties;

    @Autowired
    private ExceptionInfoDao exceptionInfoDao;

    @Autowired
    private DeviceBatteryApiService deviceBatteryApiService;

    @Autowired(required = false)
    private RocketMQClientTemplate rocketMQClientTemplate;
    @Value("${message-queue.enable:false}")
    private boolean mqEnable;
    @Autowired
    private GeoConsumerProperties geoConsumerProperties;
    @Autowired
    private AlarmConsumerProperties alarmConsumerProperties;

    @Autowired
    private StorageInfoHistoryDao storageInfoHistoryDao;

    @Autowired
    private DeviceNetworkStatsService deviceNetworkStatsService;

    @Autowired
    private OperatorConfigApi operatorConfigApi;

    @Autowired
    private TomsSystemConfiguration tomsSystemConfiguration;

    @Autowired
    private BatteryAdminApi batteryAdminApi;

    @Autowired
    private RemoteReverseGeoApi remoteReverseGeoApi;

    @Autowired
    private MqPublishService mqPublishService;

    @Autowired
    private MapSdkUsageStatsService mapSdkUsageStatsService;

    @Autowired
    private RemoteGeoLocationApi remoteGeoLocationApi;

    @Autowired
    private LocationActDevMonthlyService locationActDevMonthlyService;

    @Autowired
    private OperatorApiService operatorApiService;


    /**
     * 发送定位信息
     *
     * @param sn
     * @param oid
     */
    public void sendGeoLocation(LatLngEntity latLngEntity, String sn, String oid, DeviceBindEntity deviceBindEntity, String locationSource,DataObj dataObj, DeviceOnlineCfgVo deviceOnlineCfgVo){

        if (latLngEntity == null) {
            log.warn("LatLngEntity is null");
            return;
        }
        if (StringUtils.isBlank(latLngEntity.getLat()) || StringUtils.isBlank(latLngEntity.getLng())) {
            log.warn("Incomplete geographic location information,value: " + latLngEntity.toString());
            return;
        }
        if(log.isDebugEnabled()) {
            log.debug("Sending geo location, value:" + latLngEntity.toString());
        }
        LocationDto locationDto = new LocationDto();
        locationDto.setLat(Double.parseDouble(latLngEntity.getLat()));
        locationDto.setLng(Double.parseDouble(latLngEntity.getLng()));
        locationDto.setOid(oid);
        locationDto.setSn(sn);
        locationDto.setLocationId(latLngEntity.getLocationId());
        locationDto.setSource(locationSource);
        locationDto.setOrgId(deviceBindEntity.getOrgId());
        locationDto.setOperatorId(deviceBindEntity.getOperatorId());
        locationDto.setGeoTraceFlag(deviceBindEntity.getGeoTraceFlag());
        try {
            uploadLocation(locationDto,dataObj,deviceOnlineCfgVo);
        } catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Send lat-lng fail", e));
        }
        try {
            if(log.isDebugEnabled()) {
                String jsonMsg = JsonParse.toJson(locationDto);
                log.debug("send message to geo:" + jsonMsg);
            }
            //todo 用MQ来发送数据
//            remoteGeoApi.uploadLocation(locationDto);
//            SendReceipt sendReceipt1 = rocketMQClientTemplate.syncSendNormalMessage(Const.MQ_TOPIC_LOCATION, jsonMsg);
//            log.info("MQ 应答: {}", sendReceipt1.getMessageId());

            if(Objects.nonNull(rocketMQClientTemplate) && mqEnable){
                rocketMQClientTemplate.asyncSendNormalMessage(
                        geoConsumerProperties.locationTarget(),
//                        geoConsumerProperties.getTarget(geoConsumerProperties.getTagLocation()),
                        locationDto,
                        new CompletableFuture<SendReceipt>().whenCompleteAsync(
                                (sendReceipt, throwable) -> {
                                    if(Objects.nonNull(throwable)){
                                        log.error("MQ 发送失败", throwable);
                                    }
                                }
                        ));
            }else{
                remoteGeoApi.uploadLocation(locationDto);
                ReverseGeoDto reverseGeoDto = new ReverseGeoDto();
                reverseGeoDto.setSn(sn);
                reverseGeoDto.setOid(oid);
                reverseGeoDto.setLat(locationDto.getLat());
                reverseGeoDto.setLng(locationDto.getLng());
                remoteReverseGeoApi.reverseGeo(reverseGeoDto);
            }

        } catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Send lat-lng fail", e));
        }

    }

    /**
     * 20251104 新增内容
     *
     * @param locationDto
     * @param dataObj
     */
    private void uploadLocation(LocationDto locationDto, DataObj dataObj, DeviceOnlineCfgVo deviceOnlineCfgVo) throws Exception {

        if(dataObj != null && deviceOnlineCfgVo != null) {
            Item baseStation = DataObjUtil.fetchDeviceItem(dataObj, ItemEnum.BASE_STATION.getKey(), deviceOnlineCfgVo);
            Item wifiScan = DataObjUtil.fetchDeviceItem(dataObj, ItemEnum.WIFI_SCAN.getKey(), deviceOnlineCfgVo);
            if (baseStation != null || wifiScan != null) {

                GeoLocationRequest geoLocationRequest = new GeoLocationRequest();
                geoLocationRequest.setConsiderIp(false).setCellTowers(new ArrayList<>()).setWifiAccessPoints(new ArrayList<>());

                if (baseStation != null) {
                    List<BaseStationEntity> baseStationEntities = JacksonUtil.str2Obj(baseStation.getValue(), new TypeReference<List<BaseStationEntity>>() {
                    });
                    if (baseStationEntities != null && baseStationEntities.size() > 0) {
                        List<com.newland.modules.geoapi.dto.CellTower> cellTowers = new ArrayList<>();
                        baseStationEntities.forEach(entity -> {
                            com.newland.modules.geoapi.dto.CellTower tower = new com.newland.modules.geoapi.dto.CellTower();
                            tower.setCellId(entity.getCid());
                            tower.setLocationAreaCode(entity.getLac());
                            tower.setMobileCountryCode(entity.getMcc());
                            tower.setMobileNetworkCode(entity.getMnc());
                            cellTowers.add(tower);
                        });
                        geoLocationRequest.setCellTowers(cellTowers);
                    }
                }
                if (wifiScan != null) {
                    List<WifiScanEntity> wifiScanEntities = JacksonUtil.str2Obj(wifiScan.getValue(), new TypeReference<List<WifiScanEntity>>() {
                    });
                    if (wifiScanEntities != null && wifiScanEntities.size() > 0) {
                        List<com.newland.modules.geoapi.dto.WifiAccessPoint> wifiAccessPoints = new ArrayList<>();
                        wifiScanEntities.forEach(entity -> {
                            com.newland.modules.geoapi.dto.WifiAccessPoint point = new com.newland.modules.geoapi.dto.WifiAccessPoint();
                            point.setMacAddress(entity.getMac());
                            wifiAccessPoints.add(point);
                        });
                        geoLocationRequest.setWifiAccessPoints(wifiAccessPoints);
                    }
                }
                locationDto.setGeoLocationRequest(geoLocationRequest);
            }
            log.error("xxxxxxxxxxxxx");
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

    public void saveRecord(String oid, String sn, String content, String dataFrom) {
        DataObj dataObj = JacksonUtil.str2Obj(content, new TypeReference<DataObj>() {
        });
        if (dataObj == null) {
            log.error("上送数据转换失败: {}", StringUtils.defaultString(content));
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
        DeviceOnlineCfgVo deviceOnlineCfgVo = null;
        try {
            deviceOnlineCfgVo = operatorConfigApi.getEO14117Config(deviceBindInfo.getOperatorId(), sn);
        }catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Does NOT find config of device", e));
        }
        if(deviceOnlineCfgVo == null){
            log.error("Does NOT find config of device");
            return;
        }

        StatusDevice statusDevice = saveData(oid, sn,  dataFrom,dataObj,localData,deviceBindInfo,deviceOnlineCfgVo);

        //提取定位信息，发送 地理围栏 服务
        sendGeoLocation(dataObj, statusDevice, deviceBindInfo, deviceOnlineCfgVo);



    }

    /**
     *
     * @param oid
     * @param sn
     * @param content
     * @param dataFrom
     * @param data
     */
    public void saveRecordAndNotify(String oid, String sn, String content, String dataFrom,String data) {
        DataObj dataObj = JacksonUtil.str2Obj(content, new TypeReference<DataObj>() {
        });
        if (dataObj == null) {
            log.error("上送数据转换失败: {}", StringUtils.defaultString(content));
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
        DeviceOnlineCfgVo deviceOnlineCfgVo = null;
        try {
            deviceOnlineCfgVo = operatorConfigApi.getEO14117Config(deviceBindInfo.getOperatorId(), sn);
        }catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Does NOT find config of device", e));
        }
        if(deviceOnlineCfgVo == null){
            log.error("Does NOT find config of device");
            return;
        }

        StatusDevice statusDevice = saveData(oid, sn,  dataFrom,dataObj,localData,deviceBindInfo,deviceOnlineCfgVo);

        //提取定位信息，发送 地理围栏 服务
        sendGeoLocation(dataObj, statusDevice, deviceBindInfo, deviceOnlineCfgVo);


        //设备地图sdk使用统计数据处理
        try {
        mapSdkUsageStatsService.saveMapSdkUsage(dataObj,sn,oid,deviceBindInfo);
        }catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("get device map sdk stats error", e));
        }
    }

    public StatusDevice saveData(String oid, String sn, String dataFrom, DataObj dataObj, DataObj localData, DeviceBindEntity deviceBindInfo,DeviceOnlineCfgVo deviceOnlineCfgVo){

        Boolean lock = distributedLockHandler.tryLock(Const.DISTRIBUTED_LOCK_HEAD + dataObj.getOid()+dataObj.getSn(), Const.DISTRIBUTED_LOCK_TIME, Const.DISTRIBUTED_LOCK_TIME);
        if(!lock){
            log.debug("Operator[{}] device[{}] has sync data.",dataObj.getOid(),dataObj.getSn());
        }
        try {
            BatteryInfoTerminalDto batteryInfo = null;
            log.info(String.valueOf(tomsSystemConfiguration.getBattery()));
            if(tomsSystemConfiguration.getBattery() == Const.VLDSTATE_VALID) {

                //存储电池信息
                batteryInfo = saveBatteryInfo(localData, deviceBindInfo);
            }
            //上一次上送时间
            Long lastUploadTime = null;
            //存储终端状态
            StatusDevice statusDevice = saveStatusDevice(localData, deviceBindInfo, sn, batteryInfo,deviceOnlineCfgVo ,lastUploadTime);
            if(statusDevice != null) {
                lastUploadTime = statusDevice.getLastUpdateTime();
                //若设备sn为空，则将statusDevice放空
                if(StringUtils.isBlank(statusDevice.getDevSn())){
                    statusDevice = null;
                }

            }
            // 存储终端上送所在的小时信息
            deviceOnlineHourDetailService.saveOnlineHourDetail(deviceBindInfo, oid, lastUploadTime);
            //保存终端统计状态项目
            StatisticDev statisticDev = saveStatisticDevice(localData, deviceBindInfo,lastUploadTime,deviceOnlineCfgVo);
            //保存应用统计数据
            Long trafficCellular = saveStatisticApp(localData, deviceBindInfo, dataFrom,lastUploadTime);
            //保存系统参数
            systemParameterService.saveSystemParameter(dataObj, sn, oid, deviceBindInfo);
            //发送数据给预警平台
            sendStatisticReport(localData, statisticDev, statusDevice, deviceBindInfo, trafficCellular,batteryInfo,deviceOnlineCfgVo);
            //保存终端网络统计数据
            try {
                deviceNetworkStatsService.save(dataObj, oid, deviceOnlineCfgVo);
            }catch (Exception e) {
                log.error(NestedExceptionUtils.buildMessage("device network save failed", e));
            }

            return statusDevice;
        }finally {
            distributedLockHandler.freeLock(Const.DISTRIBUTED_LOCK_HEAD + dataObj.getOid()+dataObj.getSn());
        }
    }



    public void sendGeoLocation(DataObj dataObj,StatusDevice statusDevice, DeviceBindEntity deviceBindInfo, DeviceOnlineCfgVo deviceOnlineCfgVo){
        Item latLng = DataObjUtil.fetchDeviceItem(dataObj, "LAT_LNG",deviceOnlineCfgVo);
        boolean latlngEnabled = DataObjUtil.getEnabled(deviceOnlineCfgVo, CollectItemEnum.LOCATION_MODE.getDesc());
        if (statusDevice != null && latlngEnabled) {
            if(StringUtils.isBlank(statusDevice.getLatLng())){
                statusDevice.setLatLng(latLngFmt.format("-1","-1"));
            }
            LatLngEntity entity = null;
            if ((StringUtils.isNotBlank(statusDevice.getLatLng()))) {
                entity = new LatLngEntity();
                String[] location = statusDevice.getLatLng().split(",");
                entity.setLat(location[0]);
                if (location.length > 1) {
                    entity.setLng(location[1]);
                }
                entity.setLocationId(statusDevice.getLocationId());
                sendGeoLocation(entity, statusDevice.getDevSn(), statusDevice.getOid(), deviceBindInfo, statusDevice.getLocationSource(),dataObj,deviceOnlineCfgVo);
            } else {
                log.debug("The geographic location information is empty, giving up pushing to the geofence service!");
            }
        }
    }


    private boolean getEnabled(DeviceOnlineCfgVo deviceOnlineCfgVo,String key){
        String dataCollect = deviceOnlineCfgVo.getDataCollect();
        TLVPackage tlvPackage = new SimpleTLVPackage();
        tlvPackage.unpack(ISOUtils.hex2byte(dataCollect));
        CollectItemEnum collectItemEnum = CollectItemEnum.getEnumByDesc(key);
        if(collectItemEnum != null) {
            byte[] tlvValue = tlvPackage.getValue(collectItemEnum.getTag());
            if (tlvValue != null) {
                String enable = new String(tlvValue);
                //如果运营商配置关闭，则不管安装模板的配置，直接使用运营配置
                if (Const.INVLDSTATE_VALID_STR.equals(enable)) {
                    return false;
                }
            }
        }
        return true;
    }


    /**
     * 保存终端统计状态项目
     *
     * @param dataObj
     */
    private StatisticDev saveStatisticDevice(DataObj dataObj, DeviceBindEntity deviceBindInfo,Long lastUploadTime,DeviceOnlineCfgVo deviceOnlineCfgVo) {
        String oid = dataObj.getOid();
        String sn = dataObj.getSn();
        if (StringUtils.isAnyBlank(oid, sn)) {
            log.error("No sn or oid");
            return null;
        }
        String collectDate = dataObj.getCollectionDate();

        if (StringUtils.isBlank(collectDate)) {
            collectDate = DateUtils.zeroZoneDate();
        }
        StatisticDev statisticDev = null;
        int tableHash = DatabaseTableSplit.getTableIndex(oid);

        if(lastUploadTime != null) {
            LocalDateTime endTime = org.fty.web.base.util.DateUtils.toZonedLocalDateTime(lastUploadTime, ZoneId.systemDefault().getId());
            String endDate = org.fty.web.base.util.DateUtils.format(endTime, "yyyyMMdd");
            LocalDateTime beginTime = org.fty.web.base.util.DateUtils.daysDelta(1 - tdasProperties.getDataRetentionTime().getStatisticDev());
            String beginDate = org.fty.web.base.util.DateUtils.format(beginTime, "yyyyMMdd");
            List<String> days = DateUtils.dayslist(beginDate, endDate);
            for (int i = days.size() - 1; i >= 0; i--) {
                String day = days.get(i);
                statisticDev = statisticDevDao.findStatisticDev(tableHash, oid, sn, day);
                if (statisticDev != null) {
                    break;
                }
            }
        }
        //
        if (statisticDev == null || !collectDate.equals(statisticDev.getCollectionDate())) {
            //写表
            StatisticDev newStatisticDev = new StatisticDev();
            newStatisticDev.setOid(oid);
            newStatisticDev.setOrgId(deviceBindInfo.getOrgId());
            //若商户为空，则填值为-1
            newStatisticDev.setMerchantId(deviceBindInfo.getMerchantId() != null ? deviceBindInfo.getMerchantId() : -1L);
            //若代理商为空，则填值为-1
            newStatisticDev.setResellerId(-1L);
            newStatisticDev.setOs(deviceBindInfo.getOs());
            newStatisticDev.setModelCode(deviceBindInfo.getModelCode());
            newStatisticDev.setDevSn(sn);
            newStatisticDev.setOnlineStatus(1L);
            newStatisticDev.setCollectionDate(collectDate);
            //刷卡次数
            long cardSwipeCounts = getLongValueFromDeviceItem(dataObj, "CARD_SWIP_COUNTS");
            //挥卡次数
            long cardContactlessCounts = getLongValueFromDeviceItem(dataObj, "CARD_CONTACTLESS_COUNTS");
            //插卡次数
            long cardContactCounts = getLongValueFromDeviceItem(dataObj, "CARD_CONTACT_COUNTS");
            //打印次数
            long printCounts = getLongValueFromDeviceItem(dataObj, "PRINT_COUNTS");
            //打印米数
            long printMitersCounts = getLongValueFromDeviceItem(dataObj, "PRINT_MITERS_COUNTS");
            //设备运行时间
            long deviceUpTimeHistory = getLongValueFromDeviceItem(dataObj, "DEVICE_UP_TIME_HISTORY");


            newStatisticDev.setSwipCountLast(cardSwipeCounts);
            newStatisticDev.setContactlessCountLast(cardContactlessCounts);
            newStatisticDev.setContactCountLast(cardContactCounts);
            newStatisticDev.setPrintCountLast(printCounts);
            newStatisticDev.setPrintMetersCountLast(printMitersCounts);

            newStatisticDev.setDeviceUpTimeHistory(deviceUpTimeHistory);

//            if (statisticDev != null) {
//
//                Long todayFirst = statisticDev.getDeviceUpTimeToday();
//                Long todayLast = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "DEVICE_UP_TIME_HISTORY"))
//                        .map(Item::getValue).map(Long::new).orElse(Const.DEFAULT_NULL_NUMBER);
//                Long todayEnd = Instant.now().getEpochSecond();
//                Long todayBegin = DateUtils.getTodayStartTime();
//                if (todayLast - todayFirst > todayEnd - todayBegin) {
//                    statisticDev = null;
//                }
//            }
            newStatisticDev.setSwipCountFirst(statisticDev == null ? newStatisticDev.getSwipCountLast() : calNewFirstVal(statisticDev.getSwipCountLast(), newStatisticDev.getSwipCountLast()));
            newStatisticDev.setContactlessCountFirst(statisticDev == null ? newStatisticDev.getContactlessCountLast() : calNewFirstVal(statisticDev.getContactlessCountLast(), newStatisticDev.getContactlessCountLast()));
            newStatisticDev.setContactCountFirst(statisticDev == null ? newStatisticDev.getContactCountLast() : calNewFirstVal(statisticDev.getContactCountLast(), newStatisticDev.getContactCountLast()));
            newStatisticDev.setPrintCountFirst(statisticDev == null ? newStatisticDev.getPrintCountLast() : calNewFirstVal(statisticDev.getPrintCountLast(), newStatisticDev.getPrintCountLast()));
            newStatisticDev.setPrintMetersCountFirst(statisticDev == null ? newStatisticDev.getPrintMetersCountLast() : calNewFirstVal(statisticDev.getPrintMetersCountLast(), newStatisticDev.getPrintMetersCountLast()));
            newStatisticDev.setDeviceUpTimeToday(statisticDev == null ? newStatisticDev.getDeviceUpTimeHistory() : calNewFirstDeviceUpTime(statisticDev.getDeviceUpTimeHistory(), newStatisticDev.getDeviceUpTimeHistory(), lastUploadTime));
            getSimInfo(dataObj, newStatisticDev,deviceOnlineCfgVo);
            statisticDevDao.saveStatisticDev(tableHash, newStatisticDev);
            statisticDev = newStatisticDev;
        } else {
            statisticDev.setOrgId(deviceBindInfo.getOrgId());
            //刷卡次数
            long cardSwipeCounts = getLongValueFromDeviceItem(dataObj, "CARD_SWIP_COUNTS");
            //更新
            statisticDev.setSwipCountFirst(calFirstVal(statisticDev.getSwipCountFirst(), statisticDev.getSwipCountLast(), cardSwipeCounts));
            statisticDev.setSwipCountLast(calLastVal(statisticDev.getSwipCountLast(),cardSwipeCounts));

            //挥卡次数
            long cardContactlessCounts = getLongValueFromDeviceItem(dataObj, "CARD_CONTACTLESS_COUNTS");
            statisticDev.setContactlessCountFirst(calFirstVal(statisticDev.getContactlessCountFirst(), statisticDev.getContactlessCountLast(), cardContactlessCounts));
            statisticDev.setContactlessCountLast(calLastVal(statisticDev.getContactlessCountLast(),cardContactlessCounts));

            //插卡次数
            long cardContactCounts = getLongValueFromDeviceItem(dataObj, "CARD_CONTACT_COUNTS");
            statisticDev.setContactCountFirst(calFirstVal(statisticDev.getContactCountFirst(), statisticDev.getContactCountLast(), cardContactCounts));
            statisticDev.setContactCountLast(calLastVal(statisticDev.getContactCountLast(),cardContactCounts));

            //打印次数
            long printCounts = getLongValueFromDeviceItem(dataObj, "PRINT_COUNTS");
            statisticDev.setPrintCountFirst(calFirstVal(statisticDev.getPrintCountFirst(), statisticDev.getPrintCountLast(), printCounts));
            statisticDev.setPrintCountLast(calLastVal(statisticDev.getPrintCountLast(),printCounts));

            //打印米数
            long printMitersCounts = getLongValueFromDeviceItem(dataObj, "PRINT_MITERS_COUNTS");
            statisticDev.setPrintMetersCountFirst(calFirstVal(statisticDev.getPrintMetersCountFirst(), statisticDev.getPrintMetersCountLast(), printMitersCounts));
            statisticDev.setPrintMetersCountLast(calLastVal(statisticDev.getPrintMetersCountLast(),printMitersCounts));

            //设备运行时间
            long deviceUpTimeHistory = getLongValueFromDeviceItem(dataObj, "DEVICE_UP_TIME_HISTORY");
            statisticDev.setDeviceUpTimeToday(calFirstVal(statisticDev.getDeviceUpTimeToday(), statisticDev.getDeviceUpTimeHistory(), deviceUpTimeHistory));
            statisticDev.setDeviceUpTimeHistory(calLastDeviceUpTime(statisticDev.getDeviceUpTimeHistory(),deviceUpTimeHistory,lastUploadTime));
            getSimInfo(dataObj, statisticDev,deviceOnlineCfgVo);
            statisticDevDao.updateStatisticDev(tableHash, statisticDev);
        }
        return statisticDev;
    }

    // 提取工具方法
    private long getLongValueFromDeviceItem(DataObj dataObj, String key) {
        return Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, key))
            .map(Item::getValue)
            .map(Long::valueOf)
            .orElse(Const.DEFAULT_NULL_NUMBER);
    }

    private void getSimInfo(DataObj dataObj, StatisticDev statisticDev,DeviceOnlineCfgVo deviceOnlineCfgVo){

        Item simCard = DataObjUtil.fetchDeviceItem(dataObj, "SIM_CARD",deviceOnlineCfgVo);
        if (simCard != null && StringUtils.isNotBlank(simCard.getValue())) {
            List<SimCardEntity> simCardList = JacksonUtil.str2Obj(simCard.getValue(), new TypeReference<List<SimCardEntity>>() {});
            Integer simStrength = Integer.MIN_VALUE;
            String simOperatorId = statisticDev.getSimOperatorId();
            for (SimCardEntity simCardEntity : simCardList) {
                // 终端取不到信号强度时，会送 Integer.MAX_VALUE 值，这边需要做特殊处理
                // 当终端送这个值时，需要当作没有信号
                if (simCardEntity.getSignalStrength() != null && !simCardEntity.getSignalStrength().equals(Integer.MAX_VALUE)) {
                    if(simCardEntity.getSignalStrength() > simStrength) {
                        simStrength = simCardEntity.getSignalStrength();
                        simOperatorId = simCardEntity.getOperatorId();
                    }
                }
            }
            statisticDev.setSimOperatorId(simOperatorId);
            if(simStrength != Integer.MIN_VALUE){
                if(statisticDev.getSimSignalStrength() != null) {
                    statisticDev.setSimSignalStrength(statisticDev.getSimSignalStrength() + simStrength);
                } else {
                    statisticDev.setSimSignalStrength(simStrength.doubleValue());
                }
                if(statisticDev.getSimSignalUpTime() != null) {
                    statisticDev.setSimSignalUpTime(statisticDev.getSimSignalUpTime() + 1);
                } else {
                    statisticDev.setSimSignalUpTime(1);
                }
            }
        }
    }


    /**
     * 保存终端状态数据
     *
     * @param dataObj
     * @param deviceOnlineCfgVo
     */
    private StatusDevice saveStatusDevice(DataObj dataObj, DeviceBindEntity deviceInfo, String devSn, BatteryInfoTerminalDto batteryInfo, DeviceOnlineCfgVo deviceOnlineCfgVo,Long lastUploadTime) {
        Long bindOperatorId = deviceInfo.getOperatorId();
        //先从库中取出数据，如果有
        StatusDevice oldData = statusDeviceDao.findDeviceStatus(dataObj.getSn(), dataObj.getOid());
        if (CollectionUtils.isEmpty(dataObj.getDevices())) {
            StatusDevice statusDevice = new StatusDevice();
            if(oldData != null){
                statusDevice.setLastUpdateTime(oldData.getUpdEpochsecond());
            }
            return statusDevice;
        }

        StatusDevice target = new StatusDevice();


       Long now  = Instant.now().getEpochSecond();
       if (oldData == null) {
           target.setOid(dataObj.getOid());
           target.setDevSn(dataObj.getSn());
       } else {
           BeanUtils.copyProperties(oldData, target);
           target.setLastUpdateTime(oldData.getUpdEpochsecond());
           //兼容旧终端电池信息是放在外面的
           if(batteryInfo == null) {
               // 电池更换时间处理，如果当前上送的电池SN与数据库中存的不一致，则更新电池的更换时间
               Item batterySnItem = DataObjUtil.fetchDeviceItem(dataObj, "BATTERY_SN");
               if (batterySnItem != null) {
                   String batterySn = batterySnItem.getValue();
                   if (StringUtils.isNotBlank(batterySn)) {
                       if (StringUtils.isBlank(oldData.getBatterySn()) || !oldData.getBatterySn().equals(batterySn)) {
                           target.setBatteryReplaceDate(now);
                       }
                   }
               } else {
                   // 如果取不到电池 SN, 判断库里面的电池是否正品字段是否有变更（原来库里面字段为空的不算），
                   // 有变更则也认为电池发生了替换，更新电池的替换时间
                   Item batteryQualityItem = DataObjUtil.fetchDeviceItem(dataObj, "BATTERY_QUALITY");
                   if (batteryQualityItem != null) {
                       String newBatteryQuality = batteryQualityItem.getValue();
                       if (StringUtils.isNotBlank(newBatteryQuality)) {
                           if (oldData.getBatteryQuality() == null ||
                                   !newBatteryQuality.equals(String.valueOf(oldData.getBatteryQuality()))) {
                               target.setBatteryReplaceDate(now);
                           }
                       }
                   }
               }
           }else{
               if (StringUtils.isNotBlank(batteryInfo.getBatterySn()) ) {
                   String batterySn = batteryInfo.getBatterySn();
                   if (StringUtils.isNotBlank(batterySn)) {
                       if (StringUtils.isBlank(oldData.getBatterySn()) || !oldData.getBatterySn().equals(batterySn)) {
                           target.setBatteryReplaceDate(now);
                       }
                   }
               } else {
                   // 如果取不到电池 SN, 判断库里面的电池是否正品字段是否有变更（原来库里面字段为空的不算），
                   // 有变更则也认为电池发生了替换，更新电池的替换时间
                   Integer batteryQuality = batteryInfo.getBatteryQuality();
                   if (batteryQuality != null) {
                       if (oldData.getBatteryQuality() == null ||
                               !batteryQuality.equals(oldData.getBatteryQuality())) {
                           target.setBatteryReplaceDate(now);
                       }
                   }
               }
           }
       }
       target.setUpdEpochsecond(Instant.now().getEpochSecond());
       //需要记录 旧的经纬度信息，用于跟新上送的比对
        String oldLatLng = target.getLatLng();

       /**
        * 反射 DevStatus的属性，带有注解 DevStatusAnnotation 的字段，需要去上传的属性里寻找数据填充
        *
        */
       setStatusDevice(dataObj,  deviceInfo,target,deviceOnlineCfgVo, devSn);
        if(StringUtils.isBlank(target.getDeviceModel())){
            target.setDeviceModel(deviceInfo.getModelCode());
        }
        //更新电池信息
        setBatteryInfo(target,batteryInfo);




        // 处理终端的经纬度信息
//        processGeoLocation(target, dataObj, bindOperatorId, devSn,deviceOnlineCfgVo);

        //新增DF5C 判断是否存储经纬度信息
        try {
            setLatLngInfo(dataObj,target,deviceOnlineCfgVo);
        } catch (Exception e) {
            log.error("setLatLngInfo error!");
        }

        try {
        processGeoLocationEnhanced(target, dataObj, bindOperatorId, devSn,deviceOnlineCfgVo,deviceInfo,oldLatLng);
        } catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Error processGeoLocationEnhanced", e));
        }
        //将sim卡数据转化拼接
        setSimInfomation(dataObj,target,deviceOnlineCfgVo);

        //设置wifi信息
        setWifiInfo(dataObj,target,deviceOnlineCfgVo);



        //获取存储信息
        Item storageModuleInfoItem = DataObjUtil.fetchDeviceItem(dataObj, "STORAGE_MODULE_INFO",deviceOnlineCfgVo);
        setStorageModuleInfo(storageModuleInfoItem,target);

        if (StringUtils.isNotBlank(target.getPrinterStatus()) && ("normal".equalsIgnoreCase(target.getPrinterStatus()))) {
           target.setPrinterStatus("0");
        }

        target.setOrgId(deviceInfo.getOrgId());

        //安全模块状态信息
        setSecurityTamper(target,dataObj);

       // 确定地理位置信息来源
       target.setLocationSource(getLocationSource(target.getLocationId()));
       //wifi信号可能有特殊字符，进行特殊处理
       Item ssidItem = DataObjUtil.fetchDeviceItem(dataObj, "SSID",deviceOnlineCfgVo);
       if(ssidItem!=null && StringUtils.isNotBlank(target.getSsid())) {
           String ssid = target.getSsid();
           int length = ssid.getBytes().length;
           if(length > 16) {
               ssid = ssid.substring(0, 14) + "..";
           }
           target.setSsid(HexUtils.toHexString(ssid.getBytes()));
       }
       if(StringUtils.isBlank(target.getPrinterStatus())){
           target.setPrinterStatus(null);
       }
       target.trimFields();
       if (target.getId() != null) {
           statusDeviceDao.updateByPrimaryKey(target);
       } else {
           statusDeviceDao.insertSelective(target);
       }
       try {
           sendManagement(oldData, target);
       } catch (AppBizException e) {
           e.printStackTrace();
       }
       // 记录旧的信息用于发送给预警平台
       // 如果库里有旧的记录，则记录旧的记录的sim卡序列号和apn
       // 如果没有，则直接记新的信息
       if(oldData != null) {
           //若为空则返回-
           if(StringUtils.isNotBlank(oldData.getDefaultApn())) {
               target.setOldDefaultApn(oldData.getDefaultApn());
           }
           String oldSimCardSn = Const.concatSimInfo(oldData.getSimCardSn(),oldData.getSimCardSn2());
           if(StringUtils.isNotBlank(oldSimCardSn)) {
               target.setOldSimCardSn(oldSimCardSn);
           }
       }
       return target;
    }

    /**
     *  更新电池信息
     */
    private void setBatteryInfo(StatusDevice target,BatteryInfoTerminalDto batteryInfo ){
        if(batteryInfo != null){
            target.setBatteryHealth(batteryInfo.getBatteryHealth());
            //如果不是设备不是加密电池，则不更新电池sn
            if(batteryInfo.getBatteryVerifiedState()!= null&&Const.VLDSTATE_VALID == batteryInfo.getBatteryVerifiedState()){
                target.setBatterySn(batteryInfo.getBatterySn());
            }
            target.setBatteryAvailable(batteryInfo.getBatteryAvailable());
            target.setBatteryCycles(batteryInfo.getCycleCount());
            target.setBatteryVerifiedState(batteryInfo.getBatteryVerifiedState());
            target.setBatteryOperationCounts(batteryInfo.getBatteryOperationCounts());
            target.setChargeStatus(batteryInfo.getIsCharging());
            target.setBatteryQuality(batteryInfo.getBatteryQuality());
            target.setBatteryProductionDate(batteryInfo.getBatteryProductionDate());
        }
    }

    /**
     * 反射 DevStatus的属性，带有注解 DevStatusAnnotation 的字段，需要去上传的属性里寻找数据填充
     *
     */
    private void setStatusDevice(DataObj dataObj, DeviceBindEntity deviceInfo,StatusDevice target,DeviceOnlineCfgVo deviceOnlineCfgVo,String devSn){
        for (Field field : StatusDevice.class.getDeclaredFields()) {
            DevStatusAnnotation annotation = field.getAnnotation(DevStatusAnnotation.class);
            if (annotation != null) {
                Item item = DataObjUtil.fetchDeviceItem(dataObj, annotation.uploadItem(),deviceOnlineCfgVo);
                if (item != null) {
                    insertException(item, target.getOid(), deviceInfo.getModelCode(), devSn);
                    //对值做格式化处理，并设置到对应的属性中
                    Object val = Optional.ofNullable(DevStatusFormatFactory.getFormat(annotation.formatter()))
                        .map(format -> format.format(item.getValue(), annotation.maxLen()))
                        .orElse(item.getValue());
                    //
                    field.setAccessible(true);
                    try {
                        field.set(target, val);

                    } catch (IllegalAccessException e) {
                        log.error(NestedExceptionUtils.buildMessage("Error when reflect setting", e));
                    }
                }else{
                    if(!DataObjUtil.getEnabled(deviceOnlineCfgVo,Const.PRE_DATA_COLL + annotation.uploadItem().toUpperCase())) {
                        //对值做格式化处理，并设置到对应的属性中
                        Object val = Optional.ofNullable(DevStatusFormatFactory.getFormat(annotation.formatter()))
                            .map(format -> format.format("", annotation.maxLen()))
                            .orElse("");
                        field.setAccessible(true);
                        try {
                            field.set(target, val);
                        } catch (IllegalAccessException e) {
                            log.error(NestedExceptionUtils.buildMessage("Error when reflect setting", e));
                        }
                    }
                }
            }
        }
    }

    /**
     * 根据 locationId 获取地理位置信息来源
     * @param locationId
     * @return
     */
    private String getLocationSource(String locationId){
        if(StringUtils.isNotBlank(locationId)) {
            if(locationId.equals("0")) {
                return LocationSourceEnum.DEV_GPS.getCode();
            } else if(locationId.equals("-1")) {
                return null;
            }else if(locationId.equals("1")) {
                return LocationSourceEnum.DEV_GOOGLE.getCode();
            } else {
                return LocationSourceEnum.DEV_BAIDU.getCode();
            }
        }
        return null;
    }

    /**
     * 安全触发状态
     * @param target
     * @param dataObj
     */
    private void setSecurityTamper(StatusDevice target,DataObj dataObj){
        Item securityTamper = DataObjUtil.fetchDeviceItem(dataObj, "SECURITY_TAMPER");
        if(securityTamper != null) {
            SecurityTamperDto securityTamperDto = new Gson().fromJson(securityTamper.getValue(), SecurityTamperDto.class);
            target.setSecurityTamperStatus(securityTamperDto.getStatus());
            String reason = "";
            if(!CollectionUtils.isEmpty(securityTamperDto.getReason())){
                reason = String.join(",", securityTamperDto.getReason());
            }
            target.setSecurityTamperReason(reason);
        }

    }

    /**
     * TOMS 2.1.9 新增内容
     * 终端上送的经纬度信息如果是空的，就需要根据终端上送的基站信息和 WiFi 信息获取到终端经纬度信息
     * 如果终端上送的经纬度信息不是空的， 直接以上送的经纬度信息为准
     *
     * @param statusDevice
     * @param dataObj
     * @param operatorId
     * @param devSn
     */
    private void processGeoLocation( StatusDevice statusDevice, DataObj dataObj, Long operatorId, String devSn,DeviceOnlineCfgVo deviceOnlineCfgVo) {
        Item latLng = DataObjUtil.fetchDeviceItem(dataObj, "LAT_LNG",deviceOnlineCfgVo);
        boolean sendLocationIsNull = latLng == null;
        if(latLng != null && StringUtils.isNotBlank(latLng.getValue())){
            statusDevice.setLastValidGpsTime(Instant.now().getEpochSecond());
            statusDevice.setGpsStatus(Const.VLDSTATE_VALID);
        }else{
            statusDevice.setGpsStatus(Const.VLDSTATE_INVALID);
        }
        log.debug("Process geo location, device origin location:" + statusDevice.getLatLng());
        if (sendLocationIsNull&&DataObjUtil.getEnabled(deviceOnlineCfgVo, CollectItemEnum.AIDED_POSITIONING.getDesc())) {
            log.debug("The geographic location information provided by the device is empty, and the geographic location information of the base station is taken.");
            Item baseStation = DataObjUtil.fetchDeviceItem(dataObj, ItemEnum.BASE_STATION.getKey(),deviceOnlineCfgVo);
            Item wifiScan = DataObjUtil.fetchDeviceItem(dataObj, ItemEnum.WIFI_SCAN.getKey(),deviceOnlineCfgVo);
            if (baseStation != null || wifiScan != null) {
                DeviceGeoLocationRequest request = new DeviceGeoLocationRequest();
                request.setDevSn(devSn);
                if (baseStation != null) {
                    List<BaseStationEntity> baseStationEntities = JacksonUtil.str2Obj(baseStation.getValue(), new TypeReference<List<BaseStationEntity>>() {
                    });
                    if (baseStationEntities != null && baseStationEntities.size() > 0) {
                        List<CellTower> cellTowers = new ArrayList<>();
                        baseStationEntities.forEach(entity -> {
                            CellTower tower = new CellTower();
                            tower.setCellId(entity.getCid());
                            tower.setLocationAreaCode(entity.getLac());
                            tower.setMobileCountryCode(entity.getMcc());
                            tower.setMobileNetworkCode(entity.getMnc());
                            cellTowers.add(tower);
                        });
                        request.setCellTowers(cellTowers);
                    }
                }
                if (wifiScan != null) {
                    List<WifiScanEntity> wifiScanEntities = JacksonUtil.str2Obj(wifiScan.getValue(), new TypeReference<List<WifiScanEntity>>() {
                    });
                    if (wifiScanEntities != null && wifiScanEntities.size() > 0) {
                        List<WifiAccessPoint> wifiAccessPoints = new ArrayList<>();
                        wifiScanEntities.forEach(entity -> {
                            WifiAccessPoint point = new WifiAccessPoint();
                            point.setMacAddress(entity.getMac());
                            wifiAccessPoints.add(point);
                        });
                        request.setWifiAccessPoints(wifiAccessPoints);
                    }
                }
                log.debug("Get location by base station and wifi, request: " + request.toString());
                DeviceGeoLocationResponse response = operatorDeviceServiceApi.getDeviceGeoLocation(operatorId, request);
                if (response != null) {
                    log.debug("Get location by base station and wifi, response: " + response.toString());
                    statusDevice.setLocationFromStation(true);
                    statusDevice.setLatLng(latLngFmt.format(response.getLat(), response.getLng()));
                    statusDevice.setLastValidGpsTime(Instant.now().getEpochSecond());
                    statusDevice.setGpsStatus(Const.VLDSTATE_VALID);
                } else {

                    log.warn("Get location by base station and wifi, response is null");
                }
            }
        }
    }

    /**
     *   * TOMS 2.5.08 新增内容
     *      * DF4E = 1, DF5C=1        终端百度定位+ 辅助提升精度（谷歌 API）
     *      * DF4E = 1, DF5C=0        根据上送的辅助定位信息，谷歌api定位,节能算法
     *      *
     * @param statusDevice
     * @param dataObj
     * @param operatorId
     * @param devSn
     * @param deviceOnlineCfgVo
     */

    private void processGeoLocationEnhanced(StatusDevice statusDevice, DataObj dataObj, Long operatorId, String devSn, DeviceOnlineCfgVo deviceOnlineCfgVo, DeviceBindEntity deviceInfo,String oldLatLng) {
        Item latLng = DataObjUtil.fetchDeviceItem(dataObj, "LAT_LNG",deviceOnlineCfgVo);
        boolean hasValidLatLng = latLng != null && StringUtils.isNotBlank(latLng.getValue());
        if(latLng != null && StringUtils.isNotBlank(latLng.getValue())){
            statusDevice.setLastValidGpsTime(Instant.now().getEpochSecond());
            statusDevice.setGpsStatus(Const.VLDSTATE_VALID);
        }else{
            statusDevice.setGpsStatus(Const.VLDSTATE_INVALID);
        }
        log.debug("Process geo location, device origin location:" + statusDevice.getLatLng());

        boolean aidedPositioningEnabled = DataObjUtil.getEnabled(deviceOnlineCfgVo,
                CollectItemEnum.AIDED_POSITIONING.getDesc());
       log.debug(deviceOnlineCfgVo.getDataCollect());
        boolean locationModeEnabled = DataObjUtil.getEnabled(deviceOnlineCfgVo,
                 CollectItemEnum.LOCATION_MODE.getDesc());



        log.debug("Process geo location, device origin location: {}, aidedEnabled: {}, locationModeEnabled: {}",
                statusDevice.getLatLng(), aidedPositioningEnabled, locationModeEnabled);

        //记录api的月活跃
        LocationActDevMonthly locationActDevMonthly = new LocationActDevMonthly();
        locationActDevMonthly.setLocationType(Const.LocationType.API);
        locationActDevMonthly.setLocationProvider(Const.LocationProvider.GOOGLE);
        locationActDevMonthly.setDevSn(devSn);
        locationActDevMonthly.setModelCode(deviceInfo.getModelCode());
        locationActDevMonthly.setMonth(DateUtils.getCurrentYearMonth());
        locationActDevMonthly.setOrgId(deviceInfo.getOrgId());
        locationActDevMonthly.setOid(dataObj.getOid());
        locationActDevMonthly.setMerchantId(deviceInfo.getMerchantId() != null ? deviceInfo.getMerchantId() : -1L);
//        OperatorEntity entity = operatorApiService.findById(operatorId);


        //api调用流水记录
        MapApiUsageDetail mapApiUsageDetail = new MapApiUsageDetail();
        mapApiUsageDetail.setApiType(Const.LocationProvider.GOOGLE);
        mapApiUsageDetail.setDevSn(devSn);
        mapApiUsageDetail.setOid(dataObj.getOid());
        mapApiUsageDetail.setOrgId(deviceInfo.getOrgId());
        mapApiUsageDetail.setMerchantId(deviceInfo.getMerchantId());
        mapApiUsageDetail.setMerchantId(deviceInfo.getMerchantId() != null ? deviceInfo.getMerchantId() : -1L);
        mapApiUsageDetail.setModelCode(deviceInfo.getModelCode());


        if (aidedPositioningEnabled && locationModeEnabled) {
            //是否开启提升精度
            enableImproveAccuracy(statusDevice,latLng,deviceOnlineCfgVo,dataObj,devSn,operatorId,locationActDevMonthly,mapApiUsageDetail,oldLatLng);

        } else if (aidedPositioningEnabled && !locationModeEnabled) {
            // 场景2: 是否通过优化算法判断
            enableOptimizationAlgorithm(statusDevice, dataObj, hasValidLatLng,deviceOnlineCfgVo,devSn,operatorId,locationActDevMonthly,mapApiUsageDetail);

        }

    }


    /**
     *
     * * 判断是否开启提升精度
     * 场景: AIDED_POSITIONING=true, LOCATION_MODE=true
     * @return
    */
    private void enableImproveAccuracy(StatusDevice statusDevice,Item latLng, DeviceOnlineCfgVo deviceOnlineCfgVo, DataObj dataObj, String devSn ,Long operatorId,LocationActDevMonthly locationActDevMonthly,MapApiUsageDetail mapApiUsageDetail,String oldLatLngStr) {
        log.debug("Check whether to enable improve accuracy: AIDED_POSITIONING=true, LOCATION_MODE=true");

        if(!tdasProperties.isEnablePrecisionEnhancement()){
            log.info("isEnablePrecisionEnhancement: {}", tdasProperties.isEnablePrecisionEnhancement());
            return ;
        }

        boolean hasValidLatLng = latLng != null && StringUtils.isNotBlank(latLng.getValue());

        if (hasValidLatLng) {
            // 解析新上送的经纬度
            LatLngEntity newLatLngEntity = JacksonUtil.str2Obj(latLng.getValue(), new TypeReference<LatLngEntity>() {});
            if (newLatLngEntity == null || StringUtils.isBlank(newLatLngEntity.getLat()) || StringUtils.isBlank(newLatLngEntity.getLng())) {
                log.debug("Failed to parse new uploaded latitude and longitude, need to get location");
                return ;
            }

            double newLat = Double.parseDouble(newLatLngEntity.getLat());
            double newLng = Double.parseDouble(newLatLngEntity.getLng());

            // 获取数据库中存储的旧经纬度数据 (格式: "lat,lng")
//            String oldLatLngStr = statusDevice.getLatLng();
//              String oldLatLngStr = oldLatLng;
            if (StringUtils.isBlank(oldLatLngStr)) {
                // 数据库中没有旧数据，直接覆盖
                log.debug("No historical latitude and longitude in database");
                statusDevice.setLatLng(latLngFmt.format(newLatLngEntity.getLat(), newLatLngEntity.getLng()));
                statusDevice.setLastValidGpsTime(Instant.now().getEpochSecond());
                return ;
            }

            // 解析旧经纬度
            String[] oldLatLngArray = oldLatLngStr.split(",");
            if (oldLatLngArray.length < 2) {
                log.debug("Invalid historical latitude and longitude format in database: {}", oldLatLngStr);
                return ;
            }

            try {
                double oldLat = Double.parseDouble(oldLatLngArray[0].trim());
                double oldLng = Double.parseDouble(oldLatLngArray[1].trim());

                // 计算经纬度偏差
                double latDiff = Math.abs(newLat - oldLat);
                double lngDiff = Math.abs(newLng - oldLng);

                // 判断偏差是否超过0.002°，超过则需要提升精度
                boolean needImprove = latDiff > 0.002 || lngDiff > 0.002;

                log.debug("Old location in DB: ({}, {}), New uploaded location: ({}, {}), Lat diff: {}, Lng diff: {}, Need improve accuracy: {}",
                        oldLat, oldLng, newLat, newLng, latDiff, lngDiff, needImprove);
               if(needImprove){
                   List<String> currentBaseStationKeys = new ArrayList<>();
                   List<String> currentWifiKeys = new ArrayList<>();
                   if(DataObjUtil.getEnabled(deviceOnlineCfgVo, CollectItemEnum.AIDED_POSITIONING.getDesc())) {
                       Item baseStation = DataObjUtil.fetchDeviceItem(dataObj, ItemEnum.BASE_STATION.getKey(), deviceOnlineCfgVo);
                       Item wifiScan = DataObjUtil.fetchDeviceItem(dataObj, ItemEnum.WIFI_SCAN.getKey(), deviceOnlineCfgVo);
                       if (baseStation != null || wifiScan != null) {
                           DeviceGeoLocationRequest request = new DeviceGeoLocationRequest();
                           request.setDevSn(devSn);
                           if (baseStation != null) {
                               List<BaseStationEntity> baseStationEntities = JacksonUtil.str2Obj(baseStation.getValue(), new TypeReference<List<BaseStationEntity>>() {
                               });


                               if (baseStationEntities != null && baseStationEntities.size() > 0) {

                                   List<CellTower> cellTowers = new ArrayList<>();
                                   baseStationEntities.forEach(entity -> {
                                       CellTower tower = new CellTower();
                                       tower.setCellId(entity.getCid());
                                       tower.setLocationAreaCode(entity.getLac());
                                       tower.setMobileCountryCode(entity.getMcc());
                                       tower.setMobileNetworkCode(entity.getMnc());
                                       cellTowers.add(tower);
                                   });
                                   request.setCellTowers(cellTowers);

                                   baseStationEntities.sort((a, b) -> {
                                       int levelA = parseSignalLevel(a.getLevel());
                                       int levelB = parseSignalLevel(b.getLevel());
                                       return Integer.compare(levelB, levelA);
                                   });
                                   //转成存储数据
                                   for (BaseStationEntity station : baseStationEntities) {
                                       String key = String.format("%d:%d:%d:%d",
                                               station.getMcc(), station.getMnc(), station.getLac(), station.getCid());
                                       currentBaseStationKeys.add(key);
                                   }

                               }
                           }
                           if (wifiScan != null) {
                               List<WifiScanEntity> wifiScanEntities = JacksonUtil.str2Obj(wifiScan.getValue(), new TypeReference<List<WifiScanEntity>>() {
                               });

                               if (wifiScanEntities != null && wifiScanEntities.size() > 0) {
                                   List<WifiAccessPoint> wifiAccessPoints = new ArrayList<>();
                                   wifiScanEntities.forEach(entity -> {
                                       WifiAccessPoint point = new WifiAccessPoint();
                                       point.setMacAddress(entity.getMac());
                                       wifiAccessPoints.add(point);
                                   });
                                   request.setWifiAccessPoints(wifiAccessPoints);

                                   //按信号强度排序
                                   wifiScanEntities.sort((a, b) -> {
                                       int levelA = parseSignalLevel(a.getLevel());
                                       int levelB = parseSignalLevel(b.getLevel());
                                       return Integer.compare(levelB, levelA);
                                   });

                                   // 转换为字符串数组（MAC地址）
                                   int count = 0;
                                   for (WifiScanEntity wifi : wifiScanEntities) {
                                       if (count >= 5) break;
                                       currentWifiKeys.add(wifi.getMac());
                                       count++;
                                   }

                               }
                           }

                           DeviceGeoLocationResponse response = operatorDeviceServiceApi.getDeviceGeoLocation(operatorId, request);

                           if (response != null) {
                               log.debug("Get location by base station and wifi, response: " + response.toString());
                               statusDevice.setLocationFromStation(true);
                               statusDevice.setLatLng(latLngFmt.format(response.getLat(), response.getLng()));
                               statusDevice.setLastValidGpsTime(Instant.now().getEpochSecond());
                               statusDevice.setGpsStatus(Const.VLDSTATE_VALID);

                               //填充流水信息
                               mapApiUsageDetail.setResultStatus(Const.LocationResult.SUCCESS);
                               String cellInfoJson = JacksonUtil.obj2Str(currentBaseStationKeys);
                               String wifiInfoJson = JacksonUtil.obj2Str(currentWifiKeys);
                               mapApiUsageDetail.setCellInfo(cellInfoJson);
                               mapApiUsageDetail.setWifiInfo(wifiInfoJson);

                           } else {
                               mapApiUsageDetail.setResultStatus(Const.LocationResult.FAILD);
                               log.warn("Get location by base station and wifi, response is null");
                           }
                           //记录月活跃
                           locationActDevMonthlyService.insert(locationActDevMonthly);
                           //记录流水
                           List<MapApiUsageDetail> list = new ArrayList<>();
                           list.add(mapApiUsageDetail);
                           remoteGeoLocationApi.saveDetail(list);

                       }
                   }
               }


            } catch (NumberFormatException e) {
                log.error("Failed to parse historical latitude and longitude: {}", oldLatLngStr, e);

            }

        }


    }

    /**
     * 免费模式，节能算法
     * 场景: AIDED_POSITIONING=true, LOCATION_MODE=false
     * @return true-需要调用谷歌定位（节能算法后决定），false-不调用
     */
    private void enableOptimizationAlgorithm(StatusDevice statusDevice, DataObj dataObj, boolean hasValidLatLng, DeviceOnlineCfgVo deviceOnlineCfgVo, String devSn ,Long operatorId,LocationActDevMonthly locationActDevMonthly,MapApiUsageDetail mapApiUsageDetail) {

        // 一天限制一次api定位
        Long lastValidGpsTime = statusDevice.getLastValidGpsTime();
        if (isSameDay(lastValidGpsTime)) {
            log.debug("Last valid GPS time is today, skip location to save energy");
            return ;
        }

        if (hasValidLatLng) {
            log.debug("Has valid latitude and longitude, skip google location");
            return ;
        }

        if (!hasValidLatLng&&DataObjUtil.getEnabled(deviceOnlineCfgVo, CollectItemEnum.AIDED_POSITIONING.getDesc())) {
            log.debug("No valid latitude and longitude, try to get location by base station and wifi");
            Item baseStation = DataObjUtil.fetchDeviceItem(dataObj, ItemEnum.BASE_STATION.getKey(), deviceOnlineCfgVo);
            Item wifiScan = DataObjUtil.fetchDeviceItem(dataObj, ItemEnum.WIFI_SCAN.getKey(), deviceOnlineCfgVo);
            List<String> currentBaseStationKeys = new ArrayList<>();
            List<String> currentWifiKeys = new ArrayList<>();
            if (baseStation != null || wifiScan != null) {
                DeviceGeoLocationRequest request = new DeviceGeoLocationRequest();
                request.setDevSn(devSn);
                if (baseStation != null) {
                    List<BaseStationEntity> baseStationEntities = JacksonUtil.str2Obj(baseStation.getValue(), new TypeReference<List<BaseStationEntity>>() {
                    });


                    if (baseStationEntities != null && baseStationEntities.size() > 0) {
                        List<CellTower> cellTowers = new ArrayList<>();
                        baseStationEntities.forEach(entity -> {
                            CellTower tower = new CellTower();
                            tower.setCellId(entity.getCid());
                            tower.setLocationAreaCode(entity.getLac());
                            tower.setMobileCountryCode(entity.getMcc());
                            tower.setMobileNetworkCode(entity.getMnc());
                            cellTowers.add(tower);
                        });
                        request.setCellTowers(cellTowers);

                        baseStationEntities.sort((a, b) -> {
                            int levelA = parseSignalLevel(a.getLevel());
                            int levelB = parseSignalLevel(b.getLevel());
                            return Integer.compare(levelB, levelA);
                        });
                        //转成存储数据
                        for (BaseStationEntity station : baseStationEntities) {
                            String key = String.format("%d:%d:%d:%d",
                                    station.getMcc(), station.getMnc(), station.getLac(), station.getCid());
                            currentBaseStationKeys.add(key);
                        }

                    }
                }
                if (wifiScan != null) {
                    List<WifiScanEntity> wifiScanEntities = JacksonUtil.str2Obj(wifiScan.getValue(), new TypeReference<List<WifiScanEntity>>() {
                    });

                    if (wifiScanEntities != null && wifiScanEntities.size() > 0) {
                        List<WifiAccessPoint> wifiAccessPoints = new ArrayList<>();
                        wifiScanEntities.forEach(entity -> {
                            WifiAccessPoint point = new WifiAccessPoint();
                            point.setMacAddress(entity.getMac());
                            wifiAccessPoints.add(point);
                        });
                        request.setWifiAccessPoints(wifiAccessPoints);
                       //按信号强度排序
                        wifiScanEntities.sort((a, b) -> {
                            int levelA = parseSignalLevel(a.getLevel());
                            int levelB = parseSignalLevel(b.getLevel());
                            return Integer.compare(levelB, levelA);
                        });

                        // 转换为字符串数组（MAC地址）
                        int count = 0;
                        for (WifiScanEntity wifi : wifiScanEntities) {
                            if (count >= 5) break;
                            currentWifiKeys.add(wifi.getMac());
                            count++;
                        }
                    }
                }

                //判断存储的基站和wifi信息是否存在,不存在直接做api定位
                LocationResult locationResult =  remoteGeoLocationApi.selectLastLocationByDevSn(devSn);
                boolean needGoogleLocation = true;
                if(locationResult != null&&StringUtils.isNotBlank(locationResult.getCellInfo())&&StringUtils.isNotBlank(locationResult.getWifiInfo())){
                    // 获取数据库中上一次保存的基站信息（存储格式：["460:1:54110:12345678", "460:1:54110:87654321"]）
                    List<String> lastBaseStationKeys = JacksonUtil.str2Obj(locationResult.getCellInfo(), new TypeReference<List<String>>() {});

                    // 获取数据库中上一次保存的WiFi信息（存储格式：["AA:BB:CC:DD:EE:01", "AA:BB:CC:DD:EE:02"]）
                    List<String> lastWifiKeys = JacksonUtil.str2Obj(locationResult.getWifiInfo(), new TypeReference<List<String>>() {});
                    // 计算基站匹配率（直接比较字符串数组）
                    double baseStationMatchRate = calculateMatchRate(lastBaseStationKeys, currentBaseStationKeys);

                    // 计算WiFi匹配率（直接比较字符串数组）
                    double wifiMatchRate = calculateMatchRate(lastWifiKeys, currentWifiKeys);

                    log.debug("Base station match rate: {}% (last: {}, current: {}), WiFi match rate: {}% (last: {}, current: {})",
                            String.format("%.2f", baseStationMatchRate * 100),
                            lastBaseStationKeys != null ? lastBaseStationKeys.size() : 0,
                            currentBaseStationKeys.size(),
                            String.format("%.2f", wifiMatchRate * 100),
                            lastWifiKeys != null ? lastWifiKeys.size() : 0,
                            currentWifiKeys.size());

                    // 节能算法：匹配率越高，说明设备移动较小，越不需要重新定位
                    // 基站匹配率 > 70% 且 WiFi匹配率 > 60% 时，认为位置变化不大，不调用定位
                     needGoogleLocation = !(baseStationMatchRate > 0.7 && wifiMatchRate > 0.6);

                }

               if(needGoogleLocation){
                   DeviceGeoLocationResponse response = operatorDeviceServiceApi.getDeviceGeoLocation(operatorId, request);
                   if (response != null) {
                       log.debug("Get location by base station and wifi, response: " + response.toString());
                       statusDevice.setLocationFromStation(true);
                       statusDevice.setLatLng(latLngFmt.format(response.getLat(), response.getLng()));
                       statusDevice.setLastValidGpsTime(Instant.now().getEpochSecond());
                       statusDevice.setGpsStatus(Const.VLDSTATE_VALID);

                       //填充流水信息
                       mapApiUsageDetail.setResultStatus(Const.LocationResult.SUCCESS);
                       String cellInfoJson = JacksonUtil.obj2Str(currentBaseStationKeys);
                       String wifiInfoJson = JacksonUtil.obj2Str(currentWifiKeys);
                       mapApiUsageDetail.setCellInfo(cellInfoJson);
                       mapApiUsageDetail.setWifiInfo(wifiInfoJson);
                   } else {
                       mapApiUsageDetail.setResultStatus(Const.LocationResult.FAILD);
                       if(!currentBaseStationKeys.isEmpty()){
                           String cellInfoJson = JacksonUtil.obj2Str(currentBaseStationKeys);
                           mapApiUsageDetail.setCellInfo(cellInfoJson);
                       }
                       if(!currentWifiKeys.isEmpty()){
                           String wifiInfoJson = JacksonUtil.obj2Str(currentWifiKeys);
                           mapApiUsageDetail.setWifiInfo(wifiInfoJson);
                       }


                       log.warn("Get location by base station and wifi, response is null");
                   }

                   //记录月活跃
                   locationActDevMonthlyService.insert(locationActDevMonthly);
                   //记录流水
                   List<MapApiUsageDetail> list = new ArrayList<>();
                   list.add(mapApiUsageDetail);
                   remoteGeoLocationApi.saveDetail(list);
               }
            }
        }
    }

    /**
     * 计算匹配率
     * @param lastList 上次保存的字符串列表
     * @param currentList 当前上送的字符串列表
     * @return 匹配率 (0.0 ~ 1.0)
     */
    private double calculateMatchRate(List<String> lastList, List<String> currentList) {
        // 如果上次没有数据，返回0（需要定位）
        if (lastList == null || lastList.isEmpty()) {
            return 0.0;
        }

        // 如果当前没有数据，返回0（需要定位）
        if (currentList == null || currentList.isEmpty()) {
            return 0.0;
        }

        // 构建当前数据的Set，用于快速查找
        Set<String> currentSet = new HashSet<>(currentList);

        // 按顺序逐位比较前N个（取上次列表的长度）
        int matchCount = 0;
        int compareCount = Math.min(lastList.size(), currentList.size());

        for (int i = 0; i < compareCount; i++) {
            String lastItem = lastList.get(i);
            if (currentSet.contains(lastItem)) {
                matchCount++;
            }
        }

        // 匹配率 = 匹配数量 ÷ 上次数据总数 × 100%
        return (double) matchCount / lastList.size();
    }

    /**
     * 解析信号强度值
     */
    private int parseSignalLevel(String level) {
        if (StringUtils.isBlank(level)) {
            return -100;
        }
        try {
            String numericLevel = level.replaceAll("[^0-9-]", "");
            return Integer.parseInt(numericLevel);
        } catch (NumberFormatException e) {
            return -100;
        }
    }

    /**
     * 判断是否为同一天
     */
    private boolean isSameDay(Long timestamp) {
        if (timestamp == null) {
            return false;
        }
        Instant instant = Instant.ofEpochSecond(timestamp);
        LocalDateTime lastTime = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
        LocalDateTime now = LocalDateTime.now();
        return lastTime.toLocalDate().equals(now.toLocalDate());
    }


    /**
     * 保存设备应用信息
     *
     * @param dataObj
     */
    private Long saveStatisticApp(DataObj dataObj, DeviceBindEntity deviceBindInfo, String dataFrom,Long lastUploadTime) {
        if (CollectionUtils.isEmpty(dataObj.getApps())) {
            return 0L;
        }
        Long trafficCellularSum = 0L;
        String oid = dataObj.getOid();
        String sn = dataObj.getSn();
        if (StringUtils.isBlank(oid)) {
            log.error("oid is null");
        }
        if (StringUtils.isBlank(sn)) {
            log.error("sn is null");
        }
        final DeviceBindEntity finalDeviceBindEntity = deviceBindInfo;

        final String collectDate = StringUtils.defaultString(dataObj.getCollectionDate(), DateUtils.zeroZoneDate());

        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        String cellularType = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "NETWORK_TYPE"))
                .map(Item::getValue).map(String::new).orElse("");
        //写表
        BiConsumer<StatisticApp, AppItem> saveAppItemConsumer = (statApp, appItem) -> {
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
            if (statApp != null) {
                Long todayLast = Long.valueOf(appItem.getStatItems().stream()
                        .filter(item -> item.getItemkey().equalsIgnoreCase("APP_USAGE_COUNTS"))
                        .findFirst()
                        .map(Item::getValue).orElse("0"));
                Long todayFirst = statApp.getAppUsageFirst();
                Long todayEnd = Instant.now().getEpochSecond();
                Long todayBegin = DateUtils.getTodayStartTime();
                if (todayLast - todayFirst > todayEnd - todayBegin) {
                    statApp = null;
                }

            }
            //初始化，以防止终端未上送字段
            if(statApp != null){
                statisticApp.setAppUsageFirst(statApp.getAppUsageLast());
                statisticApp.setAppUsageLast(statApp.getAppUsageLast());
                statisticApp.setTrafficCellularFirst(statApp.getTrafficCellularLast());
                statisticApp.setTrafficCellularLast(statApp.getTrafficCellularLast());
                statisticApp.setTrafficWifiFirst(statApp.getTrafficWifiLast());
                statisticApp.setTrafficWifiLast(statApp.getTrafficWifiLast());
                statisticApp.setTrafficLanFirst(statApp.getTrafficLanLast());
                statisticApp.setTrafficLanLast(statApp.getTrafficLanLast());
            }else{
                statisticApp.setAppUsageFirst(Const.DEFAULT_NULL_NUMBER);
                statisticApp.setAppUsageLast(Const.DEFAULT_NULL_NUMBER);
                statisticApp.setTrafficCellularFirst(Const.DEFAULT_NULL_NUMBER);
                statisticApp.setTrafficCellularLast(Const.DEFAULT_NULL_NUMBER);
                statisticApp.setTrafficWifiFirst(Const.DEFAULT_NULL_NUMBER);
                statisticApp.setTrafficWifiLast(Const.DEFAULT_NULL_NUMBER);
                statisticApp.setTrafficLanFirst(Const.DEFAULT_NULL_NUMBER);
                statisticApp.setTrafficLanLast(Const.DEFAULT_NULL_NUMBER);
            }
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
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_TRAFFIC")) {
                        Long lastValue = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                        statisticApp.setTrafficCellularFirst(statApp == null ? lastValue : calNewFirstVal(statApp.getTrafficCellularLast(), lastValue));
                        statisticApp.setTrafficCellularLast(lastValue);
                    } else if (statItem.getItemkey().equalsIgnoreCase("TRAFFIC_LAN")) {
                        Long lastValue = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                        statisticApp.setTrafficLanFirst(statApp == null ? lastValue : calNewFirstVal(statApp.getTrafficLanLast(), lastValue));
                        statisticApp.setTrafficLanLast(lastValue);
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_WIFI_TRAFFIC")) {
                        Long lastValue = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                        statisticApp.setTrafficWifiFirst(statApp == null ? lastValue : calNewFirstVal(statApp.getTrafficWifiLast(), lastValue));
                        statisticApp.setTrafficWifiLast(lastValue);
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_USAGE_COUNTS")) {
                        Long lastValue = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                        statisticApp.setAppUsageFirst(statApp == null ? lastValue : calNewFirstAppUsageTime(statApp.getAppUsageLast(), lastValue,lastUploadTime));
                        statisticApp.setAppUsageLast(lastValue);
                    }
                }
            }
            //一条条存，后面得改批量
            statisticAppDao.saveStatisticApp(tableHash, statisticApp);
        };

        //更新表
        BiConsumer<StatisticApp, AppItem> updateAppItemConsumer = (statApp, appItem) -> {
            Long newlast = 0L;
            //若流量类型不为wifi，则变更蜂窝流量类型
            if (!"1".equals(cellularType)) {
                statApp.setCellularType(cellularType);
            }
            if (!CollectionUtils.isEmpty(appItem.getStatItems())) {
                for (Item statItem : appItem.getStatItems()) {
                    if (statItem.getItemkey().equalsIgnoreCase("APP_VERSION_NAME")) {
                        //兼容旧版
                        statApp.setAppVersion(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_EVENT_UPDATE")) {
                        statApp.setUpdateCount(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_EVENT_INSTALL")) {
                        statApp.setInstallCount(Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0"));
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_TRAFFIC")) {
                        newlast = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                        statApp.setTrafficCellularFirst(calFirstTraffic(statApp.getTrafficCellularFirst(), statApp.getTrafficCellularLast(), newlast));
                        statApp.setTrafficCellularLast(calLastTraffic(statApp.getTrafficCellularLast(), newlast));
                    } else if (statItem.getItemkey().equalsIgnoreCase("TRAFFIC_LAN")) {
                        newlast = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                        statApp.setTrafficLanFirst(calFirstTraffic(statApp.getTrafficLanFirst(), statApp.getTrafficLanLast(), newlast));
                        statApp.setTrafficLanLast(calLastTraffic(statApp.getTrafficLanLast(), newlast));

                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_WIFI_TRAFFIC")) {
                        newlast = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                        statApp.setTrafficWifiFirst(calFirstTraffic(statApp.getTrafficWifiFirst(), statApp.getTrafficWifiLast(), newlast));
                        statApp.setTrafficWifiLast(calLastTraffic(statApp.getTrafficWifiLast(), newlast));
                    } else if (statItem.getItemkey().equalsIgnoreCase("APP_USAGE_COUNTS")) {
                        newlast = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                        statApp.setAppUsageFirst(calFirstVal(statApp.getAppUsageFirst(), statApp.getAppUsageLast(), newlast));
                        statApp.setAppUsageLast(calLastDeviceUpTime(statApp.getAppUsageLast(), newlast,lastUploadTime));
                    }
                }
                statisticAppDao.updateStatisticApp(tableHash, statApp);
            }
        };
        List<StatisticApp> statisticApps = null;
        if(lastUploadTime != null) {
            LocalDateTime endTime = org.fty.web.base.util.DateUtils.toZonedLocalDateTime(lastUploadTime, ZoneId.systemDefault().getId());
            String endDate = org.fty.web.base.util.DateUtils.format(endTime, "yyyyMMdd");
            LocalDateTime beginTime = org.fty.web.base.util.DateUtils.daysDelta(1 - tdasProperties.getDataRetentionTime().getStatisticApp());
            String beginDate = org.fty.web.base.util.DateUtils.format(beginTime, "yyyyMMdd");
            List<String> days = DateUtils.dayslist(beginDate, endDate);
            for (int i = days.size() - 1; i >= 0; i--) {
                String day = days.get(i);
                statisticApps = statisticAppDao.findAllStatisticApp(tableHash, oid, sn, day);
                if (!CollectionUtils.isEmpty(statisticApps)) {
                    break;
                }
            }
        }
        List<AppItem> appItemList = dataObj.getApps();
        List<StatisticApp> statisticAppList = new ArrayList<>();
        List<StatisticApp> updateList = new ArrayList<>();
        for (AppItem appItem : appItemList) {
            String appVersion = appItem.getStatItems().stream()
                    .filter(item -> item.getItemkey().equalsIgnoreCase("APP_VERSION_NAME"))
                    .findFirst()
                    .map(Item::getValue).orElse("0");
            Long trafficCellular = Long.valueOf(appItem.getStatItems().stream()
                    .filter(item -> item.getItemkey().equalsIgnoreCase("APP_TRAFFIC"))
                    .findFirst()
                    .map(Item::getValue).orElse("0"));
            trafficCellularSum += trafficCellular;
            StatisticApp statisticApp = findLatestDataByPackage(statisticApps, appItem.getPckgName());
            if (statisticApp == null || (!collectDate.equals(statisticApp.getCollectionDate()))) {
                //写表
                StatisticApp statisticApp1 =buildNewStatisticApp(oid,sn,collectDate,cellularType,deviceBindInfo,appItem,statisticApp,lastUploadTime);
                statisticAppList.add(statisticApp1);
//                saveAppItemConsumer.accept(statisticApp, appItem);
            } else {
                //更新表
                updateStatisticApp(statisticApp,appItem,lastUploadTime,cellularType);
                updateList.add(statisticApp);

//                updateAppItemConsumer.accept(statisticApp, appItem);
            }
        }
        if(!CollectionUtils.isEmpty(statisticAppList)){
            statisticAppDao.batchInsertStatisticApp(tableHash,statisticAppList);
        }
        if(!CollectionUtils.isEmpty(updateList)){
            statisticAppDao.batchUpdateStatisticApp(tableHash,updateList);
        }
        return trafficCellularSum;
    }

    /**
     * 构建新的 StatisticApp 对象
     */
    private StatisticApp buildNewStatisticApp(String oid, String sn, String collectDate, String cellularType,
                                              DeviceBindEntity deviceBindEntity, AppItem appItem,
                                              StatisticApp statApp, Long lastUploadTime) {
        StatisticApp statisticApp = new StatisticApp();
        statisticApp.setOid(oid);
        statisticApp.setOrgId(deviceBindEntity.getOrgId());
        //若商户为空，则填值为-1
        statisticApp.setMerchantId(deviceBindEntity.getMerchantId() != null ? deviceBindEntity.getMerchantId() : -1L);
        //若代理商为空，则填值为-1
        statisticApp.setResellerId(-1L);
        statisticApp.setOs(deviceBindEntity.getOs());
        statisticApp.setModelCode(deviceBindEntity.getModelCode());
        statisticApp.setDevSn(sn);
        //statisticApp.setAppName("");
        statisticApp.setAppPackageName(appItem.getPckgName());
        statisticApp.setCollectionDate(collectDate);
        statisticApp.setCellularType(cellularType);
        if (statApp != null) {
            Long todayLast = Long.valueOf(appItem.getStatItems().stream()
                .filter(item -> item.getItemkey().equalsIgnoreCase("APP_USAGE_COUNTS"))
                .findFirst()
                .map(Item::getValue).orElse("0"));
            Long todayFirst = statApp.getAppUsageFirst();
            Long todayEnd = Instant.now().getEpochSecond();
            Long todayBegin = DateUtils.getTodayStartTime();
            if (todayLast - todayFirst > todayEnd - todayBegin) {
                statApp = null;
            }

        }
        //初始化，以防止终端未上送字段
        if(statApp != null){
            statisticApp.setAppUsageFirst(statApp.getAppUsageLast());
            statisticApp.setAppUsageLast(statApp.getAppUsageLast());
            statisticApp.setTrafficCellularFirst(statApp.getTrafficCellularLast());
            statisticApp.setTrafficCellularLast(statApp.getTrafficCellularLast());
            statisticApp.setTrafficWifiFirst(statApp.getTrafficWifiLast());
            statisticApp.setTrafficWifiLast(statApp.getTrafficWifiLast());
            statisticApp.setTrafficLanFirst(statApp.getTrafficLanLast());
            statisticApp.setTrafficLanLast(statApp.getTrafficLanLast());
        }else{
            statisticApp.setAppUsageFirst(Const.DEFAULT_NULL_NUMBER);
            statisticApp.setAppUsageLast(Const.DEFAULT_NULL_NUMBER);
            statisticApp.setTrafficCellularFirst(Const.DEFAULT_NULL_NUMBER);
            statisticApp.setTrafficCellularLast(Const.DEFAULT_NULL_NUMBER);
            statisticApp.setTrafficWifiFirst(Const.DEFAULT_NULL_NUMBER);
            statisticApp.setTrafficWifiLast(Const.DEFAULT_NULL_NUMBER);
            statisticApp.setTrafficLanFirst(Const.DEFAULT_NULL_NUMBER);
            statisticApp.setTrafficLanLast(Const.DEFAULT_NULL_NUMBER);
        }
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
                } else if (statItem.getItemkey().equalsIgnoreCase("APP_TRAFFIC")) {
                    Long lastValue = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    statisticApp.setTrafficCellularFirst(statApp == null ? lastValue : calNewFirstVal(statApp.getTrafficCellularLast(), lastValue));
                    statisticApp.setTrafficCellularLast(lastValue);
                } else if (statItem.getItemkey().equalsIgnoreCase("TRAFFIC_LAN")) {
                    Long lastValue = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    statisticApp.setTrafficLanFirst(statApp == null ? lastValue : calNewFirstVal(statApp.getTrafficLanLast(), lastValue));
                    statisticApp.setTrafficLanLast(lastValue);
                } else if (statItem.getItemkey().equalsIgnoreCase("APP_WIFI_TRAFFIC")) {
                    Long lastValue = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    statisticApp.setTrafficWifiFirst(statApp == null ? lastValue : calNewFirstVal(statApp.getTrafficWifiLast(), lastValue));
                    statisticApp.setTrafficWifiLast(lastValue);
                } else if (statItem.getItemkey().equalsIgnoreCase("APP_USAGE_COUNTS")) {
                    Long lastValue = Long.valueOf(StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0");
                    statisticApp.setAppUsageFirst(statApp == null ? lastValue : calNewFirstAppUsageTime(statApp.getAppUsageLast(), lastValue,lastUploadTime));
                    statisticApp.setAppUsageLast(lastValue);
                }
            }
        }

        return statisticApp;
    }

    /**
     * 更新 StatisticApp 对象
     */
    private void updateStatisticApp(StatisticApp statApp, AppItem appItem, Long lastUploadTime, String cellularType) {
        // 若流量类型不为wifi，则变更蜂窝流量类型
        if (!"1".equals(cellularType)) {
            statApp.setCellularType(cellularType);
        }

        if (!CollectionUtils.isEmpty(appItem.getStatItems())) {
            for (Item statItem : appItem.getStatItems()) {
                String key = statItem.getItemkey();
                String value = StringUtils.isNotBlank(statItem.getValue()) ? statItem.getValue() : "0";

                if (key.equalsIgnoreCase("APP_VERSION_NAME")) {
                    statApp.setAppVersion(value);
                } else if (key.equalsIgnoreCase("APP_EVENT_UPDATE")) {
                    statApp.setUpdateCount(Long.valueOf(value));
                } else if (key.equalsIgnoreCase("APP_EVENT_INSTALL")) {
                    statApp.setInstallCount(Long.valueOf(value));
                } else if (key.equalsIgnoreCase("APP_TRAFFIC")) {
                    Long newlast = Long.valueOf(value);
                    statApp.setTrafficCellularFirst(calFirstTraffic(statApp.getTrafficCellularFirst(),
                        statApp.getTrafficCellularLast(), newlast));
                    statApp.setTrafficCellularLast(calLastTraffic(statApp.getTrafficCellularLast(), newlast));
                } else if (key.equalsIgnoreCase("TRAFFIC_LAN")) {
                    Long newlast = Long.valueOf(value);
                    statApp.setTrafficLanFirst(calFirstTraffic(statApp.getTrafficLanFirst(),
                        statApp.getTrafficLanLast(), newlast));
                    statApp.setTrafficLanLast(calLastTraffic(statApp.getTrafficLanLast(), newlast));
                } else if (key.equalsIgnoreCase("APP_WIFI_TRAFFIC")) {
                    Long newlast = Long.valueOf(value);
                    statApp.setTrafficWifiFirst(calFirstTraffic(statApp.getTrafficWifiFirst(),
                        statApp.getTrafficWifiLast(), newlast));
                    statApp.setTrafficWifiLast(calLastTraffic(statApp.getTrafficWifiLast(), newlast));
                } else if (key.equalsIgnoreCase("APP_USAGE_COUNTS")) {
                    Long newlast = Long.valueOf(value);
                    statApp.setAppUsageFirst(calFirstVal(statApp.getAppUsageFirst(),
                        statApp.getAppUsageLast(), newlast));
                    statApp.setAppUsageLast(calLastDeviceUpTime(statApp.getAppUsageLast(), newlast, lastUploadTime));
                }
            }
        }
    }

    public StatisticApp findLatestDataByPackage(List<StatisticApp> dataList,String packageName) {
        if (dataList == null || packageName == null || dataList.isEmpty()) {
            return null;
        }

        // 过滤出指定包名的数据，然后按收集日期降序排序，取第一个
        return dataList.stream()
            .filter(data -> packageName.equals(data.getAppPackageName()) &&
                data.getCollectionDate() != null)
            .max(Comparator.comparing(StatisticApp::getCollectionDate))
            .orElse(null);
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
                "APP_WIFI_TRAFFIC", "APP_TRAFFIC", "TRAFFIC_LAN", "CELLULAR_TYPE",
                "APP_EVENT_INSTALL", "APP_EVENT_UPDATE", "APP_USAGE_COUNTS",
                "APP_VERSION_NAME", "APP_NAME", "APP_VERSION_CODE")));
        return localObj;
    }

    private void sendStatisticReport(DataObj dataObj, StatisticDev statisticDev, StatusDevice statusDevice, DeviceBindEntity deviceBindEntity, Long trafficCellular,BatteryInfoTerminalDto batteryInfo, DeviceOnlineCfgVo deviceOnlineCfgVo) {
        Map<String, Map<String, Object>> reportData = new HashMap<>();
        Map<String, Object> deviceData = new HashMap<>();
        if(statusDevice == null){
            return;
        }
        for (Item device : dataObj.getDevices()) {
            deviceData.put(device.getItemkey(), device.getValue());
        }
        if(StringUtils.isNotBlank(statusDevice.getOldDefaultApn()) ) {
            deviceData.put(Const.PreWarnAdditionalField.OLD_DEFAULT_APN, statusDevice.getOldDefaultApn());
        }
        deviceData.put(Const.PreWarnAdditionalField.DEFAULT_APN, statusDevice.getDefaultApn());

        boolean simCardEnabled = getEnabled(deviceOnlineCfgVo,CollectItemEnum.SIM_CARD.getDesc())&&getEnabled(deviceOnlineCfgVo,CollectItemEnum.SIM_CARD_SN.getDesc());
        if(simCardEnabled) {
            deviceData.put(Const.PreWarnAdditionalField.OLD_SIM_CARD_SN, statusDevice.getOldSimCardSn());
            deviceData.put(Const.PreWarnAdditionalField.NEW_SIM_CARD_SN, Const.concatSimInfo(statusDevice.getSimCardSn(), statusDevice.getSimCardSn2()));
        }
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
        //流量
        Map<String, Object> trafficData = new HashMap<>();
        ReportDataDto trafficReportDataDto = new ReportDataDto();
        trafficReportDataDto.setModuleName(AlarmModelEnum.TRAFFIC.toString());
        trafficReportDataDto.setKeyName(AlarmModelEnum.AlarmModelKey.TRAFFIC.DEFAULT.toString());
        trafficReportDataDto.setActualValue(new BigDecimal(trafficCellular).divide(new BigDecimal(Const.TRAFFIC_UNIT)));
        trafficReportDataDto.setMaxValue(null);
        trafficData.put(AlarmModelEnum.AlarmModelKey.TRAFFIC.DEFAULT.toString(), trafficReportDataDto);
        reportData.put(AlarmModelEnum.TRAFFIC.toString(), trafficData);

        //电池
        Map<String, Object> batteryData = new HashMap<>();
        if(batteryInfo != null) {
            batteryData.put(Const.PreWarnAdditionalField.BATTERY_HEALTH, batteryInfo.getBatteryHealth());
            batteryData.put(Const.PreWarnAdditionalField.BATTERY_QUALITY, batteryInfo.getBatteryQuality());
            batteryData.put(Const.PreWarnAdditionalField.BATTERY_HEALTH_STATUS_YELLOW, batteryInfo.getHealthStatus());
            batteryData.put(Const.PreWarnAdditionalField.BATTERY_HEALTH_STATUS_RED, batteryInfo.getHealthStatus());
            batteryData.put(Const.PreWarnAdditionalField.RED_WARNING_ON, batteryInfo.getRedWarningOn());
            batteryData.put(Const.PreWarnAdditionalField.YELLOW_WARNING_ON, batteryInfo.getYellowWarningOn());
            batteryData.put(Const.PreWarnAdditionalField.DEAD_REASON, batteryInfo.getRedYellowReason());
            batteryData.put(Const.PreWarnAdditionalField.IS_PROTECTION_ENABLED, batteryInfo.getIsProtectionEnabled());
            batteryData.put(Const.PreWarnAdditionalField.BATTERY_SN, batteryInfo.getBatterySn());
            batteryData.put(Const.PreWarnAdditionalField.CYCLE_COUNT, batteryInfo.getCycleCount());
            batteryData.put(Const.PreWarnAdditionalField.START_DATE, batteryInfo.getStartDate());
            batteryData.put(Const.PreWarnAdditionalField.SECURITY_LEVEL, batteryInfo.getSecurityLevel());
            batteryData.put(Const.PreWarnAdditionalField.IS_CONTINUE_ONLINE, batteryInfo.getIsContinueOnline());
            reportData.put(AlarmModelEnum.BATTERY.toString(), batteryData);
        }
        try {
            TargetTagsDto targetTagsDto = new TargetTagsDto();
            targetTagsDto.setTag1(statisticDev.getOid());
            targetTagsDto.setOperatorId(deviceBindEntity.getOperatorId());
            targetTagsDto.setTag2(String.valueOf(statisticDev.getOrgId()));
            targetTagsDto.setTag3(statisticDev.getOs());
            if (log.isDebugEnabled()) {
                log.debug("reportData:{}", JacksonUtil.obj2Str(reportData));
            }
            if(Objects.nonNull(rocketMQClientTemplate) && mqEnable){
                DataReportWrapper dataReportWrapper = new DataReportWrapper();
                dataReportWrapper.setPlatCode(Const.PLAT_CODE);
                dataReportWrapper.setTarget(statisticDev.getDevSn());
                dataReportWrapper.setTargetTagsDto(targetTagsDto);
                dataReportWrapper.setReportDataMap(reportData);

                rocketMQClientTemplate.asyncSendNormalMessage(
                        alarmConsumerProperties.alarmReportTarget(),
//                        alarmConsumerProperties.getTarget(alarmConsumerProperties.getTagAlarmReport()),
                        dataReportWrapper,
                        new CompletableFuture<SendReceipt>().whenCompleteAsync(
                                (sendReceipt, throwable) -> {
                                    if(Objects.nonNull(throwable)){
                                        log.error("MQ 发送失败", throwable);
                                    }
                                }
                        ));
            }else{

                remoteStatisticsReportApi.statisticsDataReport(Const.PLAT_CODE, statisticDev.getDevSn(), targetTagsDto, reportData);
            }
        } catch (Exception e) {
            log.error("Send device [{}] message to alamt error!", statisticDev.getDevSn());
        }
    }

    Long calFirstVal(Long first, Long last, Long newlast) {
        //值为空，则取当前值
        if(first.longValue() == Const.DEFAULT_NULL_NUMBER || last.longValue() == Const.DEFAULT_NULL_NUMBER){
            return newlast;
        }

        return first;
    }

    /**
     * 同一天的数据，如果出现小的值，直接舍弃
     * @param last
     * @param newlast
     * @return
     */
    Long calLastVal(Long last, Long newlast) {
        if(last.longValue() == Const.DEFAULT_NULL_NUMBER){
            return newlast;
        }
        //若本次没有上送这个字段，则直接返回上次的值
        if(newlast.longValue() == Const.DEFAULT_NULL_NUMBER){
            return last;
        }
        if (last > newlast) {
            return last;
        } else {
            return newlast;
        }

    }

    Long calFirstTraffic(Long first, Long last, Long newlast) {
        Long startOfMonth = DateUtils.getMonthStartTime();
        Long currentTime = Instant.now().getEpochSecond();
        //值为空，则取当前值
        if(first.longValue() == Const.DEFAULT_NULL_NUMBER || last.longValue() == Const.DEFAULT_NULL_NUMBER){
            return newlast;
        }
        //流量计算：每个月终端因为时区和服务端不同，会导致数据缺失，所以需要计算缺失的数据
        if(Math.abs(currentTime - startOfMonth) < DateUtils.DAY_SECONDS && newlast < last){
            return first - last;
        }
        return first;
    }

    /**
     * 同一天的数据，如果出现小的值，直接舍弃
     * @param last
     * @param newlast
     * @return
     */
    Long calLastTraffic(Long last, Long newlast) {
        if(last.longValue() == Const.DEFAULT_NULL_NUMBER){
            return newlast;
        }
        Long startOfMonth = DateUtils.getMonthStartTime();
        Long currentTime = Instant.now().getEpochSecond();
        //流量计算：每个月终端因为时区和服务端不同，会导致数据缺失，所以需要计算缺失的数据
        if(Math.abs(currentTime - startOfMonth) < DateUtils.DAY_SECONDS && newlast < last){
            return newlast;
        }
        if (last > newlast) {
            return last;
        } else {
            return newlast;
        }

    }



    /**
     * 同一天的数据，如果出现小的值，直接舍弃
     * @param last
     * @param newlast
     * @return
     */
    Long calLastDeviceUpTime(Long last, Long newlast,Long lastUploadTime){
        if(last.longValue() == Const.DEFAULT_NULL_NUMBER){
            return newlast;
        }
        //若这个数值没有上送，则不更新
        if(newlast.longValue() == Const.DEFAULT_NULL_NUMBER){
            return last;
        }
        //如果出现两次上送时间间隔 小于 终端使用时长，则代表终端上送数据有问题，舍弃掉这回上送的数据，这个问题通常有可能是终端修改了时间导致的
        if (last > newlast) {
            return last;
        } else {
            return newlast;
        }
    }

    Long calNewFirstVal(Long last, Long newlast) {
        //若本次未上送该字段，则直接填空值
        if(newlast.longValue() == Const.DEFAULT_NULL_NUMBER){
            return newlast;
        }
        if (last > newlast) {
            return newlast;
        } else {
            return last;
        }

    }

    // 优化：使用 lastUploadTime 进行异常检测
    Long calNewFirstAppUsageTime(Long last, Long newlast, Long lastUploadTime){
        // 1. 空值处理
        if (newlast == null || newlast.longValue() == Const.DEFAULT_NULL_NUMBER) {
            return Const.DEFAULT_NULL_NUMBER;
        }

        if (last == null || last.longValue() == Const.DEFAULT_NULL_NUMBER) {
            return newlast;
        }

        // 2. 设备重启或累计值变小：使用新值
        if (last > newlast) {
            return newlast;
        }

        // 3. 长时间未上报（超过48小时），重新校准
        if (lastUploadTime != null) {
            Long currentTime = Instant.now().getEpochSecond();
            long idleSeconds = currentTime - lastUploadTime;
            if (idleSeconds > 48 * 3600) {
                log.debug("App usage long time no report: {} hours, reset start value",
                    idleSeconds / 3600);
                return newlast;
            }
        }

        // 4. 正常情况：保持起始值不变
        return last;
    }

//    Long calNewFirstAppUsageTime(Long last, Long newlast,Long lastUploadTime){
//        if(newlast.longValue() == Const.DEFAULT_NULL_NUMBER){
//            return newlast;
//        }
//        if(last > newlast){
//            return newlast;
//        }
//        return last;
//    }

    /**
     * 计算设备运行时长今日起始值
     *
     * 设计思路：使用前一天的起始值作为今天的起始值（跨天复用）
     *
     * @param lastCumulative 上次累计运行时长
     * @param newCumulative  本次累计运行时长
     * @param lastUploadTime 上次上报时间戳
     * @return 今日起始累计值
     */
    Long calNewFirstDeviceUpTime(Long lastCumulative, Long newCumulative, Long lastUploadTime) {
        // 1. 空值处理
        if (newCumulative == null || newCumulative.longValue() == Const.DEFAULT_NULL_NUMBER) {
            return Const.DEFAULT_NULL_NUMBER;
        }

        if (lastCumulative == null || lastCumulative.longValue() == Const.DEFAULT_NULL_NUMBER) {
            // 首次上报：起始值 = 当前累计值
            return newCumulative;
        }

        // 2. 设备重启：累计值变小，起始值更新为新值
        if (lastCumulative > newCumulative) {
            log.info("Device reboot detected: last={}, new={}, reset start value",
                lastCumulative, newCumulative);
            return newCumulative;
        }

        // 3. 长时间未上报（超过48小时），重新校准
        if (lastUploadTime != null) {
            Long currentTime = Instant.now().getEpochSecond();
            long idleSeconds = currentTime - lastUploadTime;
            if (idleSeconds > 48 * 3600) {
                log.info("Device long time no report: {} hours, reset start value",
                    idleSeconds / 3600);
                return newCumulative;
            }
        }


        // 4. 正常情况：保持起始值不变（跨天时自然延续）
        return lastCumulative;
    }

//    Long calNewFirstDeviceUpTime(Long last, Long newlast,Long lastUploadTime) {
//        //若本次未上送该字段，则填空值
//        if(newlast.longValue() == Const.DEFAULT_NULL_NUMBER){
//            return newlast;
//        }
//
//        if(last > newlast){
//            return newlast;
//        }
//        return last;
//
//    }


    private void sendManagement(StatusDevice oldObj, StatusDevice newObj) throws AppBizException {
        if (log.isDebugEnabled()) {
            log.debug("sendManagement,{},{}", new Gson().toJson(oldObj), new Gson().toJson(newObj));
        }
        if (oldObj == null || (StringUtils.isNotBlank(oldObj.getHardwareConfig()) && !oldObj.getHardwareConfig().equals(newObj.getHardwareConfig()))) {
            DeviceUpdateEntity deviceUpdateEntity = new DeviceUpdateEntity();
            deviceUpdateEntity.setHardwareConfig(newObj.getHardwareConfig());
            remoteDeviceApi.updateDeviceBySn(newObj.getDevSn(), newObj.getOid(), deviceUpdateEntity);
        }
    }

    /**
     * 保存终端状态数据
     *
     * @param dataObj
     */
    public BatteryInfoTerminalDto  saveBatteryInfo(DataObj dataObj,DeviceBindEntity deviceBindInfo) {

        if (CollectionUtils.isEmpty(dataObj.getDevices())) {
            return null;
        }
        // 电池更换时间处理，如果当前上送的电池SN与数据库中存的不一致，则更新电池的更换时间
        Item batteryInfoItem = DataObjUtil.fetchDeviceItem(dataObj, "BATTERY_INFO");
        BatteryInfoTerminalDto batteryInfo1 = null;
        BatteryInfo target = new BatteryInfo();
        //优先判断电池总开关是否关闭（0）
        Optional<String> healthEnable = BatterySetUtils.getStringValueFromDeviceItem(dataObj, "battery_api_health_enable");
        if(healthEnable.isPresent() && Const.INVLDSTATE_VALID_STR.equals(healthEnable.get())){
            //先从库中取出数据，如果有
            BatteryInfo oldData = batteryInfoDao.findBatteryInfo(dataObj.getSn(), dataObj.getOid());
            if(oldData != null){
                oldData.setHealthEnable(healthEnable.get());
                batteryInfoDao.updateByPrimaryKey(oldData);
            }
        }else {
            if (batteryInfoItem != null) {
                //先从库中取出数据，如果有
                BatteryInfo oldData = batteryInfoDao.findBatteryInfo(dataObj.getSn(), dataObj.getOid());
                Long now = Instant.now().getEpochSecond();
                String batteryInfo = batteryInfoItem.getValue();
                batteryInfo1 = new Gson().fromJson(batteryInfo, BatteryInfoTerminalDto.class);
                if (batteryInfo1.getRedYellowReason() != null && Const.RED_YELLOW_REASON_RANGE.RED_YELLOW_REASON_RANGE_BEGIN.compareTo(batteryInfo1.getRedYellowReason()) <= 0 && Const.RED_YELLOW_REASON_RANGE.RED_YELLOW_REASON_RANGE_END.compareTo(batteryInfo1.getRedYellowReason()) >= 0) {
                    //若值为固件默认的空值，这设为null
                    if (batteryInfo1.getInternalResistance() != null && batteryInfo1.getInternalResistance() == Const.NULL_VALUE) {
                        batteryInfo1.setInternalResistance(null);
                    }
                    BeanUtils.copyProperties(batteryInfo1, target);
                    target.setAdapterDetectState(AdapterDetectState.codeFromTerminalString(batteryInfo1.getAdapterDetectState()));

                    //根据电池健康度判断是否黄色或者红色预警
                    if (Const.BatteryHealth.BATTERY_HEALTH_DEAD.equals(batteryInfo1.getHealthStatus()) || Const.BatteryHealth.BATTERY_HEALTH_OVER_VOLTAGE.equals(batteryInfo1.getHealthStatus())) {
                        target.setRedWarned(Const.VLDSTATE_VALID);
                        target.setRedWarnedTime(now);
                    }
                    if (Const.BatteryHealth.BATTERY_HEALTH_UNSPECIFIEDFAILURE.equals(batteryInfo1.getHealthStatus()) || Const.BatteryHealth.POWER_SUPPLY_HEALTH_SAFETY_TIMER_EXPIRE.equals(batteryInfo1.getHealthStatus())) {
                        target.setYellowWarned(Const.VLDSTATE_VALID);
                        target.setYellowWarnedTime(now);
                    }

                    if (Const.RED_YELLOW_REASON_RANGE.RED_YELLOW_REASON_RANGE_BEGIN.compareTo(batteryInfo1.getRedYellowReason()) < 0) {
                        target.setLastExceptionValue(batteryInfo1.getRedYellowReason());
                    }
                    target.setOid(dataObj.getOid());
                    target.setDevSn(dataObj.getSn());
                    target.setDeviceModel(deviceBindInfo.getModelCode());
                    target.setOrgId(deviceBindInfo.getOrgId());
                    //target.setDevTid(deviceBindInfo.getDevTid());
                    if (oldData == null) {
                        target.setCreTime(Instant.now().getEpochSecond());
                        if (batteryInfo1.getInternalResistance() != null) {
                            target.setMaxResistance(batteryInfo1.getInternalResistance());
                            target.setMaxResistanceTime(now);
                        }
                    } else {
                        if (batteryInfo1.getInternalResistance() != null && (oldData.getMaxResistance() == null || oldData.getMaxResistance().compareTo(batteryInfo1.getInternalResistance()) < 0)) {
                            target.setMaxResistance(batteryInfo1.getInternalResistance());
                            target.setMaxResistanceTime(now);
                        }
                        if (oldData.getMaxResistance() != null && target.getMaxResistance() == null) {
                            target.setMaxResistance(oldData.getMaxResistance());
                            target.setMaxResistanceTime(oldData.getMaxResistanceTime());
                        }

                        if (oldData.getRedWarned() != null && target.getRedWarned() == null) {
                            target.setRedWarned(oldData.getRedWarned());
                            target.setRedWarnedTime(oldData.getRedWarnedTime());
                        }
                        if (oldData.getYellowWarned() != null && target.getYellowWarned() == null) {
                            target.setYellowWarned(oldData.getYellowWarned());
                            target.setYellowWarnedTime(oldData.getYellowWarnedTime());
                        }
                        if (oldData.getLastExceptionValue() != null && target.getLastExceptionValue() == null) {
                            target.setLastExceptionValue(oldData.getLastExceptionValue());
                        }
                        Item otaItem = DataObjUtil.fetchDeviceItem(dataObj, "OTA_VERSION_V1");
                        if (otaItem != null) {
                            String otaString = otaItem.getValue();
                            OtaDto otaDto = new Gson().fromJson(otaString, OtaDto.class);
                            target.setOtaVersion(otaDto.getV());
                        }
                        target.setBatteryInfoId(oldData.getBatteryInfoId());
                        target.setCreTime(oldData.getCreTime());

                        //如果设备不是加密电池，则不更新电池sn
                        if (oldData.getBatteryVerifiedState() == null || Const.VLDSTATE_VALID != oldData.getBatteryVerifiedState()) {
                            target.setBatterySn(oldData.getBatterySn());
                        } else {
                            //电池sn不匹配时同步数据
                            syncDataOnSnMismatch(dataObj, oldData, target);
                        }
                    }
                    log.info("Sync battery info to management server success");
                    BatterySetUtils.setValuesIfPresent(dataObj, target, oldData);
                    if (batteryInfoItem != null && (tdasProperties.getBatterySyncSwitch() != null && Const.VLDSTATE_VALID == tdasProperties.getBatterySyncSwitch().intValue())) {
                        BatteryInfoDto batteryInfoDto = copyBattery(target);
                        try {
                            remoteBatteryInfoApi.recordBatteryInfo(deviceBindInfo.getDevSn(), batteryInfoDto);
                        } catch (Exception e) {
                            log.error(NestedExceptionUtils.buildMessage("Sync data to ch-statistic server fail", e));
                        }
                    }
                    target.setUpdTime(now);
                    target = FieldTrimmer.trimFields(target);
                    if (target.getBatteryInfoId() != null) {
                        batteryInfoDao.updateByPrimaryKey(target);
                    } else {
                        batteryInfoDao.insertSelective(target);
                    }
                }
            }
        }

        return batteryInfo1;
    }

    /**
     *  电池sn不匹配时同步数据
     * @param dataObj
     * @param oldData
     * @param target
     */
    private void syncDataOnSnMismatch(DataObj dataObj, BatteryInfo oldData,BatteryInfo target){
        if ((StringUtils.isNotBlank(oldData.getBatterySn()) && !oldData.getBatterySn().equalsIgnoreCase(target.getBatterySn())) || (StringUtils.isBlank(oldData.getBatterySn()) && StringUtils.isNotBlank(target.getBatterySn()))) {
            DeviceBatteryDto deviceBatteryDto = new DeviceBatteryDto();
            deviceBatteryDto.setBatterySnNew(target.getBatterySn());
            deviceBatteryDto.setBatterySnOld(oldData.getBatterySn());
            deviceBatteryDto.setDevTid(target.getDevTid());
            try {
                deviceBatteryApiService.saveBatteryHistory(dataObj.getOid(), dataObj.getSn(), deviceBatteryDto);
            } catch (Exception e) {
                log.error(NestedExceptionUtils.buildMessage("Sync battery sn to management server fail", e));
            }
            BatteryChangeDto batteryChangeDto = new BatteryChangeDto();
            try {
                batteryChangeDto.setOid(dataObj.getOid());
                batteryChangeDto.setDevSn(dataObj.getSn());
                batteryChangeDto.setNewBatterySn(target.getBatterySn());
                batteryChangeDto.setOldBatterySn(oldData.getBatterySn());
                batteryChangeDto.setChangeFlag(1);
                batteryChangeDto.setChangeType(3);
                batteryChangeDto.setUserName("Default");
                batteryAdminApi.changeBattery(dataObj.getSn(),batteryChangeDto);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            //初始化电池状态
            initBatteryStatus(target);
        }
    }

    /**
     * 初始化电池状态
     * @param batteryInfo
     */
    private void initBatteryStatus(BatteryInfo batteryInfo){

        batteryInfo.setRedWarnedTime(null);
        batteryInfo.setRedWarned(null);
        batteryInfo.setYellowWarned(null);
        batteryInfo.setYellowWarnedTime(null);
        batteryInfo.setMaxResistance(null);
        batteryInfo.setMaxResistanceTime(null);
        batteryInfo.setLastExceptionValue(null);
    }

    private BatteryInfoDto copyBattery(BatteryInfo batteryInfo){
        BatteryInfoDto batteryInfoDto = new BatteryInfoDto();
        BeanUtils.copyProperties(batteryInfo,batteryInfoDto);
        batteryInfoDto.setUploadTime(Instant.now().getEpochSecond());
        return batteryInfoDto;
    }

    //插入异常数据
    private void insertException(Item item,String oid,String deviceModel,String devSn){
        Long collectMonth = DateUtils.getMonth();
        List<ExceptionWarn> exceptionWarnList = tdasProperties.getExceptionWarnList();
        if(exceptionWarnList != null && exceptionWarnList.size() > 0){
            for(ExceptionWarn exceptionWarn:exceptionWarnList){
                if(exceptionWarn.getModuleCode().equalsIgnoreCase(item.getItemkey())){
                    String val = item.getValue();
                    List<String> exceptionCode = exceptionWarn.getExceptionCode();
                    for(String code:exceptionCode) {
                        if(code.equals(val)) {
                            ExceptionInfo exception = exceptionInfoDao.selectByDevSn(oid, devSn, exceptionWarn.getModuleCode(), collectMonth);
                            if (exception == null) {
                                exception = new ExceptionInfo();
                                exception.setOid(oid);
                                exception.setDeviceModel(deviceModel);
                                exception.setDevSn(devSn);
                                exception.setModuleCode(exceptionWarn.getModuleCode());
                                exception.setCollectMonth(collectMonth);
                                exception.setExceptionCode(Integer.valueOf(val));
                                exception.setCreTime(Instant.now().getEpochSecond());
                                exceptionInfoDao.insert(exception);
                            }else{
                                exception.setExceptionCode(Integer.valueOf(val));
                                exception.setUpdTime(Instant.now().getEpochSecond());
                                exceptionInfoDao.updateByPrimaryKey(exception);
                            }
                            break;
                        }
                    }
                    break;
                }
            }
        }
    }
    /**
     * 设置SIM卡信息到目标设备状态对象中。
     * <p>
     * 该方法解析传入的simCard参数中的值，将其转换为SimCardEntity列表，
     * 并从中提取第一个和第二个SIM卡的信息（如果存在），设置到target对象中。
     * 如果simCard为空或其值为空，则将target中所有相关的SIM卡字段设置为null。
     *
     * @param target  目标设备状态对象，用于存储解析后的SIM卡信息
     */
    private void setSimInfomation(DataObj dataObj,StatusDevice target,DeviceOnlineCfgVo deviceOnlineCfgVo){
        Item simCard = DataObjUtil.fetchDeviceItem(dataObj, "SIM_CARD",deviceOnlineCfgVo);
        if (simCard == null || StringUtils.isBlank(simCard.getValue())) {
            clearSimInfo(target);
            return;
        }

        List<SimCardEntity> simCardList;
        try {
            simCardList = JacksonUtil.str2Obj(simCard.getValue(), new TypeReference<List<SimCardEntity>>() {});
        } catch (Exception e) {
            // 可根据实际需求替换为日志记录
            e.printStackTrace();
            clearSimInfo(target);
            return;
        }

        if (simCardList == null) {
            clearSimInfo(target);
            return;
        }

        SimCardEntity simCardEntity1 = simCardList.size() > 0 ? simCardList.get(0) : null;
        SimCardEntity simCardEntity2 = simCardList.size() > 1 ? simCardList.get(1) : null;

        setSingleSimInfo(simCardEntity1, target, false,deviceOnlineCfgVo);
        setSingleSimInfo(simCardEntity2, target,true,deviceOnlineCfgVo);
    }

    /**
     * 清除目标对象中所有SIM相关信息
     */
    private void clearSimInfo(StatusDevice target) {
        target.setSimCardSn(null);
        target.setImei(null);
        target.setSimSlotStatus(null);
        target.setSimOperatorId(null);
        target.setSimSignalStrength(null);
        target.setSimNum(null);

        target.setSimCardSn2(null);
        target.setImei2(null);
        target.setSimSlotStatus2(null);
        target.setSimOperatorId2(null);
        target.setSimSignalStrength2(null);
        target.setSimNum2(null);
    }

    /**
     * 设置单个SIM卡信息至目标对象
     *
     * @param entity SIM卡实体
     * @param target 目标设备状态对象
     * @param isSecond 是否是第二个SIM卡
     */
    private void setSingleSimInfo(SimCardEntity entity, StatusDevice target, boolean isSecond,DeviceOnlineCfgVo deviceOnlineCfgVo) {
        if (entity == null) {
            if (!isSecond) {
                target.setSimCardSn(null);
                target.setImei(null);
                target.setSimSlotStatus(null);
                target.setSimOperatorId(null);
                target.setSimSignalStrength(null);
                target.setSimNum(null);
            } else {
                target.setSimCardSn2(null);
                target.setImei2(null);
                target.setSimSlotStatus2(null);
                target.setSimOperatorId2(null);
                target.setSimSignalStrength2(null);
                target.setSimNum2(null);
            }
            return;
        }

        if (!isSecond) {
            if(getEnabled(deviceOnlineCfgVo,CollectItemEnum.SIM_CARD_SN.getDesc())) {
                target.setSimCardSn(entity.getSn());
            }
            target.setImei(entity.getImei());
            target.setSimSlotStatus(entity.getSlotStatus());
            target.setSimOperatorId(entity.getOperatorId());
            target.setSimSignalStrength(entity.getSignalStrength() != null ? String.valueOf(entity.getSignalStrength()) : null);
            target.setSimNum(entity.getNum());
        } else {
            if(getEnabled(deviceOnlineCfgVo,CollectItemEnum.SIM_CARD_SN.getDesc())) {
                target.setSimCardSn2(entity.getSn());
            }
            target.setImei2(entity.getImei());
            target.setSimSlotStatus2(entity.getSlotStatus());
            target.setSimOperatorId2(entity.getOperatorId());
            target.setSimSignalStrength2(entity.getSignalStrength() != null ? String.valueOf(entity.getSignalStrength()) : null);
            target.setSimNum2(entity.getNum());
        }
    }
    private void setLatLngInfo(DataObj dataObj,StatusDevice statusDevice,DeviceOnlineCfgVo deviceOnlineCfgVo){
        if(getEnabled(deviceOnlineCfgVo,CollectItemEnum.LOCATION_MODE.getDesc())||getEnabled(deviceOnlineCfgVo,CollectItemEnum.AIDED_POSITIONING.getDesc())){
            Item latLng = DataObjUtil.fetchDeviceItem(dataObj, "LAT_LNG");
            if(latLng != null){
                if(StringUtils.isBlank(latLng.getValue())){
                    statusDevice.setLatLng(latLngFmt.format("-1","-1"));
                }else{
                    String latLngValue = latLngFmt.format(latLng.getValue(),16);
                    statusDevice.setLatLng(latLngValue);
                }

            }
        }
    }


    private void setWifiInfo(DataObj dataObj,StatusDevice statusDevice,DeviceOnlineCfgVo deviceOnlineCfgVo){
        Item wifiConnected = DataObjUtil.fetchDeviceItem(dataObj, "WIFI_CONNECTED",deviceOnlineCfgVo);
        if(wifiConnected != null && StringUtils.isNotBlank(wifiConnected.getValue())){
            WifiConnectedDto wifiConnectedDto =  new Gson().fromJson(wifiConnected.getValue(),WifiConnectedDto.class);
            statusDevice.setWifiConnectedIp(wifiConnectedDto.getIp());
            statusDevice.setWifiConnectedMac(wifiConnectedDto.getMac());
            //wifi名称有可能出现特殊字符，需要转换成16进制
            String ssid = wifiConnectedDto.getSsid();
            int length = ssid.getBytes().length;
            if(length > 16) {
                ssid = ssid.substring(0, 14) + "..";
            }
            statusDevice.setSsid(HexUtils.toHexString(ssid.getBytes()));
        }
    }

    /**
     * 设置存储模块信息
     * <p>
     * 该方法用于解析存储模块信息项中的JSON数据，并将解析结果设置到设备状态对象中。
     * 如果存储模块信息发生变更，还会将变更记录保存到历史数据中。
     *
     * @param storageModuleInfoItem 存储模块信息项，包含JSON格式的存储模块信息
     * @param statusDevice 设备状态对象，用于存储解析后的存储模块信息
     */
    private void setStorageModuleInfo(Item storageModuleInfoItem,StatusDevice statusDevice){
        if(storageModuleInfoItem != null && StringUtils.isNotBlank(storageModuleInfoItem.getValue())){
            StorageModuleInfo storageModuleInfo =  new Gson().fromJson(storageModuleInfoItem.getValue(),StorageModuleInfo.class);
            StorageInfoHistory storageInfoHistoryOld = storageInfoHistoryDao.selectByDevSn(statusDevice.getOid(),statusDevice.getDevSn());
            //存储模块信息 若有有数据变更，就记录到历史数据中
            if(storageInfoHistoryOld == null ||!StringUtils.equals(storageInfoHistoryOld.getManuName(),storageModuleInfo.getManuName())||
                !StringUtils.equals(storageInfoHistoryOld.getManuId(),storageModuleInfo.getManuId())||
                !StringUtils.equals(storageInfoHistoryOld.getFwVersion(),storageModuleInfo.getFwVersion())||
                !StringUtils.equals(storageInfoHistoryOld.getLifeTime(),storageModuleInfo.getLifeTime())){
                StorageInfoHistory storageInfoHistory = new StorageInfoHistory();
                storageInfoHistory.setDevSn(statusDevice.getDevSn());
                storageInfoHistory.setOid(statusDevice.getOid());
                storageInfoHistory.setDeviceModel(statusDevice.getDeviceModel());
                storageInfoHistory.setManuName(storageModuleInfo.getManuName());
                storageInfoHistory.setManuId(storageModuleInfo.getManuId());
                storageInfoHistory.setFwVersion(storageModuleInfo.getFwVersion());
                storageInfoHistory.setLifeTime(storageModuleInfo.getLifeTime());
                storageInfoHistory.setCreYear(DateUtils.getYear());
                storageInfoHistory.setCreTime(Instant.now().getEpochSecond());
                storageInfoHistoryDao.insert(storageInfoHistory);
            }
        }
    }
}
