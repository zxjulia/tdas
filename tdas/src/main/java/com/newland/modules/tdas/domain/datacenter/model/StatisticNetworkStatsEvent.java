package com.newland.modules.tdas.domain.datacenter.model;

import javax.persistence.*;

@Table(name = "`t_statistic_network_stats_event`")
public class StatisticNetworkStatsEvent {
    /**
     * 主键
     */
    @Id
    @Column(name = "`statistic_network_stats_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long statisticNetworkStatsId;

    @Column(name = "`oid`")
    private String oid;

    /**
     * 设备IMEI
     */
    @Column(name = "`imei`")
    private String imei;

    /**
     * 产品型号
     */
    @Column(name = "`device_model`")
    private String deviceModel;

    /**
     * 模组厂家
     */
    @Column(name = "`module_manufacturer`")
    private String moduleManufacturer;

    /**
     * 模组型号
     */
    @Column(name = "`module_model`")
    private String moduleModel;

    /**
     * 第几年
     */
    @Column(name = "`year_num`")
    private Integer yearNum;

    /**
     * 年周
     */
    @Column(name = "`year_week`")
    private Integer yearWeek;

    /**
     * 第几周
     */
    @Column(name = "`week_num`")
    private Integer weekNum;

    /**
     * 事件类型
     */
    @Column(name = "`event_type`")
    private String eventType;

    @Column(name = "`apn_name`")
    private String apnName;

    @Column(name = "`cause`")
    private Integer cause;

    /**
     * 事件发生次数
     */
    @Column(name = "`event_count`")
    private Long eventCount;

    /**
     * 终端数量
     */
    @Column(name = "`terminal_count`")
    private Long terminalCount;

    /**
     * 创建时间
     */
    @Column(name = "`cre_time`")
    private Long creTime;

    /**
     * 更新时间
     */
    @Column(name = "`upd_time`")
    private Long updTime;

    /**
     * 获取主键
     *
     * @return statistic_network_stats_id - 主键
     */
    public Long getStatisticNetworkStatsId() {
        return statisticNetworkStatsId;
    }

    /**
     * 设置主键
     *
     * @param statisticNetworkStatsId 主键
     */
    public void setStatisticNetworkStatsId(Long statisticNetworkStatsId) {
        this.statisticNetworkStatsId = statisticNetworkStatsId;
    }

    /**
     * @return oid
     */
    public String getOid() {
        return oid;
    }

    /**
     * @param oid
     */
    public void setOid(String oid) {
        this.oid = oid;
    }

    /**
     * 获取设备IMEI
     *
     * @return imei - 设备IMEI
     */
    public String getImei() {
        return imei;
    }

    /**
     * 设置设备IMEI
     *
     * @param imei 设备IMEI
     */
    public void setImei(String imei) {
        this.imei = imei;
    }

    /**
     * 获取产品型号
     *
     * @return device_model - 产品型号
     */
    public String getDeviceModel() {
        return deviceModel;
    }

    /**
     * 设置产品型号
     *
     * @param deviceModel 产品型号
     */
    public void setDeviceModel(String deviceModel) {
        this.deviceModel = deviceModel;
    }

    /**
     * 获取模组厂家
     *
     * @return module_manufacturer - 模组厂家
     */
    public String getModuleManufacturer() {
        return moduleManufacturer;
    }

    /**
     * 设置模组厂家
     *
     * @param moduleManufacturer 模组厂家
     */
    public void setModuleManufacturer(String moduleManufacturer) {
        this.moduleManufacturer = moduleManufacturer;
    }

    /**
     * 获取模组型号
     *
     * @return module_model - 模组型号
     */
    public String getModuleModel() {
        return moduleModel;
    }

    /**
     * 设置模组型号
     *
     * @param moduleModel 模组型号
     */
    public void setModuleModel(String moduleModel) {
        this.moduleModel = moduleModel;
    }

    /**
     * 获取第几年
     *
     * @return year_num - 第几年
     */
    public Integer getYearNum() {
        return yearNum;
    }

    /**
     * 设置第几年
     *
     * @param yearNum 第几年
     */
    public void setYearNum(Integer yearNum) {
        this.yearNum = yearNum;
    }

    /**
     * 获取年周
     *
     * @return year_week - 年周
     */
    public Integer getYearWeek() {
        return yearWeek;
    }

    /**
     * 设置年周
     *
     * @param yearWeek 年周
     */
    public void setYearWeek(Integer yearWeek) {
        this.yearWeek = yearWeek;
    }

    /**
     * 获取第几周
     *
     * @return week_num - 第几周
     */
    public Integer getWeekNum() {
        return weekNum;
    }

    /**
     * 设置第几周
     *
     * @param weekNum 第几周
     */
    public void setWeekNum(Integer weekNum) {
        this.weekNum = weekNum;
    }

    /**
     * 获取事件类型
     *
     * @return event_type - 事件类型
     */
    public String getEventType() {
        return eventType;
    }

    /**
     * 设置事件类型
     *
     * @param eventType 事件类型
     */
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    /**
     * @return apn_name
     */
    public String getApnName() {
        return apnName;
    }

    /**
     * @param apnName
     */
    public void setApnName(String apnName) {
        this.apnName = apnName;
    }

    /**
     * @return cause
     */
    public Integer getCause() {
        return cause;
    }

    /**
     * @param cause
     */
    public void setCause(Integer cause) {
        this.cause = cause;
    }

    /**
     * 获取事件发生次数
     *
     * @return event_count - 事件发生次数
     */
    public Long getEventCount() {
        return eventCount;
    }

    /**
     * 设置事件发生次数
     *
     * @param eventCount 事件发生次数
     */
    public void setEventCount(Long eventCount) {
        this.eventCount = eventCount;
    }

    /**
     * 获取终端数量
     *
     * @return terminal_count - 终端数量
     */
    public Long getTerminalCount() {
        return terminalCount;
    }

    /**
     * 设置终端数量
     *
     * @param terminalCount 终端数量
     */
    public void setTerminalCount(Long terminalCount) {
        this.terminalCount = terminalCount;
    }

    /**
     * 获取创建时间
     *
     * @return cre_time - 创建时间
     */
    public Long getCreTime() {
        return creTime;
    }

    /**
     * 设置创建时间
     *
     * @param creTime 创建时间
     */
    public void setCreTime(Long creTime) {
        this.creTime = creTime;
    }

    /**
     * 获取更新时间
     *
     * @return upd_time - 更新时间
     */
    public Long getUpdTime() {
        return updTime;
    }

    /**
     * 设置更新时间
     *
     * @param updTime 更新时间
     */
    public void setUpdTime(Long updTime) {
        this.updTime = updTime;
    }
}