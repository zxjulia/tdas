package com.newland.modules.tdas.job;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.*;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;
import com.newland.modules.tdas.domain.datacenter.service.StatisticOrganizationHourService;

import com.newland.modules.tdas.properties.TdasProperties;
import lombok.extern.slf4j.Slf4j;
import org.apache.tomcat.jni.Local;
import org.fty.web.base.util.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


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
public class ScheduleClearTableJobs {


    @Value("${schedule.runbatch.cron.host-name}")
    private String hostName;

    @Autowired
    private StatisticDevDao statisticDevDao;

	@Autowired
	private StatisticAppDao statisticAppDao;
	@Autowired
	private StatisticDevDailyDao statisticDevDailyDao;
	@Autowired
	private StatisticDevMonthDao statisticDevMonthDao;

  @Autowired
  private StatisticAppMonthDao statisticAppMonthDao;
    @Autowired
    private DeviceOnlineHourDetailService deviceOnlineHourDetailService;
    @Autowired
    private StatisticOrganizationHourService statisticOrganizationHourService;
	@Autowired
	private DeviceOnlineHourDetailDao deviceOnlineHourDetailDao;
//	@Autowired
//	private StatisticOperatorDailyDao statisticOperatorDailyDao;
    @Autowired
    private TdasProperties tdasProperties;

    @Scheduled(cron = "${schedule.runbatch.cron.clear-table-statistical}")
    public void dayStatisticalJob() {
        if (verifyHost() == false) {
            return;
        }
        // 清理 t_statistic_dev 和 t_statistic_app 表
        try{
            this.clearStatisticDev();
            this.clearStatisticApp();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        // 清理 t_statistic_organization_hour 表
        try{
            this.clearStatisticOrgHour();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        try{
            clearStatisticDevDaily();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        try{
            clearStatisticDevMonth();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }

	@Scheduled(cron = "${schedule.runbatch.cron.hour-clear-table-statistical}")
	public void cleanDeviceOnlineHourDetail(){
		if(verifyHost() == false){
			return;
		}
		log.info("Clear online detail,start.");
		LocalDateTime timeAgo = LocalDateTime.now().minusHours(tdasProperties.getOnlineHourDetailRetainHour());
		Long dayTimestamp = Timestamp.valueOf(timeAgo).getTime() / 1000;
		log.info("Clear online detail data before timestamp: " + dayTimestamp);
		for(int i  = 0;i < 16;i++) {
			Long detailId = deviceOnlineHourDetailDao.getMaxIdByTime(i, dayTimestamp);
			if(detailId != null) {
                deviceOnlineHourDetailDao.deleteDataBeforeId(i, detailId);
            }
		}
		log.info("Clear online detail,end.");
	}
    private void clearStatisticOrgHour(){
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nowBefore30Days =  now.minusDays(30);
        // dataStr 2023051500
        String summaryHour = nowBefore30Days.format(DateTimeFormatter.ofPattern("yyyyMMdd")) + "00";
        log.info("Clear statistic org data before " + summaryHour);
        statisticOrganizationHourService.deleteBeforeSummaryHour(summaryHour);
    }


    /**
     * 删除 t_statistic_dev_daily 200天前的数据
     */
    private void clearStatisticDevDaily() {
        int daysDelta = -tdasProperties.getDataRetentionTime().getStatisticDevDaily();
        LocalDateTime daysAgo = DateUtils.daysDelta(daysDelta);
        String collectionDate = DateUtils.format(daysAgo, "yyyyMMdd");
        log.info("Clear t_statistic_dev_daily, data before " + collectionDate);
        List<String> summaryDateList = com.newland.modules.tdas.utils.DateUtils.dayslist(collectionDate,tdasProperties.getDateRange());
        for (int i = 0; i < 16; i++) {
            statisticDevDailyDao.deleteByDay(summaryDateList,i);
        }
    }
    private void clearStatisticDev() {
        LocalDateTime dateTime = DateUtils.wholeDay();
        log.info("clearTable======== [{}]定时清除表数据任务触发!", dateTime);
        LocalDateTime yesterday = DateUtils.daysDelta(-tdasProperties.getDataRetentionTime().getStatisticDev());
        String collectionDate = DateUtils.format(yesterday, "yyyyMMdd");
        List<String> summaryDateList = com.newland.modules.tdas.utils.DateUtils.dayslist(collectionDate,tdasProperties.getDateRange());

        for (int i = 0; i < 16; i++) {
            int tableHash = i;
            statisticDevDao.deleteByDay(tableHash, summaryDateList);
        }
    }

    private void clearStatisticApp() {
        LocalDateTime dateTime = DateUtils.wholeDay();
        log.info("clearTable======== [{}]定时清除表数据任务触发!", dateTime);
        LocalDateTime yesterday = DateUtils.daysDelta(-tdasProperties.getDataRetentionTime().getStatisticApp());
        String collectionDate = DateUtils.format(yesterday, "yyyyMMdd");
        List<String> summaryDateList = com.newland.modules.tdas.utils.DateUtils.dayslist(collectionDate,tdasProperties.getDateRange());

        for (int i = 0; i < 16; i++) {
            int tableHash = i;
            statisticAppDao.deleteByDay(tableHash, summaryDateList);
        }
    }



//		log.info("Clear t_statistic_operator_daily, data before " + todayBefore200Day);
//		String summaryDate = DateUtils.format(todayBefore200Day,"yyyyMMdd");
//		statisticOperatorDailyDao.deleteBySummaryDate(summaryDate);
//	}
    /**
     * 删除 t_statistic_operator_daily 200天前的数据
     */
//	private void clearStatisticOperatorMerchantDaily(){
//		LocalDateTime todayBefore200Day = DateUtils.daysDelta(-200);
//		String summaryDate = DateUtils.format(todayBefore200Day,"yyyyMMdd");
//		log.info("Clear t_statistic_operator_daily, data before " + todayBefore200Day);
//		statisticOperatorDailyDao.deleteBySummaryDate(summaryDate);
//	}

    /**
     * 删除 t_statistic_dev_month 7 个月前的数据
     */
    private void clearStatisticDevMonth() {
        int monthDelta = -tdasProperties.getDataRetentionTime().getStatisticDevMonth();
        LocalDateTime lastYear = DateUtils.monthsDelta(monthDelta);
        String lastYearMonth = DateUtils.format(lastYear, "yyyyMM");
        log.info("Clear t_statistic_dev_month, summary_month before " + lastYearMonth);
        statisticDevMonthDao.deleteByMonth(lastYearMonth);
        createStatisticAppMonthPartition();
    }

    private void createStatisticAppMonthPartition(){
        log.info("Check t_statistic_app_month partition of " + Const.DB_NAME);
        // 当前库中 t_battery_info_detail 的所有分区
        List<String> partitionList = statisticAppMonthDao.getAllPartition(Const.DB_NAME);
        long now = Instant.now().getEpochSecond();
        // 需要删除的分区名称, 需要删除当前月份往前推13个月的对应的分区名称，
        int monthDelta = - tdasProperties.getDataRetentionTime().getStatisticDevMonth();
        LocalDateTime lastYear = DateUtils.monthsDelta(monthDelta);
        String lastYearMonth = DateUtils.format(lastYear, "yyyyMM");
        String yearAgoPartition = Const.PARTITION_NAME_PREFIX + lastYearMonth;
        if(partitionList.contains(yearAgoPartition)) {
            log.info("Delete t_statistic_app_month partition: " + yearAgoPartition);
            statisticAppMonthDao.deletePartition(yearAgoPartition);
        }
        // 需要创建的分区名称,当前月的分区名称和下一个月的分区的名称
        LocalDateTime nextMonth = DateUtils.monthsDelta(2);
        String nextMonthStr =  DateUtils.format(nextMonth, "yyyyMM");
        String nextMonthPartition = Const.PARTITION_NAME_PREFIX + nextMonthStr;
        Long nextMonthNum = Long.valueOf(nextMonthStr);
        if(!partitionList.contains(nextMonthPartition)) {
            log.info("Create t_statistic_app_month partition: " + nextMonthPartition);
            statisticAppMonthDao.createPartition(nextMonthPartition, nextMonthNum);
        }
        LocalDateTime curentMonthTime = DateUtils.monthsDelta(1);
        String currentMonth = DateUtils.format(curentMonthTime,"yyyyMM");
        String currentMonthPartition = Const.PARTITION_NAME_PREFIX + currentMonth;

        Long currentMonthNum = Long.valueOf(currentMonth);
        if(!partitionList.contains(currentMonthPartition)) {
            log.info("Create t_statistic_app_month partition: " + currentMonthPartition);
            statisticAppMonthDao.createPartition(currentMonthPartition, currentMonthNum);
        }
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
}
