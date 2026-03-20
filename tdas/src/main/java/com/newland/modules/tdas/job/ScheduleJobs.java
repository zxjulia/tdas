package com.newland.modules.tdas.job;

import com.google.gson.Gson;
import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.authorizationapi.common.NlPageInfo;
import com.newland.modules.authorizationapi.entity.OperatorEntity;
import com.newland.modules.authorizationapi.entity.OrganizationEntity;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceStaisticsOsVo;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceStatisticsVo;
import com.newland.modules.managementapi.domain.device.dto.DeviceActivationDateDto;
import com.newland.modules.tdas.domain.datacenter.dao.*;
import com.newland.modules.tdas.domain.datacenter.model.StatisticNetworkStats;
import com.newland.modules.tdas.domain.datacenter.model.StatisticOperatorDaily;
import com.newland.modules.tdas.domain.datacenter.model.StatisticOperatorMerchantDaily;
import com.newland.modules.tdas.domain.datacenter.service.StatisticOrganizationHourService;
import com.newland.modules.tdas.domain.datacollection.dao.DeviceActivationTimeDao;
import com.newland.modules.tdas.domain.datacollection.entity.DeviceActivationEntity;
import com.newland.modules.tdas.feign.authorization.RemoteOrganizationApiService;
import com.newland.modules.tdas.feign.authorization.RemoteOperatorApiService;
import com.newland.modules.tdas.feign.statistic.RemoteEstateDeviceStatisticApi;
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
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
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

//        for(int i=0; i<16;i++){
//            int tableHash = i;
//            try {
//                //汇总设备应用月统计数据
//                statisticAppMonthDao.batchInsert(collectionDate, collectionDate.substring(0, 6), tableHash);
//                statisticAppMonthDao.batchUpdate(collectionDate, collectionDate.substring(0, 6), tableHash);
//            }catch (Exception e){
//                log.info("汇总设备应用月统计数据失败,表:{},日期:{}", tableHash, collectionDate);
//                log.info(e.getMessage());
//            }
//
//        }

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
     * 同步数据到设备启用时间表
     */
    private void syncDeviceActivation(Long activationTime){
        List<Integer> tableIndexes = Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15);
        deviceActivationTimeDao.syncDeviceActivationTime(activationTime,tableIndexes);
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
