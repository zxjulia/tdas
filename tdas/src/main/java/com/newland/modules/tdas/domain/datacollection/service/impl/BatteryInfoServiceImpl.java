package com.newland.modules.tdas.domain.datacollection.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.newland.modules.authorizationapi.api.OrganizationApiService;
import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.dao.BatteryInfoDao;
import com.newland.modules.tdas.domain.datacollection.dao.StatusDeviceDao;
import com.newland.modules.tdas.domain.datacollection.entity.StatusDeviceVo;
import com.newland.modules.tdas.domain.datacollection.model.BatteryInfo;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.domain.datacollection.service.BatteryInfoService;
import com.newland.modules.tdas.domain.datacollection.vo.BatterySummaryHealthVo;
import com.newland.modules.tdas.domain.datacollection.vo.BatterySummaryReasonVo;
import com.newland.modules.tdas.domain.datacollection.vo.BatterySummaryWarnedVo;
import com.newland.modules.tdas.feign.terminal.RemoteEstateDeviceApi;
import com.newland.modules.tdas.properties.ExceptionType;
import com.newland.modules.tdas.properties.TdasProperties;
import com.newland.modules.tdasapi.dto.BatteryInfoDto;
import com.newland.modules.tdasapi.dto.BatterySyncDto;
import com.newland.modules.tdasapi.entity.*;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.fty.web.base.dao.Pageable;
import org.fty.web.base.util.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/30 19:10
 * @description：device status service
 * @modified By：
 * @version: $
 */
@Service
@Slf4j
public class BatteryInfoServiceImpl implements BatteryInfoService {
    @Autowired
    private BatteryInfoDao batteryInfoDao;

    @Autowired
    private TdasProperties tdasProperties;

    @Autowired
    private OrganizationApiService organizationApiService;

    @Autowired
    private StatusDeviceDao statusDeviceDao;

    @Autowired
    private RemoteEstateDeviceApi remoteEstateDeviceApi;

    @Override
    public BatteryInfoVo findBatteryInfo(String oid, String devSn) {
        BatteryInfo batteryInfo = batteryInfoDao.findBatteryInfo(devSn,oid);
        BatteryInfoVo batteryInfoVo = new BatteryInfoVo();
        if(batteryInfo != null) {
            BeanUtils.copyProperties(batteryInfo, batteryInfoVo);
        }
        return batteryInfoVo;
    }

    @Override
    public PageInfo<BatteryInfoVo> findBatteryInfoList(Pageable pageable, BatteryInfoDto batteryInfoDto) {
        if(batteryInfoDto.getOrgId() !=  null) {
            List<Long> orgIds = organizationApiService.getAllSubOrgIds(batteryInfoDto.getOrgId(), CharacterEnum.OPERATOR.getCode(), batteryInfoDto.getOperatorId(), true);
            batteryInfoDto.setOrgIds(orgIds);
        }
        return PageHelper.startPage(pageable.getPageNo(), pageable.getPageSize()).doSelectPageInfo(
                () -> batteryInfoDao.findBatteryInfoList(batteryInfoDto)
        );
    }

    @Override
    public List<PieDataVo> summaryBatteryInfoByWarned(BatteryInfoDto batteryInfoDto) {
        BatterySummaryWarnedVo batterySummaryWarnedVo = batteryInfoDao.summaryBatteryInfoByWarned(batteryInfoDto);
        List<PieDataVo> list = new ArrayList<>();
        PieDataVo pieDataVo = new PieDataVo();
        pieDataVo.setName("health");
        pieDataVo.setValue(batterySummaryWarnedVo.getHealthCount());
        list.add(pieDataVo);
        pieDataVo = new PieDataVo();
        pieDataVo.setName("red_warned");
        pieDataVo.setValue(batterySummaryWarnedVo.getRedCount());
        list.add(pieDataVo);
        pieDataVo = new PieDataVo();
        pieDataVo.setName("yellow_warned");
        pieDataVo.setValue(batterySummaryWarnedVo.getYellowCount());
        list.add(pieDataVo);
        return list;
    }

    @Override
    public TypicalDataVo summaryBatteryInfoByHealthStatus(BatteryInfoDto batteryInfoDto) {
        List<BatterySummaryHealthVo> list = batteryInfoDao.summaryBatteryInfoByHealthStatus(batteryInfoDto);
        List<Series> seriesList = new ArrayList<>();
        List<String> xaxisData = new ArrayList<>();
        Series healthSeries = new Series();
        healthSeries.setName("health_count");
        healthSeries.setType(Const.ChartType.BAR);
        healthSeries.setData(new ArrayList<>());
        Series unHealthSeries = new Series();
        unHealthSeries.setName("unHealth_count");
        unHealthSeries.setType(Const.ChartType.BAR);
        unHealthSeries.setData(new ArrayList<>());
        list.forEach(batterySummaryHealthVo -> {
            healthSeries.getData().add(batterySummaryHealthVo.getHealthCount());
            unHealthSeries.getData().add(batterySummaryHealthVo.getUnHealthCount());
            xaxisData.add(batterySummaryHealthVo.getDeviceModel());
        });
        TypicalDataVo typicalDataVo = new TypicalDataVo();
        seriesList.add(healthSeries);
        seriesList.add(unHealthSeries);
        typicalDataVo.setSeriesList(seriesList);
        typicalDataVo.setXAxisData(xaxisData);
        return typicalDataVo;
    }

    @Override
    public List<PieDataVo> summaryBatteryInfoByReason(BatteryInfoDto batteryInfoDto) {
        List<BatterySummaryReasonVo> list = batteryInfoDao.summaryBatteryInfoByReason(batteryInfoDto);
        List<ExceptionType> exceptionTypeList = tdasProperties.getExceptionList();
        //List<Series> seriesList = new ArrayList<>();
        //List<String> xaxisData = new ArrayList<>();
        //Series series = new Series();
        //series.setName("red_yellow_reason_count");
        //series.setType(Const.ChartType.BAR);
        //series.setData(new ArrayList<>());
        //list.forEach(batterySummaryReasonVo -> {
        //    series.getData().add(batterySummaryReasonVo.getNum());
        //    xaxisData.add(String.valueOf(batterySummaryReasonVo.getRedYellowReason()));
        //});
        //TypicalDataVo typicalDataVo = new TypicalDataVo();
        //seriesList.add(series);
        //typicalDataVo.setSeriesList(seriesList);
        //typicalDataVo.setXAxisData(xaxisData);
        List<PieDataVo> pieDataVoList = new ArrayList<>();
        List<Long> dataList = new ArrayList<>();
        for(int i =0;i < exceptionTypeList.size();i++){
            dataList.add(0L);
        }
        list.forEach(batterySummaryReasonVo -> {
            for(int i =0;i < exceptionTypeList.size();i++){
                ExceptionType exceptionType = exceptionTypeList.get(i);
                if(exceptionType.getValue().indexOf(String.valueOf(batterySummaryReasonVo.getRedYellowReason())) >= 0){
                    Long data = dataList.get(i);
                    if(batterySummaryReasonVo.getNum() != null) {
                        data += batterySummaryReasonVo.getNum();
                    }
                    dataList.set(i,data);
                    break;
                }
            }

        });
        for(int i = 0; i < exceptionTypeList.size(); i++){
            ExceptionType exceptionType= exceptionTypeList.get(i);
            Long data = dataList.get(i);
            PieDataVo pieDataVo = new PieDataVo();
            pieDataVo.setValue(data);
            pieDataVo.setName(exceptionType.getCode());
            pieDataVoList.add(pieDataVo);
        }
        return pieDataVoList;
    }

    @Override
    public void initHealth(String oid, String devSn) {
        BatteryInfo batteryInfo = batteryInfoDao.findBatteryInfo(devSn,oid);
        if(batteryInfo != null){
            batteryInfo.setHealthStatus(Const.BatteryHealth.BATTERY_HEALTH_GOOD);
            batteryInfo.setRedYellowReason(Const.RED_YELLOW_REASON_RANGE.RED_YELLOW_REASON_RANGE_BEGIN);
            batteryInfo.setUpdTime(Instant.now().getEpochSecond());
            batteryInfoDao.updateByPrimaryKey(batteryInfo);
        }
    }


    @Override
    public void syncInfo(String oid, String devSn, BatterySyncDto batterySyncDto) {
        DeviceBindEntity deviceBindInfo = null;
        try {
            deviceBindInfo = remoteEstateDeviceApi.getDeviceBindInfo(devSn, oid);
        } catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Does NOT find binding of device", e));
        }
        BatteryInfo batteryInfo = batteryInfoDao.findBatteryInfo(devSn,oid);
        Long now = Instant.now().getEpochSecond();
        if(batteryInfo != null){
            batteryInfo.setBatterySn(batterySyncDto.getBatterySn());
            batteryInfo.setUpdTime(now);
            batteryInfo.setOrgId(deviceBindInfo.getOrgId());
            batteryInfoDao.updateByPrimaryKey(batteryInfo);
        }else{
           batteryInfo = new BatteryInfo();
           batteryInfo.setOid(oid);
           batteryInfo.setDevSn(devSn);
           batteryInfo.setOrgId(deviceBindInfo.getOrgId());
           batteryInfo.setBatterySn(batterySyncDto.getBatterySn());
           batteryInfo.setRedYellowReason(100000);
           batteryInfo.setCreTime(now);
           batteryInfoDao.insert(batteryInfo);
        }
        StatusDevice statusDevice = statusDeviceDao.findDeviceStatus(devSn,oid);
        if(statusDevice != null){
            statusDevice.setBatteryReplaceDate(batterySyncDto.getBatteryReplaceDate());
            statusDevice.setOrgId(deviceBindInfo.getOrgId());
            statusDevice.setBatterySn(batterySyncDto.getBatterySn());
            statusDevice.setUpdEpochsecond(now);
            statusDeviceDao.updateByPrimaryKey(statusDevice);
        }else{
            statusDevice = new StatusDevice();
            statusDevice.setOrgId(deviceBindInfo.getOrgId());
            statusDevice.setOid(oid);
            statusDevice.setDevSn(devSn);
            statusDevice.setDeviceModel(deviceBindInfo.getModelCode());
            statusDevice.setBatterySn(batterySyncDto.getBatterySn());
            statusDevice.setBatteryReplaceDate(batterySyncDto.getBatteryReplaceDate());
            statusDevice.setUpdEpochsecond(0L);
            statusDeviceDao.insert(statusDevice);
        }
    }

    @Override
    public List<BatteryExceptionVo> findBatteryGeo(BatteryInfoDto batteryInfoDto) {
        List<BatteryExceptionVo> list = new ArrayList<>();
        Pageable pageable = new Pageable();
        pageable.setPageNo(1);
        pageable.setPageSize(900);
        PageInfo<BatteryInfoVo> pageInfo = findBatteryInfoList(pageable,batteryInfoDto);
        change2geo(list,pageInfo);
        int pageNo = 2;
        int limitCount = pageInfo.getList().size();
        while(pageNo <= pageInfo.getPages() && (batteryInfoDto.getLimitCount() ==null || limitCount < batteryInfoDto.getLimitCount()) && limitCount < 50000){
            pageable.setPageNo(pageNo);
            pageInfo = findBatteryInfoList(pageable,batteryInfoDto);
            change2geo(list,pageInfo);
            pageNo ++;
            limitCount += pageInfo.getList().size();
        }
        return list;
    }

    private void change2geo(List<BatteryExceptionVo> list,PageInfo<BatteryInfoVo> pageInfo){
        List<String> devSnList = new ArrayList<>();
        for(BatteryInfoVo batteryInfoVo:pageInfo.getList()){
            devSnList.add(batteryInfoVo.getDevSn());
        }
        if(devSnList.size() > 0) {
            List<StatusDeviceVo> geoList = statusDeviceDao.findDeviceGeo(devSnList, null);
            for (StatusDeviceVo statusDeviceVo : geoList) {
                BatteryExceptionVo batteryExceptionVo = new BatteryExceptionVo();
                batteryExceptionVo.setDevSn(statusDeviceVo.getDevSn());
                if (StringUtils.isNotBlank(statusDeviceVo.getLatLng())) {
                    String[] latlng = statusDeviceVo.getLatLng().split(",");
                    batteryExceptionVo.setLat(Double.valueOf(latlng[0]));
                    batteryExceptionVo.setLng(Double.valueOf(latlng[1]));
                    list.add(batteryExceptionVo);
                }

            }
        }
    }
}


