package com.newland.modules.tdas.domain.datacollection.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.newland.modules.alarmapi.dto.alarm.strategy.TargetTagsDto;
import com.newland.modules.alarmapi.enums.AlarmModelEnum;
import com.newland.modules.alarmapi.vo.StrategyThresholdVo;
import com.newland.modules.authorizationapi.api.OrganizationApiService;
import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.estatequeryapi.domain.operator.vo.DeviceOnlineCfgVo;
import com.newland.modules.managementapi.domain.device.model.ModuleVo;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevMonthDao;
import com.newland.modules.tdas.domain.datacenter.service.StatisticDevService;
import com.newland.modules.tdas.domain.datacollection.dao.StatusDeviceDao;
import com.newland.modules.tdas.domain.datacollection.entity.LatLngEntity;
import com.newland.modules.tdas.domain.datacollection.entity.StatusDeviceVo;
import com.newland.modules.tdas.domain.datacollection.entity.annotation.DevStatusAnnotation;
import com.newland.modules.tdas.domain.datacollection.entity.format.LatLngFmt;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBV3Service;
import com.newland.modules.tdas.domain.datacollection.service.StatusDeviceService;
import com.newland.modules.tdas.domain.datacollection.vo.DeviceSummaryResult;
import com.newland.modules.tdas.feign.alarm.RemoteAlarmInfoQueryApi;
import com.newland.modules.tdas.feign.terminal.RemoteDeviceApi;
import com.newland.modules.tdas.feign.terminal.RemoteEstateDeviceApi;
import com.newland.modules.tdas.properties.TdasProperties;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.common.LocationSourceEnum;
import com.newland.modules.tdasapi.dto.*;
import com.newland.modules.tdasapi.entity.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.common.AppExCode;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.dao.Pageable;
import org.fty.web.base.exception.AppBizException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.configurationprocessor.json.JSONException;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/30 19:10
 * @description：device status service
 * @modified By：
 * @version: $
 */
@Service
@Slf4j
public class StatusDeviceServiceImpl implements StatusDeviceService {

    public static final DateTimeFormatter FMT_DAY_SHORT = DateTimeFormatter.ofPattern("yyyyMMdd");

    @Autowired
    StatusDeviceDao statusDeviceDao;

    @Autowired
    RemoteDeviceApi remoteDeviceApi;

    @Autowired
    RemoteAlarmInfoQueryApi remoteAlarmInfoQueryApi;

    @Autowired
    private StatisticAppDao statisticAppDao;

    @Autowired
    private StatisticDevMonthDao statisticDevMonthDao;

    @Autowired
    private RemoteEstateDeviceApi remoteEstateDeviceApi;
    @Autowired
    private TdasProperties tdasProperties;
    @Autowired
    private LocalDBV3Service localDBV3Service;
    @Autowired
    private StatisticDevService statisticDevService;

    @Autowired
    private OrganizationApiService organizationApiService;


    @Autowired
    private LatLngFmt latLngFmt;

    @Override
    public StatusDeviceVo findStatusDevice(String oid, String devSn) {
        StatusDevice statusDevice = statusDeviceDao.findDeviceStatus(devSn, oid);
        StatusDeviceVo statusDeviceVo = new StatusDeviceVo();
        if (statusDevice != null) {
            BeanUtils.copyProperties(statusDevice, statusDeviceVo);
            // 格式化电池生产日期
            if(StringUtils.isNotBlank(statusDevice.getBatteryProductionDate())) {
                statusDeviceVo.setBatteryProductionDate(
                        formatBatteryProdDate(statusDevice.getBatteryProductionDate()));
            }
        }
        return statusDeviceVo;
    }

    @Override
    public List<ModuleDataVo> findModuleByDevice(Long operatorId, String oid, Long orgId, String devSn) {
        DeviceBindEntity deviceBindEntity = remoteEstateDeviceApi.getDeviceBindInfo(devSn, oid);
        List<ModuleDataVo> moduleDataVoList = new ArrayList<>();
        if (deviceBindEntity != null) {
            StatusDevice statusDevice = statusDeviceDao.findDeviceStatus(devSn, oid);
            if (statusDevice == null) {
                return moduleDataVoList;
            }
            List<HardwareModuleDataVo> hardwareModuleDataVoList = new ArrayList<>();
            List<ModuleVo> moduleVoList = new ArrayList<>();
            if (StringUtils.isNotBlank(deviceBindEntity.getModelCode())) {
                moduleVoList = remoteDeviceApi.findModuleByModel(deviceBindEntity.getModelCode());
            }
            TargetTagsDto targetTagsDto = new TargetTagsDto();
            targetTagsDto.setOperatorId(operatorId);
            targetTagsDto.setTag1(oid);
            targetTagsDto.setTag2(String.valueOf(orgId));
            List<StrategyThresholdVo> strategyThresholdVoList = remoteAlarmInfoQueryApi.queryStrategyThresholdList(Const.PLAT_CODE, devSn, targetTagsDto);
            int storageWarmingCount = -1;
            int trafficWarmingCount = -1;
            int hardwareWarmingCount = -1;
            int batteryWarmingCount = -1;
            for (StrategyThresholdVo strategyThresholdVo : strategyThresholdVoList) {
                if (AlarmModelEnum.TRAFFIC.toString().equalsIgnoreCase(strategyThresholdVo.getModuleName())) {
                    trafficWarmingCount = strategyThresholdVo.getThreshold();
                } else if (AlarmModelEnum.STORAGE.toString().equalsIgnoreCase(strategyThresholdVo.getModuleName())) {
                    storageWarmingCount = strategyThresholdVo.getThreshold();
                } else if (AlarmModelEnum.HARDWARE.toString().equalsIgnoreCase(strategyThresholdVo.getModuleName())) {
                    hardwareWarmingCount = strategyThresholdVo.getThreshold();
                } else if(AlarmModelEnum.BATTERY.toString().equalsIgnoreCase(strategyThresholdVo.getModuleName())) {
                    batteryWarmingCount = strategyThresholdVo.getThreshold();
                }
            }
            moduleVoList.forEach(moduleVo -> {
                HardwareModuleDataVo moduleDataVo = new HardwareModuleDataVo();
                BeanUtils.copyProperties(moduleVo, moduleDataVo);
                hardwareModuleDataVoList.add(moduleDataVo);
            });
            String collectDate = zeroZoneDate();
            //流量数据
            //汇总当月蜂窝流量
            String summaryMonth = collectDate.substring(0, 6);
            Long trafficMonth = statisticDevMonthDao.summaryStatisticDev(oid, orgId, devSn, summaryMonth);
            trafficMonth = trafficMonth != null ? trafficMonth : 0L;
            int tableHash = DatabaseTableSplit.getTableIndex(oid);
            Long trafficDay = statisticAppDao.summaryStatisticApp(tableHash, oid, devSn, collectDate);
            trafficDay = trafficDay != null ? trafficDay : 0L;

            ModuleDataVo trafficModuleData = new ModuleDataVo();
            trafficModuleData.setModuleCode(AlarmModelEnum.TRAFFIC.toString());
            trafficModuleData.setModuleName(AlarmModelEnum.TRAFFIC.toString());
            trafficModuleData.setWarmingCount(trafficWarmingCount);
            int storageUnit = Const.STORAGE_UNIT;
            if(StringUtils.isNotBlank(deviceBindEntity.getDeviceFlag()) && tdasProperties.getSpecTreatUnitDevFlg().contains(deviceBindEntity.getDeviceFlag())) {
                storageUnit = 1000 * 1000;
            }
            trafficModuleData.setUsageCount((int) ((trafficMonth + trafficDay) / Const.TRAFFIC_UNIT));
            // 电池相关信息
            ModuleDataVo batteryInfo = new ModuleDataVo();
            batteryInfo.setModuleCode(AlarmModelEnum.BATTERY.toString());
            batteryInfo.setModuleName(AlarmModelEnum.BATTERY.toString());
            batteryInfo.setWarmingCount(batteryWarmingCount);
            //存储空间
            ModuleDataVo storageModuleData = new ModuleDataVo();
            storageModuleData.setModuleCode(AlarmModelEnum.STORAGE.toString());
            storageModuleData.setModuleName(AlarmModelEnum.STORAGE.toString());
            storageModuleData.setWarmingCount(storageWarmingCount);

            if (statusDevice != null) {
                batteryInfo.setBatteryDataList(getBatteryData(statusDevice));
                storageModuleData.setUsageCount((int) ((statusDevice.getStorageTotal() - statusDevice.getStorageAvailable()) / storageUnit));
                storageModuleData.setModuleDurability((int) (statusDevice.getStorageTotal() / storageUnit));
                hardwareModuleDataVoList.forEach(moduleDataVo -> {
                    for (Field field : StatusDevice.class.getDeclaredFields()) {
                        DevStatusAnnotation annotation = field.getAnnotation(DevStatusAnnotation.class);
                        if (annotation != null) {
                            try {
//																log.info(annotation.uploadItem());
                                if (annotation.uploadItem().equalsIgnoreCase(moduleDataVo.getModuleCode())) {
                                    field.setAccessible(true);
                                    Integer value = (Integer) field.get(statusDevice);
                                    moduleDataVo.setUsageCount(value);
                                }
                            } catch (IllegalAccessException e) {
                                log.error(NestedExceptionUtils.buildMessage("Error when reflect setting", e));
                            }

                        }
                    }

                });
            }
            moduleDataVoList.add(storageModuleData);
            moduleDataVoList.add(trafficModuleData);
            moduleDataVoList.add(batteryInfo);
            //硬件数据
            ModuleDataVo hardwareModuleData = new ModuleDataVo();
            hardwareModuleData.setModuleName(AlarmModelEnum.HARDWARE.toString());
            hardwareModuleData.setModuleCode(AlarmModelEnum.HARDWARE.toString());
            hardwareModuleData.setWarmingCount(hardwareWarmingCount);
            hardwareModuleData.setModuleList(hardwareModuleDataVoList);
            moduleDataVoList.add(hardwareModuleData);
        }
        return moduleDataVoList;
    }

    @Override
    public List<StatusDeviceVo> findStatusDeviceList(String oid, StatusDeviceQuery statusDeviceQuery) {
        if (statusDeviceQuery.getDevSnList() == null || statusDeviceQuery.getDevSnList().size() == 0) {
            return new ArrayList<>();
        }
        LocalDate localDate = LocalDate.now();
        localDate = localDate.minusDays(1);
        String summaryMonth = DateUtils.format(localDate).substring(0,6);
        StatusDeviceDto statusDeviceDto = new StatusDeviceDto();
        statusDeviceDto.setDevSnList(statusDeviceQuery.getDevSnList());
        List<StatusDeviceVo> statusDeviceList = statusDeviceDao.findDeviceStatusList(oid,summaryMonth,new StatusDeviceDto());
        Map<String,Double> simSignalStrengthMap = new HashMap<>();
        if(statusDeviceQuery.getAvgSimSignal() == 1) {
            List<DeviceSummaryResult> results = statisticDevService.summaryDeviceAvgSimSignalBySn(oid, statusDeviceQuery);
            simSignalStrengthMap = results.stream().collect(
                    Collectors.toMap(DeviceSummaryResult::getDevSn,
                            DeviceSummaryResult::getSimSignal,
                            (oldVal, newVal) -> newVal
                    ));
        }
        for(StatusDeviceVo statusDeviceVo:statusDeviceList){
            if(StringUtils.isNotBlank(statusDeviceVo.getBatteryProductionDate())) {
                statusDeviceVo.setBatteryProductionDate(
                        formatBatteryProdDate(statusDeviceVo.getBatteryProductionDate())
                );
            }
            if(statusDeviceQuery.getAvgSimSignal() == 1) {
                statusDeviceVo.setAvgSimSignal(simSignalStrengthMap.get(statusDeviceVo.getDevSn()));
            }
        }
        return statusDeviceList;
    }

    @Override
    public Long summaryDeviceOnlineCount(String oid,Long beginTime, Long endTime) {

        return statusDeviceDao.summaryDeviceOnlineCount(oid, beginTime, endTime);
    }

    @Override
    public void modifyDevLocation(DeviceLocationModifyDto deviceLocationModifyDto) throws AppBizException {
        // 参数判空
        if(StringUtils.isBlank(deviceLocationModifyDto.getOid())) {
            throw new AppBizException(AppExCode.PARAMS_NULL, "oid is null");
        }
        if(deviceLocationModifyDto.getOperatorId() == null) {
            throw new AppBizException(AppExCode.PARAMS_NULL, "operator id is null");
        }
        if(deviceLocationModifyDto.getOrgId()  == null) {
            throw new AppBizException(AppExCode.PARAMS_NULL, "org id is null");
        }
        if(StringUtils.isBlank(deviceLocationModifyDto.getDevSn())) {
            throw new AppBizException(AppExCode.PARAMS_NULL, "sn is null");
        }
        if(StringUtils.isBlank(deviceLocationModifyDto.getLocation())) {
            throw new AppBizException(AppExCode.PARAMS_NULL, "location is null");
        }
        // 校验 locationSource 是否合法
        try{
            LocationSourceEnum.valueOf(deviceLocationModifyDto.getLocationSource());
        }catch (Exception e) {
            log.error("Location source not found", e);
            throw new AppBizException(AppExCode.PARAMS_ERROR, "Location source not found");
        }

        //判断地理位置信息合法
        String[] locationGroup = deviceLocationModifyDto.getLocation().split(",");
        if(locationGroup.length != 2) {
            throw new AppBizException(AppExCode.PARAMS_ERROR, "location is illegal");
        }
        if(!isNumeric(locationGroup[0]) || !isNumeric(locationGroup[1])) {
            throw new AppBizException(AppExCode.PARAMS_ERROR, "location is illegal");
        }
        StatusDevice statusDevice = statusDeviceDao.findDeviceStatus(deviceLocationModifyDto.getDevSn(), deviceLocationModifyDto.getOid());
        // 要修改的记录不存在，抛异常
        if(statusDevice == null) {
            throw new AppBizException(AppExCode.OBJECT_NOT_FOUND, "Cannot find device information");
        }
        statusDevice.setLatLng(deviceLocationModifyDto.getLocation());
        statusDevice.setLocationSource(deviceLocationModifyDto.getLocationSource());
        // 同步修改给 geo
        syncUpdateToGeo(locationGroup, deviceLocationModifyDto);
        // 修改本服务的地理位置信息
        statusDeviceDao.updateByPrimaryKeySelective(statusDevice);
    }

    public boolean isNumeric(String str) {
        return str.matches("-?\\d+(\\.\\d+)?");  // 匹配包括负数和小数
    }

    private void syncUpdateToGeo(String[] locationGroup, DeviceLocationModifyDto dto){
        LatLngEntity latLngEntity = new LatLngEntity();
        latLngEntity.setLat(locationGroup[0]);
        latLngEntity.setLng(locationGroup[1]);
        DeviceBindEntity deviceBindInfo = new DeviceBindEntity();
        deviceBindInfo.setOperatorId(dto.getOperatorId());
        deviceBindInfo.setOrgId(dto.getOrgId());
        deviceBindInfo.setGeoTraceFlag(dto.getGeoTraceFlag());
        localDBV3Service.sendGeoLocation(latLngEntity, dto.getDevSn(),
                dto.getOid(), deviceBindInfo, dto.getLocationSource(),null,null);
    }

    private List<BatteryData> getBatteryData(StatusDevice statusDevice){
        List<BatteryData> res = new ArrayList<>();

        BatteryData batterySn = new BatteryData();
        batterySn.setAttrCode("BATTERY_SN");
        if(StringUtils.isNotBlank(statusDevice.getBatterySn())) {
            batterySn.setAttrValue(statusDevice.getBatterySn());
        }
        res.add(batterySn);

        BatteryData batteryQuality = new BatteryData();
        batteryQuality.setAttrCode("BATTERY_QUALITY");
        if(statusDevice.getBatteryQuality() != null) {
            batteryQuality.setAttrValue(String.valueOf(statusDevice.getBatteryQuality()));
        }
        res.add(batteryQuality);

        BatteryData batteryHealth = new BatteryData();
        batteryHealth.setAttrCode("BATTERY_HEALTH");
        if(statusDevice.getBatteryHealth() != null) {
            batteryHealth.setAttrValue(String.valueOf(statusDevice.getBatteryHealth()));
        }
        res.add(batteryHealth);

        BatteryData batteryCycles = new BatteryData();
        batteryCycles.setAttrCode("BATTERY_CYCLES");
        if(statusDevice.getBatteryCycles() != null) {
            batteryCycles.setAttrValue(String.valueOf(statusDevice.getBatteryCycles()));
        }
        res.add(batteryCycles);

        BatteryData batteryProDate = new BatteryData();
        batteryProDate.setAttrCode("BATTERY_PRODUCTION_DATE");
        if(StringUtils.isNotBlank(statusDevice.getBatteryProductionDate())) {
            batteryProDate.setAttrValue(
                    formatBatteryProdDate(statusDevice.getBatteryProductionDate())
            );
        }
        res.add(batteryProDate);

        BatteryData batteryReplaceDate = new BatteryData();
        batteryReplaceDate.setAttrCode("BATTERY_REPLACE_DATE");
        if(statusDevice.getBatteryReplaceDate() != null) {
            batteryReplaceDate.setAttrValue(String.valueOf(statusDevice.getBatteryReplaceDate()));
        }
        res.add(batteryReplaceDate);

        BatteryData batteryVerifiedState = new BatteryData();
        batteryVerifiedState.setAttrCode("BATTERY_VERIFIED_STATE");
        if(statusDevice.getBatteryVerifiedState() != null) {
            batteryVerifiedState.setAttrValue(String.valueOf(statusDevice.getBatteryVerifiedState()));
        }
        res.add(batteryVerifiedState);

        return res;
    }

    @Override
    public void syncRuntimeInfo(DeviceRuntimeDto deviceRuntimeDto) throws AppBizException {
        StatusDevice statusDevice = statusDeviceDao.findDeviceStatus(deviceRuntimeDto.getDevSn(), deviceRuntimeDto.getOid());
        if(statusDevice != null) {
            boolean flag = false;
            if(StringUtils.isNotBlank(deviceRuntimeDto.getLatLng())) {
                try {
                    JSONObject json = new JSONObject(deviceRuntimeDto.getLatLng());
                    String latlng = json.getString("lat") + "," + json.getString("lng");
                    statusDevice.setLatLng(latlng);
                    statusDevice.setGpsStatus(Const.VLDSTATE_VALID);
                    statusDevice.setLastValidGpsTime(Instant.now().getEpochSecond());
                    DeviceBindEntity deviceBindInfo = null;
                    try {
                        deviceBindInfo = remoteEstateDeviceApi.getDeviceBindInfo(deviceRuntimeDto.getDevSn(), deviceRuntimeDto.getOid());
                        LatLngEntity entity = null;
                        entity.setLat(json.getString("lat"));
                        entity.setLng(json.getString("lng"));
                        localDBV3Service.sendGeoLocation(entity, deviceRuntimeDto.getDevSn(),deviceRuntimeDto.getOid(), deviceBindInfo, null,null,null);
                    } catch (Exception e) {
                        log.error(NestedExceptionUtils.buildMessage("Does NOT find binding of device", e));
                    }
                    flag = true;
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

            }else{
                statusDevice.setGpsStatus(Const.VLDSTATE_INVALID);
            }
           if(StringUtils.isNotBlank(deviceRuntimeDto.getSleepTime())) {
               statusDevice.setDeviceScreenTimeout(Integer.valueOf(deviceRuntimeDto.getSleepTime())*1000);
               flag = true;
           }
           if(flag) {
               statusDevice.setUpdEpochsecond(Instant.now().getEpochSecond());
               statusDeviceDao.updateByPrimaryKey(statusDevice);
           }

        }


    }

    private String formatBatteryProdDate(String prodDate){
        Integer year = Integer.parseInt("20" + prodDate.substring(0, 2));
        int weekOfYear = Integer.parseInt(prodDate.substring(2));
        LocalDate prodLocalDate = DateUtils.getYearWeekDelta(year, weekOfYear, 1);
        return DateUtils.format(prodLocalDate, "yyyy-MM-dd");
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

    @Override
    public List<PieDataVo> summaryDeviceApn(String oid) {
        List<DeviceAPNSummaryVo> list = statusDeviceDao.summaryAPN(oid);
        List<PieDataVo> pieDataVoList = new ArrayList<>();
        PieDataVo pieDataVo;
        for(DeviceAPNSummaryVo deviceAPNSummaryVo:list){
            pieDataVo = new PieDataVo();
            if(StringUtils.isBlank(deviceAPNSummaryVo.getDefaultApn())){
               pieDataVo.setName("");
            }else{
                pieDataVo.setName(deviceAPNSummaryVo.getDefaultApn());
            }
            pieDataVo.setValue(deviceAPNSummaryVo.getApnCount());
            pieDataVoList.add(pieDataVo);
        }
        return pieDataVoList;
    }

    @Override
    public PageInfo<StatusDeviceVo> findStatusDeviceList(Pageable pageable, String oid, StatusDeviceDto statusDeviceDto) {
        LocalDate localDate = LocalDate.now();
        localDate = localDate.minusDays(1);
        String summaryMonth = DateUtils.format(localDate).substring(0,6);
        if(statusDeviceDto.getOrgId() !=  null) {
            List<Long> orgIds = organizationApiService.getAllSubOrgIds(statusDeviceDto.getOrgId(), CharacterEnum.OPERATOR.getCode(), statusDeviceDto.getOperatorId(), true);
            statusDeviceDto.setOrgIds(orgIds);
        }
        return PageHelper.startPage(pageable.getPageNo(), pageable.getPageSize()).doSelectPageInfo(
                () -> statusDeviceDao.findDeviceStatusList(oid,summaryMonth,statusDeviceDto)
        );
    }

    @Override
    public void flushDeviceStatus(FlushGeoLocationDto flushGeoLocationDto) {
        statusDeviceDao.updateLatlng(flushGeoLocationDto.getDevSn(),flushGeoLocationDto.getOid(), flushGeoLocationDto.getLatLng(),flushGeoLocationDto.getLastValidGpsTime() , flushGeoLocationDto.getGpsStatus());
    }
}
