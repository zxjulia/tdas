package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.*;

@Table(name = "`t_statistic_operator_daily`")
@Data
public class StatisticOperatorDaily {
    /**
     * 运营商日统计表
     */
    @Id
    @Column(name = "`statistic_operator_daily_id`")
    private Long statisticOperatorDailyId;

    /**
     * 运营商
     */
    @Column(name = "`oid`")
    private String oid;

    /**
     * 机构号
     */
    @Column(name = "`org_id`")
    private Long orgId;

    /**
     * 代理商
     */
    @Column(name = "`reseller_id`")
    private Long resellerId;

    /**
     * 日期
     */
    @Column(name = "`summary_date`")
    private String summaryDate;

    /**
     * operating system
     * 操作系统
     */
    @Column(name = "`os`")
    private String os;
    /**
     * Device model
     * 设备型号
     */
    @Column(name = "`model_code`")
    private String modelCode;

    /**
     * 当天激活数
     */
    @Column(name = "`device_active_count`")
    private Long deviceActiveCount = 0L;

    /**
     * 撤机数
     */
    @Column(name = "`device_recovery_count`")
    private Long deviceRecoveryCount = 0L;

    /**
     * 返修数
     */
    @Column(name = "`device_repair_count`")
    private Long deviceRepairCount = 0L;

    /**
     * 设备使用时长
     */
    @Column(name = "`device_usage_count`")
    private Long deviceUsageCount = 0L;

    /**
     * 设备开机数
     */
    @Column(name = "`device_online_count`")
    private Long deviceOnlineCount = 0L;

    /**
     * 当前激活数
     */
    @Column(name = "`device_active_count_accumulative`")
    private Long deviceActiveCountAccumulative = 0L;

    /**
     * 当前库存数
     */
    @Column(name = "`device_inventory_count`")
    private Long deviceInventoryCount = 0L;

    /**
     * 当天报废数
     */
    @Column(name = "`device_scrapped_count`")
    private Long deviceScrappedCount = 0L;

    /**
     * 当前报废数
     */
    @Column(name = "`device_scrapped_count_current`")
    private Long getDeviceScrappedCountCurrent = 0L;

    /**
     * 刷卡次数
     */
    @Column(name = "`swip_count`")
    private Long swipCount = 0L;

    /**
     * 插卡次数
     */
    @Column(name = "`contact_count`")
    private Long contactCount = 0L;

    /**
     * 挥卡次数
     */
    @Column(name = "`contactless_count`")
    private Long contactlessCount = 0L;


    /**
     * 打印笔数
     */
    @Column(name = "`print_count`")
    private Long printCount = 0L;

    /**
     * 打印纸长度
     */
    @Column(name = "`print_meters_count`")
    private Long printMetersCount = 0L;


    /**
     * 2G流量
     */
    @Column(name = "`traffic_2g`")
    private Long traffic2g = 0L;

    /**
     * 3G流量
     */
    @Column(name = "`traffic_3g`")
    private Long traffic3g = 0L;

    /**
     * 4G流量
     */
    @Column(name = "`traffic_4g`")
    private Long traffic4g = 0L;

    /**
     * 5G流量
     */
    @Column(name = "`traffic_5g`")
    private Long traffic5g = 0L;

    /**
     * wifi流量
     */
    @Column(name = "`traffic_wifi`")
    private Long trafficWifi = 0L;

    /**
     * lan流量
     */
    @Column(name = "`traffic_lan`")
    private Long trafficLan=0L;

    /**
     * 设备数量
     */
    @Column(name = "`device_count`")
    private Long deviceCount = 0L;

}