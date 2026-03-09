package com.newland.modules.tdas.domain.datacollection.model;

import lombok.Data;

import javax.persistence.*;

@Data
@Table(name = "`t_device_network_stats_event`")
public class DeviceNetworkStatsEvent {
    @Id
    @Column(name = "`device_network_stats_event_id`")
    private Long deviceNetworkStatsEventId;

    /**
     * 年周
     */
    @Id
    @Column(name = "`year_week`")
    private Integer yearWeek;

    /**
     * 运营商oid
     */
    @Column(name = "`oid`")
    private String oid;

    /**
     * 设备SN
     */
    @Column(name = "`dev_sn`")
    private String devSn;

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
     * 第几周
     */
    @Column(name = "`week_num`")
    private Integer weekNum;

    /**
     * 事件类型
     */
    @Column(name = "`event_type`")
    private String eventType;

    /**
     * APN名称
     */
    @Column(name = "`apn_name`")
    private String apnName;

    /**
     * 被拒绝原因
     */
    @Column(name = "`cause`")
    private Integer cause;

    /**
     * 发生次数
     */
    @Column(name = "`count_num`")
    private Long countNum;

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
     * 基带版本号
     */
    @Column(name = "`baseband`")
    private String baseband;


}