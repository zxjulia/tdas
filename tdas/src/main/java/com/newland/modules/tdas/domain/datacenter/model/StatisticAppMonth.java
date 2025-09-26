package com.newland.modules.tdas.domain.datacenter.model;

import javax.persistence.*;

@Table(name = "`t_statistic_app_month`")
public class StatisticAppMonth {
    @Id
    @Column(name = "`statistic_app_month_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long statisticAppMonthId;

    /**
     * 统计月份
     */
    @Id
    @Column(name = "`summary_month`")
    private Long summaryMonth;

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
     * 设备类型
     */
    @Column(name = "`os`")
    private String os;

    /**
     * 设备类型
     */
    @Column(name = "`model_code`")
    private String modelCode;

    /**
     * 应用名称
     */
    @Column(name = "`app_name`")
    private String appName;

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
     * 应用版本
     */
    @Column(name = "`app_version`")
    private String appVersion;

    /**
     * 应用使用时间
     */
    @Column(name = "`app_usage`")
    private Long appUsage;

    @Column(name = "`cellular_type`")
    private String cellularType;

    /**
     * 2g流量
     */
    @Column(name = "`traffic_cellular`")
    private Long trafficCellular;

    /**
     * wifi流量
     */
    @Column(name = "`traffic_wifi`")
    private Long trafficWifi;

    /**
     * 网线流量
     */
    @Column(name = "`traffic_lan`")
    private Long trafficLan;

    /**
     * 应用安装次数
     */
    @Column(name = "`install_count`")
    private Long installCount;

    /**
     * 应用更新次数
     */
    @Column(name = "`update_count`")
    private Long updateCount;

    /**
     * @return statistic_app_month_id
     */
    public Long getStatisticAppMonthId() {
        return statisticAppMonthId;
    }

    /**
     * @param statisticAppMonthId
     */
    public void setStatisticAppMonthId(Long statisticAppMonthId) {
        this.statisticAppMonthId = statisticAppMonthId;
    }

    /**
     * 获取统计月份
     *
     * @return summary_month - 统计月份
     */
    public Long getSummaryMonth() {
        return summaryMonth;
    }

    /**
     * 设置统计月份
     *
     * @param summaryMonth 统计月份
     */
    public void setSummaryMonth(Long summaryMonth) {
        this.summaryMonth = summaryMonth;
    }

    /**
     * 获取运营商id
     *
     * @return oid - 运营商id
     */
    public String getOid() {
        return oid;
    }

    /**
     * 设置运营商id
     *
     * @param oid 运营商id
     */
    public void setOid(String oid) {
        this.oid = oid;
    }

    /**
     * 获取机构id
     *
     * @return org_id - 机构id
     */
    public Long getOrgId() {
        return orgId;
    }

    /**
     * 设置机构id
     *
     * @param orgId 机构id
     */
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    /**
     * 获取商户id
     *
     * @return merchant_id - 商户id
     */
    public Long getMerchantId() {
        return merchantId;
    }

    /**
     * 设置商户id
     *
     * @param merchantId 商户id
     */
    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    /**
     * 获取代理商id
     *
     * @return reseller_id - 代理商id
     */
    public Long getResellerId() {
        return resellerId;
    }

    /**
     * 设置代理商id
     *
     * @param resellerId 代理商id
     */
    public void setResellerId(Long resellerId) {
        this.resellerId = resellerId;
    }

    /**
     * 获取设备类型
     *
     * @return os - 设备类型
     */
    public String getOs() {
        return os;
    }

    /**
     * 设置设备类型
     *
     * @param os 设备类型
     */
    public void setOs(String os) {
        this.os = os;
    }

    /**
     * 获取设备类型
     *
     * @return model_code - 设备类型
     */
    public String getModelCode() {
        return modelCode;
    }

    /**
     * 设置设备类型
     *
     * @param modelCode 设备类型
     */
    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    /**
     * 获取应用名称
     *
     * @return app_name - 应用名称
     */
    public String getAppName() {
        return appName;
    }

    /**
     * 设置应用名称
     *
     * @param appName 应用名称
     */
    public void setAppName(String appName) {
        this.appName = appName;
    }

    /**
     * 获取device serial number
     *
     * @return dev_sn - device serial number
     */
    public String getDevSn() {
        return devSn;
    }

    /**
     * 设置device serial number
     *
     * @param devSn device serial number
     */
    public void setDevSn(String devSn) {
        this.devSn = devSn;
    }

    /**
     * 获取package name
     *
     * @return app_package_name - package name
     */
    public String getAppPackageName() {
        return appPackageName;
    }

    /**
     * 设置package name
     *
     * @param appPackageName package name
     */
    public void setAppPackageName(String appPackageName) {
        this.appPackageName = appPackageName;
    }

    /**
     * 获取应用版本
     *
     * @return app_version - 应用版本
     */
    public String getAppVersion() {
        return appVersion;
    }

    /**
     * 设置应用版本
     *
     * @param appVersion 应用版本
     */
    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    /**
     * 获取应用使用时间
     *
     * @return app_usage - 应用使用时间
     */
    public Long getAppUsage() {
        return appUsage;
    }

    /**
     * 设置应用使用时间
     *
     * @param appUsage 应用使用时间
     */
    public void setAppUsage(Long appUsage) {
        this.appUsage = appUsage;
    }

    /**
     * @return cellular_type
     */
    public String getCellularType() {
        return cellularType;
    }

    /**
     * @param cellularType
     */
    public void setCellularType(String cellularType) {
        this.cellularType = cellularType;
    }

    /**
     * 获取2g流量
     *
     * @return traffic_cellular - 2g流量
     */
    public Long getTrafficCellular() {
        return trafficCellular;
    }

    /**
     * 设置2g流量
     *
     * @param trafficCellular 2g流量
     */
    public void setTrafficCellular(Long trafficCellular) {
        this.trafficCellular = trafficCellular;
    }

    /**
     * 获取wifi流量
     *
     * @return traffic_wifi - wifi流量
     */
    public Long getTrafficWifi() {
        return trafficWifi;
    }

    /**
     * 设置wifi流量
     *
     * @param trafficWifi wifi流量
     */
    public void setTrafficWifi(Long trafficWifi) {
        this.trafficWifi = trafficWifi;
    }

    /**
     * 获取网线流量
     *
     * @return traffic_lan - 网线流量
     */
    public Long getTrafficLan() {
        return trafficLan;
    }

    /**
     * 设置网线流量
     *
     * @param trafficLan 网线流量
     */
    public void setTrafficLan(Long trafficLan) {
        this.trafficLan = trafficLan;
    }

    /**
     * 获取应用安装次数
     *
     * @return install_count - 应用安装次数
     */
    public Long getInstallCount() {
        return installCount;
    }

    /**
     * 设置应用安装次数
     *
     * @param installCount 应用安装次数
     */
    public void setInstallCount(Long installCount) {
        this.installCount = installCount;
    }

    /**
     * 获取应用更新次数
     *
     * @return update_count - 应用更新次数
     */
    public Long getUpdateCount() {
        return updateCount;
    }

    /**
     * 设置应用更新次数
     *
     * @param updateCount 应用更新次数
     */
    public void setUpdateCount(Long updateCount) {
        this.updateCount = updateCount;
    }
}