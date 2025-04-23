package com.newland.modules.tdas.domain.datacenter.model;


import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * 终端状态值统计对象
 */
@Table(name = "`t_statistic_dev`")
public class StatisticDev {
    /**
     * id
     */
    @Id
    @Column(name = "`statistic_dev_id`")
    @KeySql(useGeneratedKeys = true)
    private Long statisticDevId;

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
     * 商户
     */
    @Column(name = "`merchant_id`")
    private Long merchantId;

    /**
     * 代理商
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
     * 设备sn
     */
    @Column(name = "`dev_sn`")
    private String devSn;

    /**
     * 当天第一次上送刷卡次数
     */
    @Column(name = "`swip_count_first`")
    private Long swipCountFirst= 0L;

    /**
     * 当天最后一次刷卡次数
     */
    @Column(name = "`swip_count_last`")
    private Long swipCountLast= 0L;

    /**
     * 当天第一次上送挥卡次数
     */
    @Column(name = "`contactless_count_first`")
    private Long contactlessCountFirst= 0L;

    /**
     * 当天最后一次刷卡次数
     */
    @Column(name = "`contactless_count_last`")
    private Long contactlessCountLast= 0L;

    /**
     * 当天第一次上送插卡次数
     */
    @Column(name = "`contact_count_first`")
    private Long contactCountFirst= 0L;

    /**
     * 当天最后一次插卡次数
     */
    @Column(name = "`contact_count_last`")
    private Long contactCountLast = 0L;

    /**
     * 是否开机1-开机 0-关机如果当天已经开机，则不再更新为关机
     */
    @Column(name = "`online_status`")
    private Long onlineStatus=1L;

    /**
     * 当天第一次上送打印笔数
     */
    @Column(name = "`print_count_first`")
    private Long printCountFirst= 0L;

    /**
     * 当天最后一次上送打印笔数
     */
    @Column(name = "`print_count_last`")
    private Long printCountLast= 0L;

    /**
     * 打印纸长度第一次上送长度
     */
    @Column(name = "`print_meters_count_first`")
    private Long printMetersCountFirst=0L;

    /**
     * 打印纸最后一次上送长度
     */
    @Column(name = "`print_meters_count_last`")
    private Long printMetersCountLast = 0L;

    /**
     * 当天开机时长
     */
    @Column(name = "device_up_time_today")
    private Long deviceUpTimeToday= 0L;

    /**
     * 当天为止，历史累计开机时长
     */
    @Column(name = "device_up_time_history")
    private Long deviceUpTimeHistory=0L;
    /**
     * sim 卡运营商 ID
     */
    @Column(name = "sim_operator_id")
    private String simOperatorId;
    /**
     * 当天的记录代表当天所有上送信号强度的累加值
     */
    @Column(name = "sim_signal_strength")
    private Double simSignalStrength;
    /**
     * 当前信号强度的上送次数
     */
    @Column(name = "sim_signal_up_time")
    private Integer simSignalUpTime;

    /**
     * collection date  yyyymmdd
     */
    @Column(name = "`collection_date`")
    private String collectionDate;

    /**
     * 获取id
     *
     * @return statistic_dev_id - id
     */
    public Long getStatisticDevId() {
        return statisticDevId;
    }

    /**
     * 设置id
     *
     * @param statisticDevId id
     */
    public void setStatisticDevId(Long statisticDevId) {
        this.statisticDevId = statisticDevId;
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
     * 获取机构
     *
     * @return org_id - 机构
     */
    public Long getOrgId() {
        return orgId;
    }

    /**
     * 设置机构
     *
     * @param orgId 机构
     */
    public void setOrgId(Long orgId) {
        this.orgId = orgId;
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
     * 获取当天第一次上送刷卡次数
     *
     * @return swip_count_first - 当天第一次上送刷卡次数
     */
    public Long getSwipCountFirst() {
        return swipCountFirst;
    }

    /**
     * 设置当天第一次上送刷卡次数
     *
     * @param swipCountFirst 当天第一次上送刷卡次数
     */
    public void setSwipCountFirst(Long swipCountFirst) {
        this.swipCountFirst = swipCountFirst;
    }

    /**
     * 获取当天最后一次刷卡次数
     *
     * @return swip_count_last - 当天最后一次刷卡次数
     */
    public Long getSwipCountLast() {
        return swipCountLast;
    }

    /**
     * 设置当天最后一次刷卡次数
     *
     * @param swipCountLast 当天最后一次刷卡次数
     */
    public void setSwipCountLast(Long swipCountLast) {
        this.swipCountLast = swipCountLast;
    }

    /**
     * 获取当天第一次上送挥卡次数
     *
     * @return contactless_count_first - 当天第一次上送挥卡次数
     */
    public Long getContactlessCountFirst() {
        return contactlessCountFirst;
    }

    /**
     * 设置当天第一次上送挥卡次数
     *
     * @param contactlessCountFirst 当天第一次上送挥卡次数
     */
    public void setContactlessCountFirst(Long contactlessCountFirst) {
        this.contactlessCountFirst = contactlessCountFirst;
    }

    /**
     * 获取当天最后一次刷卡次数
     *
     * @return contactless_count_last - 当天最后一次刷卡次数
     */
    public Long getContactlessCountLast() {
        return contactlessCountLast;
    }

    /**
     * 设置当天最后一次刷卡次数
     *
     * @param contactlessCountLast 当天最后一次刷卡次数
     */
    public void setContactlessCountLast(Long contactlessCountLast) {
        this.contactlessCountLast = contactlessCountLast;
    }

    /**
     * 获取当天第一次上送插卡次数
     *
     * @return contact_count_first - 当天第一次上送插卡次数
     */
    public Long getContactCountFirst() {
        return contactCountFirst;
    }

    /**
     * 设置当天第一次上送插卡次数
     *
     * @param contactCountFirst 当天第一次上送插卡次数
     */
    public void setContactCountFirst(Long contactCountFirst) {
        this.contactCountFirst = contactCountFirst;
    }

    /**
     * 获取当天最后一次插卡次数
     *
     * @return contact_count_last - 当天最后一次插卡次数
     */
    public Long getContactCountLast() {
        return contactCountLast;
    }

    /**
     * 设置当天最后一次插卡次数
     *
     * @param contactCountLast 当天最后一次插卡次数
     */
    public void setContactCountLast(Long contactCountLast) {
        this.contactCountLast = contactCountLast;
    }

    /**
     * 获取是否开机1-开机 0-关机如果当天已经开机，则不再更新为关机
     *
     * @return online_status - 是否开机1-开机 0-关机如果当天已经开机，则不再更新为关机
     */
    public Long getOnlineStatus() {
        return onlineStatus;
    }

    /**
     * 设置是否开机1-开机 0-关机如果当天已经开机，则不再更新为关机
     *
     * @param onlineStatus 是否开机1-开机 0-关机如果当天已经开机，则不再更新为关机
     */
    public void setOnlineStatus(Long onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    /**
     * 获取当天第一次上送打印笔数
     *
     * @return print_count_first - 当天第一次上送打印笔数
     */
    public Long getPrintCountFirst() {
        return printCountFirst;
    }

    /**
     * 设置当天第一次上送打印笔数
     *
     * @param printCountFirst 当天第一次上送打印笔数
     */
    public void setPrintCountFirst(Long printCountFirst) {
        this.printCountFirst = printCountFirst;
    }

    /**
     * 获取当天最后一次上送打印笔数
     *
     * @return print_count_last - 当天最后一次上送打印笔数
     */
    public Long getPrintCountLast() {
        return printCountLast;
    }

    /**
     * 设置当天最后一次上送打印笔数
     *
     * @param printCountLast 当天最后一次上送打印笔数
     */
    public void setPrintCountLast(Long printCountLast) {
        this.printCountLast = printCountLast;
    }

    /**
     * 获取打印纸长度第一次上送长度
     *
     * @return print_meters_count_first - 打印纸长度第一次上送长度
     */
    public Long getPrintMetersCountFirst() {
        return printMetersCountFirst;
    }

    /**
     * 设置打印纸长度第一次上送长度
     *
     * @param printMetersCountFirst 打印纸长度第一次上送长度
     */
    public void setPrintMetersCountFirst(Long printMetersCountFirst) {
        this.printMetersCountFirst = printMetersCountFirst;
    }

    /**
     * 获取打印纸最后一次上送长度
     *
     * @return print_meters_count_last - 打印纸最后一次上送长度
     */
    public Long getPrintMetersCountLast() {
        return printMetersCountLast;
    }

    /**
     * 设置打印纸最后一次上送长度
     *
     * @param printMetersCountLast 打印纸最后一次上送长度
     */
    public void setPrintMetersCountLast(Long printMetersCountLast) {
        this.printMetersCountLast = printMetersCountLast;
    }

    /**
     * 获取collection date  yyyymmdd
     *
     * @return collection_date - collection date  yyyymmdd
     */
    public String getCollectionDate() {
        return collectionDate;
    }

    /**
     * 设置collection date  yyyymmdd
     *
     * @param collectionDate collection date  yyyymmdd
     */
    public void setCollectionDate(String collectionDate) {
        this.collectionDate = collectionDate;
    }

    public Long getDeviceUpTimeToday() {
        return deviceUpTimeToday;
    }

    public void setDeviceUpTimeToday(Long deviceUpTimeToday) {
        this.deviceUpTimeToday = deviceUpTimeToday;
    }

    public Long getDeviceUpTimeHistory() {
        return deviceUpTimeHistory;
    }

    public void setDeviceUpTimeHistory(Long deviceUpTimeHistory) {
        this.deviceUpTimeHistory = deviceUpTimeHistory;
    }

    public String getModelCode() {
        return modelCode;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getSimOperatorId() {
        return simOperatorId;
    }

    public void setSimOperatorId(String simOperatorId) {
        this.simOperatorId = simOperatorId;
    }

    public Double getSimSignalStrength() {
        return simSignalStrength;
    }

    public void setSimSignalStrength(Double simSignalStrength) {
        this.simSignalStrength = simSignalStrength;
    }

    public Integer getSimSignalUpTime() {
        return simSignalUpTime;
    }

    public void setSimSignalUpTime(Integer simSignalUpTime) {
        this.simSignalUpTime = simSignalUpTime;
    }
}
