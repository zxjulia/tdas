package com.newland.modules.tdas.job;

import com.google.gson.Gson;
import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.authorizationapi.common.NlPageInfo;
import com.newland.modules.authorizationapi.entity.OperatorEntity;
import com.newland.modules.authorizationapi.entity.OrganizationEntity;
import com.newland.modules.domain.geo.dto.MonthlyStatResult;
import com.newland.modules.domain.geo.dto.TimeStatResult;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceStaisticsOsVo;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceStatisticsVo;
import com.newland.modules.managementapi.domain.device.dto.DeviceActivationDateDto;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.*;
import com.newland.modules.tdas.domain.datacenter.model.*;
import com.newland.modules.tdas.domain.datacenter.service.StatisticOrganizationHourService;
import com.newland.modules.tdas.domain.datacenter.vo.OidActiveDevStatVO;
import com.newland.modules.tdas.domain.datacollection.dao.DeviceActivationTimeDao;
import com.newland.modules.tdas.domain.datacollection.entity.DeviceActivationEntity;
import com.newland.modules.tdas.feign.authorization.RemoteOrganizationApiService;
import com.newland.modules.tdas.feign.authorization.RemoteOperatorApiService;
import com.newland.modules.tdas.feign.geo.RemoteGeoApi;
import com.newland.modules.tdas.feign.statistic.RemoteEstateDeviceStatisticApi;
import com.newland.modules.tdas.feign.statistic.RemoteGeoLocationApi;
import com.newland.modules.tdas.feign.terminal.DeviceAvtivationDateApiService;
import lombok.extern.slf4j.Slf4j;
import org.fty.web.base.exception.AppBizException;
import org.fty.web.base.util.DateUtils;
import org.fty.web.base.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/25 18:55
 * @description：定时任务
 * @modified By：
 * @version: $
 */
@Component
@Slf4j
@EnableScheduling
public class ScheduleJobs {


    @Value("${schedule.runbatch.cron.host-name}")
    private String hostName;

    @Autowired
    private StatisticDevDailyDao statisticDevDailyDao;

    @Autowired
    private StatisticAppDailyDao statisticAppDailyDao;

    @Autowired
    private StatisticOperatorDailyDao statisticOperatorDailyDao;

    @Autowired
    private StatisticOperatorMerchantDailyDao statisticOperatorMerchantDailyDao;

    @Autowired
    private RemoteEstateDeviceStatisticApi remoteEstateDeviceStatisticApi;

    @Autowired
    private RemoteOperatorApiService remoteOperatorApiService;

    @Autowired
    private RemoteOrganizationApiService organizationApiService;

    @Autowired
    private StatisticDevMonthDao statisticDevMonthDao;

    @Autowired
    private StatisticNetworkStatsDao statisticNetworkStatsDao;

    @Autowired
    private StatisticNetworkStatsEventDao statisticNetworkStatsEventDao;


    @Autowired
    private StatisticOrganizationHourService statisticOrganizationHourService;
    @Autowired
    private DeviceActivationTimeDao deviceActivationTimeDao;

    @Autowired
    private DeviceAvtivationDateApiService deviceAvtivationDateApiService;

    @Autowired
    private StatisticOperatorMonthDao statisticOperatorMonthDao;
    @Autowired
    private LocationActDevMonthlyDao locationActDevMonthlyDao;
    @Autowired
    private AdminActDevMonthlyDao adminActDevMonthlyDao;
    @Autowired
    private OperatorActDevMonthlyDao operatorActDevMonthlyDao;

    @Autowired
    private RemoteGeoLocationApi remoteGeoLocationApi;
    @Autowired
    private ApiLocationStatsDailyDao apiLocationStatsDailyDao;
    @Autowired
    private OperatorLocationStatsMonthDao operatorLocationStatsMonthDao;

    @Scheduled(cron = "${schedule.runbatch.cron.day-statistical}")
    public void dayStatisticalJob() {
        if (verifyHost() == false) {
            return;
        }
        //当前逻辑为没有运营商下
        LocalDateTime dateTime = LocalDateTime.now();
        log.info("dayStatisticalJob======== [{}] 日统计定时任务触发!", dateTime);
        LocalDateTime yesterday = dateTime.plusDays(-1);
        String collectionDate = DateUtils.format(yesterday, "yyyyMMdd");
        for (int i = 0; i < 16; i++) {
            int tableHash = i;
            //汇总设备日统计数据
            statisticDevDailyDao.insertStatisticDevDailyBatch(collectionDate, tableHash);
            //汇总应用日统计数据
            statisticAppDailyDao.batchInsert(collectionDate, tableHash);
            //汇总设备月统计数据
            statisticDevMonthDao.batchInsert(collectionDate, collectionDate.substring(0, 6), tableHash);
            statisticDevMonthDao.batchUpdate(collectionDate, collectionDate.substring(0, 6), tableHash);

            //汇总运营商统计数据
            statisticOperatorDailyDao.batchInsert(collectionDate, tableHash);
            //汇总运营商商户统计数据
            statisticOperatorMerchantDailyDao.batchInsert(collectionDate, tableHash);
        }


        //查询所有运营商
        NlPageInfo<OperatorEntity> operatorPageInfo = remoteOperatorApiService.query(null, null, null, 1, null, null, 0, 800);
        List<OperatorEntity> operatorList = operatorPageInfo.getData();
        log.info("运营商数据：" + new Gson().toJson(operatorList));
        //遍历所有运营商，查询设备统计数据
        for (OperatorEntity operatorEntity : operatorList) {
            if (StringUtils.isNotBlank(operatorEntity.getOid())) {
                OrganizationEntity organizationEntity = organizationApiService.findTopOrgByCharacter(CharacterEnum.OPERATOR.getCode(), operatorEntity.getOperatorId());
                List<Long> orgIds = organizationApiService.getAllSubOrgIds(organizationEntity.getOrgId(), CharacterEnum.OPERATOR.getCode(), operatorEntity.getOperatorId(), true);
                for (Long orgId : orgIds) {
                    String charactorCode = "ORG";
                    Long keyId = orgId;
                    DeviceStatisticsVo deviceStatisticsVo = remoteEstateDeviceStatisticApi.statisticsEstateInfo(operatorEntity.getOid(), charactorCode, keyId, collectionDate);
                    log.info("运营商" + operatorEntity.getOid() + ":" + new Gson().toJson(deviceStatisticsVo));
                    StatisticOperatorMerchantDaily statisticOperatorMerchantDaily = statisticOperatorMerchantDailyDao.findByCondition(collectionDate, operatorEntity.getOid(), keyId, null);
                    List<StatisticOperatorDaily> statisticOperatorDailyList = statisticOperatorDailyDao.findByCondition(collectionDate, operatorEntity.getOid(), keyId, null);
                    int j = 0;
                    StatisticOperatorDaily statisticOperatorDaily;
                    if (statisticOperatorMerchantDaily == null) {
                        statisticOperatorMerchantDaily = new StatisticOperatorMerchantDaily();
                        statisticOperatorMerchantDaily.setOid(operatorEntity.getOid());
                        statisticOperatorMerchantDaily.setOrgId(keyId);
                        statisticOperatorMerchantDaily.setResellerId(-1L);
                        statisticOperatorMerchantDaily.setSummaryDate(collectionDate);
                        statisticOperatorMerchantDaily.setMerchantActiveCount(0L);
                        statisticOperatorMerchantDaily.setNewMerchantCount(Optional.ofNullable(deviceStatisticsVo.getActiveMerchantCounts()).orElse(0L));
                        statisticOperatorMerchantDailyDao.insert(statisticOperatorMerchantDaily);
                    } else {
                        statisticOperatorMerchantDaily.setNewMerchantCount(Optional.ofNullable(deviceStatisticsVo.getActiveMerchantCounts()).orElse(0L));
                        statisticOperatorMerchantDailyDao.updateByPrimaryKey(statisticOperatorMerchantDaily);
                    }
                    for (DeviceStaisticsOsVo deviceStaisticsOsVo : deviceStatisticsVo.getDeviceStaisticsOsVoList()) {
                        for (j = 0; j < statisticOperatorDailyList.size(); j++) {
                            statisticOperatorDaily = statisticOperatorDailyList.get(j);
                            if (statisticOperatorDaily.getModelCode().equals(deviceStaisticsOsVo.getModelCode())) {
                                statisticOperatorDaily.setDeviceActiveCount(Optional.ofNullable(deviceStaisticsOsVo.getActiveCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceRecoveryCount(Optional.ofNullable(deviceStaisticsOsVo.getRevokeCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceRepairCount(Optional.ofNullable(deviceStaisticsOsVo.getRepairCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceActiveCountAccumulative(Optional.ofNullable(deviceStaisticsOsVo.getTotalActiveCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceCount(Optional.ofNullable(deviceStaisticsOsVo.getDeviceCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceInventoryCount(Optional.ofNullable(deviceStaisticsOsVo.getTotalInventoryCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceScrappedCount(Optional.ofNullable(deviceStaisticsOsVo.getScrapCounts()).orElse(0L));
                                statisticOperatorDaily.setGetDeviceScrappedCountCurrent(Optional.ofNullable(deviceStaisticsOsVo.getTotalInventoryCounts()).orElse(0L));
                                statisticOperatorDailyDao.updateByPrimaryKey(statisticOperatorDaily);
                                break;
                            }
                        }
                        //补充未上送的操作系统数据
                        if (j == statisticOperatorDailyList.size()) {
                            if (StringUtils.isNotBlank(deviceStaisticsOsVo.getOs()) && StringUtils.isNotBlank(deviceStaisticsOsVo.getModelCode())) {
                                statisticOperatorDaily = new StatisticOperatorDaily();
                                statisticOperatorDaily.setOid(operatorEntity.getOid());
                                statisticOperatorDaily.setOrgId(keyId);
                                statisticOperatorDaily.setResellerId(null);
                                statisticOperatorDaily.setOs(deviceStaisticsOsVo.getOs());
                                statisticOperatorDaily.setModelCode(deviceStaisticsOsVo.getModelCode());
                                statisticOperatorDaily.setDeviceActiveCount(Optional.ofNullable(deviceStaisticsOsVo.getActiveCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceRecoveryCount(Optional.ofNullable(deviceStaisticsOsVo.getRevokeCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceRepairCount(Optional.ofNullable(deviceStaisticsOsVo.getRepairCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceActiveCountAccumulative(Optional.ofNullable(deviceStaisticsOsVo.getTotalActiveCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceCount(Optional.ofNullable(deviceStaisticsOsVo.getDeviceCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceInventoryCount(Optional.ofNullable(deviceStaisticsOsVo.getTotalInventoryCounts()).orElse(0L));
                                statisticOperatorDaily.setDeviceScrappedCount(Optional.ofNullable(deviceStaisticsOsVo.getScrapCounts()).orElse(0L));
                                statisticOperatorDaily.setGetDeviceScrappedCountCurrent(Optional.ofNullable(deviceStaisticsOsVo.getTotalInventoryCounts()).orElse(0L));
                                statisticOperatorDaily.setSummaryDate(collectionDate);
                                statisticOperatorDailyDao.insert(statisticOperatorDaily);
                            }
                        }
                    }
                }
            }
        }
    }
	@Scheduled(cron = "${schedule.runbatch.cron.hour-statistical}")
	public void hourStatisticalJob() throws AppBizException {
		if(verifyHost() == false){
			return;
		}
		LocalDateTime lastOneHourTime = LocalDateTime.now().plusHours(-1);
		String summaryHour = com.newland.modules.tdas.utils.DateUtils.formatDateTime(lastOneHourTime, com.newland.modules.tdas.utils.DateUtils.DEFAULT_FMT_HOUR);
        log.info("=== Statistic device online count ["+summaryHour+"]");
		statisticOrganizationHourService.statisticDeviceOnlineCount(summaryHour);
	}

    @Scheduled(cron = "${schedule.runbatch.cron.modem-statistical}")
    public void networkStatsStatisticalJob() throws AppBizException {
        if(verifyHost() == false){
            return;
        }
        LocalDateTime dateTime = LocalDateTime.now();
        log.info("modem StatisticalJob======== [{}] 日统计定时任务触发!", dateTime);
        LocalDateTime yesterday = dateTime.plusDays(-1);
        Long startTime = DateUtils.toDate(yesterday).getTime()/1000;
        Long endTime = DateUtils.toDate(dateTime).getTime()/1000;
        Long creTime = Instant.now().getEpochSecond();
        statisticNetworkStatsDao.batchInsert(startTime, endTime, creTime);
        statisticNetworkStatsDao.batchUpdate(startTime, endTime,creTime);
        statisticNetworkStatsEventDao.batchInsert(startTime, endTime, creTime);
        statisticNetworkStatsEventDao.batchUpdate(startTime, endTime,creTime);

    }

    /**
     * 按月统计运营商相关数据
     */
    @Scheduled(cron = "${schedule.runbatch.cron.month-statistic-operator}")
    public void monthStatisticOperator() {
        if(verifyHost() == false){
            return;
        }
        String lastMonth = calculateLastMonth();
        log.info("=== monthStatisticOperator ["+lastMonth+"]");
        statisticOperatorMonthDao.aggregateMonthlyDataToOperatorTable(lastMonth);


    }



    /**
     *数据同步到设备启动时间表
     * @throws AppBizException
     */
    @Scheduled(cron = "${schedule.runbatch.cron.day-sync-activation}")
    public void syncDeviceActivationTimeJob()  {
        if(verifyHost() == false){
            return;
        }
        Long date = com.newland.modules.tdas.utils.DateUtils.getYesterdayAsLong();
        log.info("syncDeviceActivationTimeJob======== [{}] 日统计定时任务触发!", date);
        syncDeviceActivation(date);
        syncActivationToTomsMars(date);
    }


    /**
     * 按月终端定位统计活跃度和api定位次数
     */
    @Scheduled(cron = "${schedule.runbatch.cron.month-statistic-location-active-device}")
    public void statisticsLocationActiveDeviceTimeJob()  {
        if(verifyHost() == false){
            return;
        }
        String lastMonth = calculateLastMonth();
        log.info("statisticsLocationActiveDeviceTimeJob======== [{}] 月统计定时任务触发!", lastMonth);

        try{
            //按月创建分区
//            String nextMonth = com.newland.modules.tdas.utils.DateUtils.getNextYearMonth()+"";
            LocalDate nextMonth = LocalDate.now().plusMonths(1);
            LocalDate next2Month = LocalDate.now().plusMonths(2);
            LocalDate next3Month = LocalDate.now().plusMonths(3);
            List<LocalDate> localDates = new ArrayList<>();
            localDates.add(nextMonth);
            localDates.add(next2Month);
            localDates.add(next3Month);
            for(LocalDate localDate:localDates){

                String month = com.newland.modules.tdas.utils.DateUtils.getYearMonth(localDate)+"";
                String nextMonthPartition = "p"+month;
                int partitionSize = locationActDevMonthlyDao.findPartition(nextMonthPartition);
                if (partitionSize == 0) {
                    locationActDevMonthlyDao.createPartition(month);
                    log.info("Success to create partition[{}]!!!", month+" "+ nextMonthPartition);
                } else {
                    log.info("The partition[{}] is existed", nextMonthPartition);
                }
            }


            //保留最新4月数据
            LocalDate next4Month = LocalDate.now().minusMonths(4);
            String next4MonthPartition =  "p" + com.newland.modules.tdas.utils.DateUtils.getYearMonth(next4Month);
            int oldPartitionSize = locationActDevMonthlyDao.findPartition(next4MonthPartition);
            if (oldPartitionSize > 0){
                locationActDevMonthlyDao.dropOldPartition(next4MonthPartition);
                log.info("Success to drop partition[{}]!!!", next4MonthPartition);
            } else {
                log.info("Partition[{}] does not exist, skip deletion.", next4MonthPartition);
            }
        }catch (Exception e){

            log.error("Error processing partition[{}]: {}", lastMonth, e.getMessage(), e);
        }

        //统计上个月，使用sdk的活跃终端数
        try{
        Integer sdkCount = locationActDevMonthlyDao.selectSdkActiveDevCountByMonth(lastMonth, Const.LocationProvider.QUALCOMM);

        AdminActDevMonthly adminActDevMonthly = new AdminActDevMonthly();
        adminActDevMonthly.setDevicesCount(Long.valueOf(sdkCount));
        adminActDevMonthly.setLocationProvider(Const.LocationProvider.QUALCOMM);
        adminActDevMonthly.setLocationType(Const.LocationType.SDK);
        adminActDevMonthly.setStatisticMonth(Long.valueOf(lastMonth));
        adminActDevMonthly.setCreTime(Instant.now().getEpochSecond());
        adminActDevMonthlyDao.insert(adminActDevMonthly);

       //统计上个月，各运营商对应的活跃终端数
        List<OperatorActDevMonthly> oidActiveDevStatVOList = locationActDevMonthlyDao.selectAllOidActiveDevStatsByMonth(lastMonth);

        if(oidActiveDevStatVOList != null&&!oidActiveDevStatVOList.isEmpty()){
            operatorActDevMonthlyDao.batchInsert(oidActiveDevStatVOList);
        }
        }catch (Exception e){

            log.error("selectSdkActiveDevCountByMonth[{}]: {}", lastMonth, e.getMessage(), e);
        }

        //按月统计运营商定位成功率
        List<MonthlyStatResult> monthlyStatResults = remoteGeoLocationApi.summaryByMonth(lastMonth);

        List<OperatorLocationStatsMonth> sdkResultList = monthlyStatResults.stream()
                .map(r -> {
                    OperatorLocationStatsMonth entity = new OperatorLocationStatsMonth();
                    entity.setOid(r.getOid());
                    entity.setStatisticMonth(Long.valueOf(lastMonth));
                    entity.setSuccessCount(r.getSuccessCount());
                    entity.setFailCount(r.getFailCount());
                    entity.setTotal(r.getSuccessCount()+r.getFailCount());
                    entity.setLocationProvider(Const.LocationProvider.QUALCOMM);
                    entity.setLocationType(Const.LocationType.SDK);
                    entity.setCreTime(Instant.now().getEpochSecond());
                    entity.setUpdateTime(Instant.now().getEpochSecond());
                    return entity;
                })
                .collect(Collectors.toList());

        List<MonthlyStatResult> monthlyApiStatResults = remoteGeoLocationApi.summaryDetailByMonth(lastMonth);
        List<OperatorLocationStatsMonth> apiResultList = monthlyApiStatResults.stream()
                .map(r -> {
                    OperatorLocationStatsMonth entity = new OperatorLocationStatsMonth();
                    entity.setOid(r.getOid());
                    entity.setStatisticMonth(Long.valueOf(lastMonth));
                    entity.setSuccessCount(r.getSuccessCount());
                    entity.setFailCount(r.getFailCount());
                    entity.setLocationProvider(Const.LocationProvider.GOOGLE);
                    entity.setLocationType(Const.LocationType.API);
                    entity.setTotal(r.getSuccessCount()+r.getFailCount());
                    entity.setCreTime(Instant.now().getEpochSecond());
                    entity.setUpdateTime(Instant.now().getEpochSecond());
                    return entity;
                })
                .collect(Collectors.toList());
        List<OperatorLocationStatsMonth> allList = new ArrayList<>();
        allList.addAll(sdkResultList);
        allList.addAll(apiResultList);
        operatorLocationStatsMonthDao.batchInsert(allList);
    }
    /**
     * 按天统计api定位的次数
     */
    @Scheduled(cron = "${schedule.runbatch.cron.day-statistic-location-api-counts}")
    public void statisticsLocationApiDailyTimeJob()  {
        if(verifyHost() == false){
            return;
        }
        long lastDay = com.newland.modules.tdas.utils.DateUtils.getYesterdayAsLong();
        log.info("statisticsLocationApiDailyTimeJob======== [{}] 日统计定时任务触发!", lastDay);
        TimeStatResult timeStatResult =  remoteGeoLocationApi.summaryDetailByTime(com.newland.modules.tdas.utils.DateUtils.getYesterdayStartTimestamp(),com.newland.modules.tdas.utils.DateUtils.getTodayStartTimestamp());
        if(timeStatResult == null){
            return ;
        }
        ApiLocationStatsDaily apiLocationStatsDaily = new ApiLocationStatsDaily();
        apiLocationStatsDaily.setLocationProvider(Const.LocationProvider.GOOGLE);
        apiLocationStatsDaily.setLocationType(Const.LocationType.API);
        apiLocationStatsDaily.setFailCount(timeStatResult.getFailCount());
        apiLocationStatsDaily.setSuccessCount(timeStatResult.getSuccessCount());
        apiLocationStatsDaily.setStatisticDay(lastDay);
        apiLocationStatsDaily.setCreTime(System.currentTimeMillis()/1000);
        apiLocationStatsDailyDao.insert(apiLocationStatsDaily);


    }




    /**
     * 同步数据到设备启用时间表
     */
    private void syncDeviceActivation(Long activationTime){
        for(int tableIndex = 0; tableIndex < 16; tableIndex++) {
            deviceActivationTimeDao.syncDeviceActivationTime(activationTime, tableIndex);
        }
    }

    /**
     * 将昨天设备启用时间表分批同步数据到toms-mars
     */
    private void syncActivationToTomsMars(Long activationTime){

//        Long activationTime = com.newland.modules.tdas.utils.DateUtils.getYesterdayAsLong();
        final int batchSize = 500;
        Long lastId = 0L;
        List<DeviceActivationEntity> batchData;

        do {
            batchData = deviceActivationTimeDao.selectDataByIdOffset(activationTime, lastId, batchSize);

            if (!batchData.isEmpty()) {
                List<DeviceActivationDateDto> dtoList = batchData.stream()
                        .map(entity -> {
                            DeviceActivationDateDto dto = new DeviceActivationDateDto();
                            dto.setDevSn(entity.getDevSn());
                            dto.setActivationTime(entity.getActivationTime());
                            return dto;
                        })
                        .collect(Collectors.toList());
                // 将整个批次（500条）一次性发送出去
                deviceAvtivationDateApiService.saveBatch(dtoList);

                // 更新lastId
                DeviceActivationEntity lastEntity = batchData.get(batchData.size() - 1);
                lastId = lastEntity.getDeviceActivationTimeId();

            }

        } while (batchData.size() == batchSize);
    }


    /**
     * 验证host是否正确，是否可以执行跑批
     *
     * @return
     */
    private boolean verifyHost() {
        try {
            InetAddress address = InetAddress.getLocalHost();//获取的是本地的IP地址 //PC-20140317PXKX/192.168.0.121
            String hostname = address.getHostName();
            log.warn("HOST NAME: {}", address.getHostName());
            if (!hostname.equals(hostName)) {
                log.debug(">>>>>> Skip Scheduled Task!!!!!!");
                return false;
            }
            return true;
        } catch (UnknownHostException e) {
            log.error("无法获取HOSTNAME");
            return false;
        }
    }

    /**
     * 计算上一个月的年月字符串
     * @return 格式为 "YYYYMM" 的上一个月，例如 "202602"
     */
    private String calculateLastMonth() {
        LocalDate now = LocalDate.now();
        // 获取上一个月的第一天
        LocalDate firstDayOfLastMonth = now.minusMonths(1).withDayOfMonth(1);
        return firstDayOfLastMonth.format(DateTimeFormatter.ofPattern("yyyyMM"));
    }

}
