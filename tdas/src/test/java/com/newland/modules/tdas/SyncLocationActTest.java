package com.newland.modules.tdas;

import com.fasterxml.jackson.core.type.TypeReference;
import com.newland.modules.domain.geo.dto.LocationResult;
import com.newland.modules.domain.geo.dto.MapApiUsageDetail;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.OperatorLocationStatsMonthDao;
import com.newland.modules.tdas.domain.datacenter.model.LocationActDevMonthly;
import com.newland.modules.tdas.domain.datacenter.model.OperatorLocationStatsMonth;
import com.newland.modules.tdas.domain.datacenter.service.LocationActDevMonthlyService;
import com.newland.modules.tdas.domain.datacollection.entity.BaseStationEntity;
import com.newland.modules.tdas.feign.statistic.RemoteGeoLocationApi;
import com.newland.modules.tdas.job.ScheduleJobs;
import com.newland.modules.tdas.utils.DateUtils;
import org.fty.web.base.util.JacksonUtil;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;

/**
 * SyncActivatinDataTest 类描述
 *
 * @author linbin
 * @date 2026/3/11 16:16
 * @since 1.0
 */
@SpringBootTest
@RunWith(SpringRunner.class)
public class SyncLocationActTest {

    @Autowired
    private ScheduleJobs jobs;
    @Autowired
    private RemoteGeoLocationApi remoteGeoLocationApi;
    @Autowired
    private LocationActDevMonthlyService locationActDevMonthlyService;
    @Autowired
    private OperatorLocationStatsMonthDao operatorLocationStatsMonthDao;
    @Test
    public void syncDeviceActivationTimeJob(){
        List<OperatorLocationStatsMonth> apiResultList = new ArrayList<>();
        OperatorLocationStatsMonth operatorLocationStatsMonth = new OperatorLocationStatsMonth();
        operatorLocationStatsMonth.setTotal(222l);
        operatorLocationStatsMonth.setLocationType("sdk");
        operatorLocationStatsMonth.setLocationProvider("google");
        operatorLocationStatsMonth.setFailCount(1l);
        operatorLocationStatsMonth.setSuccessCount(3l);
        operatorLocationStatsMonth.setStatisticMonth(202606l);
        apiResultList.add(operatorLocationStatsMonth);

        operatorLocationStatsMonthDao.batchInsert(apiResultList);

//        jobs.statisticsLocationActiveDeviceTimeJob();
//        jobs.statisticsLocationApiDailyTimeJob();

//        LocationResult locationResult =  remoteGeoLocationApi.selectLastLocationByDevSn("sdfsfsw");
//        System.out.println(locationResult.toString());


        // 获取数据库中上一次保存的WiFi信息（存储格式：["AA:BB:CC:DD:EE:01", "AA:BB:CC:DD:EE:02"]）
//        List<String> lastWifiKeys = JacksonUtil.str2Obj("[\"AA:BB:CC:DD:EE:01\", \"AA:BB:CC:DD:EE:02\"]", new TypeReference<List<String>>() {});
//
//
//        for (String s:lastWifiKeys){
//            System.out.println(s);
//        }

//        List<String> currentBaseStationKeys = new ArrayList<>();
//
//        BaseStationEntity station0 = new BaseStationEntity();
//        station0.setCid(1);
//        station0.setLac(2);
//        station0.setMnc(3);
//        station0.setMcc(4);
//        station0.setLevel("-2");
//
//        BaseStationEntity station1 = new BaseStationEntity();
//        station1.setCid(1);
//        station1.setLac(2);
//        station1.setMnc(3);
//        station1.setMcc(4);
//        station1.setLevel("-23");
//        List<BaseStationEntity> list = new ArrayList<>();
//        list.add(station0);
//        list.add(station1);
//        for (BaseStationEntity station : list) {
//            String key = String.format("%d:%d:%d:%d",
//                    station.getMcc(), station.getMnc(), station.getLac(), station.getCid());
//            currentBaseStationKeys.add(key);
//            System.out.println(key);
//        }
//        String cellInfoJson = JacksonUtil.obj2Str(currentBaseStationKeys);
//        System.out.println(cellInfoJson);
    }

    @Test
    public void apiDaily(){



        List<MapApiUsageDetail> list = new ArrayList<>();
        MapApiUsageDetail mapApiUsageDetail = new MapApiUsageDetail();
        mapApiUsageDetail.setModelCode("90s");
        mapApiUsageDetail.setApiType("google");
        mapApiUsageDetail.setOrgId(1039902l);
        mapApiUsageDetail.setDevSn("sdfsfsw");
        mapApiUsageDetail.setOid("111111111");
        mapApiUsageDetail.setMerchantId(33333l);
        mapApiUsageDetail.setResultStatus(0);

        MapApiUsageDetail mapApiUsageDetail1 = new MapApiUsageDetail();
        mapApiUsageDetail1.setModelCode("90s");
        mapApiUsageDetail1.setApiType("google");
        mapApiUsageDetail1.setOrgId(1039902l);
        mapApiUsageDetail1.setDevSn("sdfsfsw");
        mapApiUsageDetail1.setOid("111111111");
        mapApiUsageDetail1.setMerchantId(33333l);
        mapApiUsageDetail1.setResultStatus(0);
        list.add(mapApiUsageDetail);
        list.add(mapApiUsageDetail1);
        remoteGeoLocationApi.saveDetail(list);

    }

    @Test
    public void monthAct(){

        LocationActDevMonthly locationActDevMonthly = new LocationActDevMonthly();
        locationActDevMonthly.setLocationType(Const.LocationType.SDK);
        locationActDevMonthly.setLocationProvider(Const.LocationProvider.QUALCOMM);
        locationActDevMonthly.setDevSn("2222");
        locationActDevMonthly.setModelCode("VB79");
        locationActDevMonthly.setMonth(DateUtils.getCurrentYearMonth());
        locationActDevMonthly.setOrgId(23235l);
        locationActDevMonthly.setOid("2222");
        locationActDevMonthly.setMerchantId(-1L);
        locationActDevMonthlyService.insert(locationActDevMonthly);

        LocationActDevMonthly locationActDevMonthly1 = new LocationActDevMonthly();
        locationActDevMonthly1.setLocationType(Const.LocationType.API);
        locationActDevMonthly1.setLocationProvider(Const.LocationProvider.GOOGLE);
        locationActDevMonthly1.setDevSn("2222");
        locationActDevMonthly1.setModelCode("VB79");
        locationActDevMonthly1.setMonth(DateUtils.getCurrentYearMonth());
        locationActDevMonthly1.setOrgId(23235l);
        locationActDevMonthly1.setOid("2222");
        locationActDevMonthly1.setMerchantId(-1L);
        locationActDevMonthlyService.insert(locationActDevMonthly1);

    }
}
