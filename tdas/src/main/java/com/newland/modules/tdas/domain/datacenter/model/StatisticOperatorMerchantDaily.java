package com.newland.modules.tdas.domain.datacenter.model;

import javax.persistence.*;

@Table(name = "`t_statistic_operator_merchant_daily`")
public class StatisticOperatorMerchantDaily {
    /**
     * 运营商商户日统计表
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
     * 活跃商户数
     */
    @Column(name = "`merchant_active_count`")
    private Long merchantActiveCount;

    /**
     * 新增商户数
     */
    @Column(name = "`new_merchant_count`")
    private Long newMerchantCount;

    /**
     * 获取运营商商户日统计表
     *
     * @return statistic_operator_daily_id - 运营商商户日统计表
     */
    public Long getStatisticOperatorDailyId() {
        return statisticOperatorDailyId;
    }

    /**
     * 设置运营商商户日统计表
     *
     * @param statisticOperatorDailyId 运营商商户日统计表
     */
    public void setStatisticOperatorDailyId(Long statisticOperatorDailyId) {
        this.statisticOperatorDailyId = statisticOperatorDailyId;
    }

    /**
     * 获取运营商
     *
     * @return oid - 运营商
     */
    public String getOid() {
        return oid;
    }

    /**
     * 设置运营商
     *
     * @param oid 运营商
     */
    public void setOid(String oid) {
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
     * 获取日期
     *
     * @return summary_date - 日期
     */
    public String getSummaryDate() {
        return summaryDate;
    }

    /**
     * 设置日期
     *
     * @param summaryDate 日期
     */
    public void setSummaryDate(String summaryDate) {
        this.summaryDate = summaryDate;
    }

    /**
     * 获取活跃商户数
     *
     * @return merchant_active_count - 活跃商户数
     */
    public Long getMerchantActiveCount() {
        return merchantActiveCount;
    }

    /**
     * 设置活跃商户数
     *
     * @param merchantActiveCount 活跃商户数
     */
    public void setMerchantActiveCount(Long merchantActiveCount) {
        this.merchantActiveCount = merchantActiveCount;
    }

    /**
     * 获取新增商户数
     *
     * @return new_merchant_count - 新增商户数
     */
    public Long getNewMerchantCount() {
        return newMerchantCount;
    }

    /**
     * 设置新增商户数
     *
     * @param newMerchantCount 新增商户数
     */
    public void setNewMerchantCount(Long newMerchantCount) {
        this.newMerchantCount = newMerchantCount;
    }
}