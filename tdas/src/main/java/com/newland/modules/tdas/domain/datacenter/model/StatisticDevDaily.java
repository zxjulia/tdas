package com.newland.modules.tdas.domain.datacenter.model;

import javax.persistence.*;

@Table(name = "`t_statistic_dev_daily`")
public class StatisticDevDaily {
    @Id
    @Column(name = "`statistic_dev_daily_id`")
    private Long statisticDevDailyId;

    /**
     * 运营商
     */
    @Column(name = "`oid`")
    private Long oid;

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
     * 商户
     */
    @Column(name = "`merchant_id`")
    private Long merchantId;

    /**
     * 统计日期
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
     * 设备sn
     */
    @Column(name = "`dev_sn`")
    private String devSn;

    /**
     * 设备使用时长
     */
    @Column(name = "`device_usage_count`")
    private Long deviceUsageCount;

    /**
     * 刷卡次数
     */
    @Column(name = "`swip_count`")
    private Long swipCount;

    /**
     * 插卡次数
     */
    @Column(name = "`contact_count`")
    private Long contactCount;

    /**
     * 挥卡次数
     */
    @Column(name = "`contactless_count`")
    private Long contactlessCount;

    /**
     * 打印笔数
     */
    @Column(name = "`print_count`")
    private Long printCount;

    /**
     * 打印纸长度
     */
    @Column(name = "`print_meters_count`")
    private Long printMetersCount;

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
     * @return statistic_dev_daily_id
     */
    public Long getStatisticDevDailyId() {
        return statisticDevDailyId;
    }

    /**
     * @param statisticDevDailyId
     */
    public void setStatisticDevDailyId(Long statisticDevDailyId) {
        this.statisticDevDailyId = statisticDevDailyId;
    }

    /**
     * 获取运营商
     *
     * @return oid - 运营商
     */
    public Long getOid() {
        return oid;
    }

    /**
     * 设置运营商
     *
     * @param oid 运营商
     */
    public void setOid(Long oid) {
        this.oid = oid;
    }

    /**
     * 获取机构号
     *
     * @return org_id - 机构号
     */
    public Long getOrgId() {
        return orgId;
    }

    /**
     * 设置机构号
     *
     * @param orgId 机构号
     */
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }

    /**
     * 获取代理商
     *
     * @return reseller_id - 代理商
     */
    public Long getResellerId() {
        return resellerId;
    }

    /**
     * 设置代理商
     *
     * @param resellerId 代理商
     */
    public void setResellerId(Long resellerId) {
        this.resellerId = resellerId;
    }

    /**
     * 获取商户
     *
     * @return merchant_id - 商户
     */
    public Long getMerchantId() {
        return merchantId;
    }

    /**
     * 设置商户
     *
     * @param merchantId 商户
     */
    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    /**
     * 获取统计日期
     *
     * @return summary_date - 统计日期
     */
    public String getSummaryDate() {
        return summaryDate;
    }

    /**
     * 设置统计日期
     *
     * @param summaryDate 统计日期
     */
    public void setSummaryDate(String summaryDate) {
        this.summaryDate = summaryDate;
    }

    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    /**
     * 获取设备sn
     *
     * @return dev_sn - 设备sn
     */
    public String getDevSn() {
        return devSn;
    }

    /**
     * 设置设备sn
     *
     * @param devSn 设备sn
     */
    public void setDevSn(String devSn) {
        this.devSn = devSn;
    }

    /**
     * 获取设备使用时长
     *
     * @return device_usage_count - 设备使用时长
     */
    public Long getDeviceUsageCount() {
        return deviceUsageCount;
    }

    /**
     * 设置设备使用时长
     *
     * @param deviceUsageCount 设备使用时长
     */
    public void setDeviceUsageCount(Long deviceUsageCount) {
        this.deviceUsageCount = deviceUsageCount;
    }

    /**
     * 获取刷卡次数
     *
     * @return swip_count - 刷卡次数
     */
    public Long getSwipCount() {
        return swipCount;
    }

    /**
     * 设置刷卡次数
     *
     * @param swipCount 刷卡次数
     */
    public void setSwipCount(Long swipCount) {
        this.swipCount = swipCount;
    }

    /**
     * 获取插卡次数
     *
     * @return contact_count - 插卡次数
     */
    public Long getContactCount() {
        return contactCount;
    }

    /**
     * 设置插卡次数
     *
     * @param contactCount 插卡次数
     */
    public void setContactCount(Long contactCount) {
        this.contactCount = contactCount;
    }

    /**
     * 获取挥卡次数
     *
     * @return contactless_count - 挥卡次数
     */
    public Long getContactlessCount() {
        return contactlessCount;
    }

    /**
     * 设置挥卡次数
     *
     * @param contactlessCount 挥卡次数
     */
    public void setContactlessCount(Long contactlessCount) {
        this.contactlessCount = contactlessCount;
    }

    /**
     * 获取打印笔数
     *
     * @return print_count - 打印笔数
     */
    public Long getPrintCount() {
        return printCount;
    }

    /**
     * 设置打印笔数
     *
     * @param printCount 打印笔数
     */
    public void setPrintCount(Long printCount) {
        this.printCount = printCount;
    }

    /**
     * 获取打印纸长度
     *
     * @return print_meters_count - 打印纸长度
     */
    public Long getPrintMetersCount() {
        return printMetersCount;
    }

    /**
     * 设置打印纸长度
     *
     * @param printMetersCount 打印纸长度
     */
    public void setPrintMetersCount(Long printMetersCount) {
        this.printMetersCount = printMetersCount;
    }

    /**
     * 获取2G流量
     *
     * @return traffic_2g - 2G流量
     */
    public Long getTraffic2g() {
        return traffic2g;
    }

    /**
     * 设置2G流量
     *
     * @param traffic2g 2G流量
     */
    public void setTraffic2g(Long traffic2g) {
        this.traffic2g = traffic2g;
    }

    /**
     * 获取3G流量
     *
     * @return traffic_3g - 3G流量
     */
    public Long getTraffic3g() {
        return traffic3g;
    }

    /**
     * 设置3G流量
     *
     * @param traffic3g 3G流量
     */
    public void setTraffic3g(Long traffic3g) {
        this.traffic3g = traffic3g;
    }

    /**
     * 获取4G流量
     *
     * @return traffic_4g - 4G流量
     */
    public Long getTraffic4g() {
        return traffic4g;
    }

    /**
     * 设置4G流量
     *
     * @param traffic4g 4G流量
     */
    public void setTraffic4g(Long traffic4g) {
        this.traffic4g = traffic4g;
    }

    /**
     * 获取5G流量
     *
     * @return traffic_5g - 5G流量
     */
    public Long getTraffic5g() {
        return traffic5g;
    }

    /**
     * 设置5G流量
     *
     * @param traffic5g 5G流量
     */
    public void setTraffic5g(Long traffic5g) {
        this.traffic5g = traffic5g;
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

    public String getModelCode() {
        return modelCode;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public Long getTrafficLan() {
        return trafficLan;
    }

    public void setTrafficLan(Long trafficLan) {
        this.trafficLan = trafficLan;
    }
}