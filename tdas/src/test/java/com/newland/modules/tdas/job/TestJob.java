package com.newland.modules.tdas.job;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppMonthDao;
import lombok.extern.slf4j.Slf4j;
import org.fty.web.base.util.DateUtils;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author zengxx
 * @create 2025/10/23
 * @description
 */

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
public class TestJob {

    @Autowired
    StatisticAppMonthDao statisticAppMonthDao;
    @Test
    public void test(){
        log.info("Check t_statistic_app_month partition of " + Const.DB_NAME);
        // 当前库中 t_battery_info_detail 的所有分区
        List<String> partitionList = statisticAppMonthDao.getAllPartition(Const.DB_NAME);
        long now = Instant.now().getEpochSecond();
        // 需要删除的分区名称, 需要删除当前月份往前推13个月的对应的分区名称，
        int monthDelta = -1;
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
}
