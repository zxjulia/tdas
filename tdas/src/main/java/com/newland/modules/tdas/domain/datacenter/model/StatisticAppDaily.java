package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import java.math.BigDecimal;
import javax.persistence.*;

@Table(name = "`t_statistic_app_daily`")
@Data
public class StatisticAppDaily {
    /**
     * id
     */
    @Id
    @Column(name = "`statistic_app_daily_id`")
    private Long statisticAppDailyId;

    /**
     * 运营商
     */
    @Column(name = "`oid`")
    private String oid;

    /**
     * 机构
     */
    @Column(name = "`org_id`")
    private Long orgId;

    /**
     * 代理商
     */
    @Column(name = "`reseller_id`")
    private Long resellerId;

    /**
     * 统计日期
     */
    @Column(name = "`summary_date`")
    private String summaryDate;

    /**
     * 应用包名
     */
    @Column(name = "`app_package_name`")
    private String appPackageName;

    /**
     * 应用名称
     */
    @Column(name = "`app_name`")
    private String appName;

    /**
     * 应用版本
     */
    @Column(name = "`app_version`")
    private String appVersion;

    /**
     * 应用时长
     */
    @Column(name = "`app_usage_count`")
    private Long appUsageCount;

    /**
     * 安装次数
     */
    @Column(name = "`install_count`")
    private Long installCount;

    @Column(name = "`update_count`")
    private Long updateCount;

    /**
     * 已激活的设备数
     */
    @Column(name = "`device_active_count`")
    private Long deviceActiveCount;

    /**
     * 上送交易的设备数量
     */
    @Column(name = "`device_online_count`")
    private Long deviceOnlineCount;

    /**
     * 2G流量
     */
    @Column(name = "`traffic_2g`")
    private Long traffic2g;

    /**
     * 3G流量
     */
    @Column(name = "`traffic_3g`")
    private Long traffic3g;

    /**
     * 4G流量
     */
    @Column(name = "`traffic_4g`")
    private Long traffic4g;

    /**
     * 5G流量
     */
    @Column(name = "`traffic_5g`")
    private Long traffic5g;

    /**
     * wifi流量
     */
    @Column(name = "`traffic_wifi`")
    private Long trafficWifi;

    /**
     * lan流量
     */
    @Column(name = "`traffic_lan`")
    private Long trafficLan=0L;
    /**
     * 应用版本更新完成率
     */
    @Column(name = "`complete_update_per`")
    private BigDecimal completeUpdatePer;

   }