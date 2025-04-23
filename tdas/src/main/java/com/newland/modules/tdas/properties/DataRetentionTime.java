package com.newland.modules.tdas.properties;

import lombok.Data;

@Data
public class DataRetentionTime {
    // t_statistic_dev 表数据保留时间，单位：天
    private Integer statisticDev;
    // t_statistic_app 表数据保留时间，单位：天
    private Integer statisticApp;
    // t_statistic_dev_daily 表数据保留时间，单位：天
    private Integer statisticDevDaily;
    // t_statistic_dev_month 表数据保留时间，单位：月
    private Integer statisticDevMonth;

    public DataRetentionTime(){}

    public DataRetentionTime(Integer statisticDev, Integer statisticApp, Integer statisticDevDaily, Integer statisticDevMonth) {
        this.statisticDev = statisticDev;
        this.statisticApp = statisticApp;
        this.statisticDevDaily = statisticDevDaily;
        this.statisticDevMonth = statisticDevMonth;
    }
}
