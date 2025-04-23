package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

@Table(name = "`t_statistic_app`")
@Data
public class StatisticApp {
    @Id
    @Column(name = "`statistic_app_id`")
    private Long statisticAppId;

    /**
     * 运营商id
     */
    @Column(name = "`oid`")
    private String oid;

    /**
     * 机构id
     */
    @Column(name = "`org_id`")
    private Long orgId;

    /**
     * 商户id
     */
    @Column(name = "`merchant_id`")
    private Long merchantId;

    /**
     * 代理商id
     */
    @Column(name = "`reseller_id`")
    private Long resellerId;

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
     * device serial number
     */
    @Column(name = "`dev_sn`")
    private String devSn;

    /**
     * package name
     */
    @Column(name = "`app_package_name`")
    private String appPackageName;

    /**
     * app name
     */
    @Column(name="`app_name`")
    private String appName="";
    /**
     * 应用版本
     */
    @Column(name = "`app_version`")
    private String appVersion = "0";

    /**
     * 开始应用使用时间
     */
    @Column(name = "`app_usage_first`")
    private Long appUsageFirst=0L;

    /**
     * 结束应用使用时间
     */
    @Column(name = "`app_usage_last`")
    private Long appUsageLast=0L;


    /**
     * 应用版本
     */
    @Column(name = "`cellular_type`")
    private String cellularType;



    /**
     * 2g流量
     */
    @Column(name = "`traffic_cellular_first`")
    private Long trafficCellularFirst=0L;

    /**
     * 3g流量
     */
    @Column(name = "`traffic_cellular_last`")
    private Long trafficCellularLast=0L;

    /**
     * 4g流量
     */
    @Column(name = "`traffic_wifi_first`")
    private Long trafficWifiFirst=0L;

    /**
     * 5g流量
     */
    @Column(name = "`traffic_wifi_last`")
    private Long trafficWifiLast=0L;

    /**
     * wifi流量
     */
    @Column(name = "`traffic_lan_first`")
    private Long trafficLanFirst=0L;
    /**
     * lan流量
     */
    @Column(name = "`traffic_lan_last`")
    private Long trafficLanLast=0L;

    /**
     * 应用安装次数
     */
    @Column(name = "`install_count`")
    private Long installCount=0L;

    /**
     * 应用更新次数
     */
    @Column(name = "`update_count`")
    private Long updateCount=0L;


    /**
     * 收集日期
     */
    @Column(name = "`collection_date`")
    private String collectionDate;

}