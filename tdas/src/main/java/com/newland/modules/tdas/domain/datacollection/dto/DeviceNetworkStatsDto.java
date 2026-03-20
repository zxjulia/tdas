package com.newland.modules.tdas.domain.datacollection.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import javax.persistence.*;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeviceNetworkStatsDto {


    /**
     * 年周
     */
    private Long yearWeek;

    /**
     * 设备SN
     */
    private String sn;

    /**
     * 设备IMEI
     */
    private String imei;

    /**
     * 产品型号
     */
    private String model;

    /**
     * 模组厂家
     */
    private String moduleManufacturer;

    /**
     * 模组型号
     */
    private String moduleModel;

    /**
     * 第几年
     */
    private Integer yearNum;

    /**
     * 第几周
     */
    private Integer weekNum;

    /**
     * 基带版本号
     */
    private String baseband;

    /**
     * 开始日期
     */
    private String startDate;

    /**
     * 结束日期
     */
    private String endDate;

    /**
     * 开机总时长(秒)
     */
    private Long bootDuration;

    /**
     * SIM卡状态
     */
    private Byte simStatus;

    /**
     * SIM IMSI
     */
    private String imsi;

    /**
     * SIM ICCID
     */
    private String iccid;

    /**
     * 注册APN名字
     */
    private String apnName;

    /**
     * 注册上的运营商PLMN
     */
    private String rplmn;

    /**
     * LTE(4G)驻留时长(秒)
     */
    private Integer lteDuration;

    /**
     * UMTS(3G)驻留时长(秒)
     */
    private Integer umtsDuration;

    /**
     * GSM(2G)驻留时长(秒)
     */
    private Integer gsmDuration;

    /**
     * 飞行模式时长(秒)
     */
    private Integer apmDuration;

    /**
     * LTE(4G)驻留时长占比
     */
    private String lteRatio;

    /**
     * UMTS(3G)驻留时长占比
     */
    private String umtsRatio;

    /**
     * GSM(2G)驻留时长占比
     */
    private String gsmRatio;

    /**
     * 飞行模式时长占比
     */
    private String apmRatio;

    /**
     * 掉网次数
     */
    private Integer oosNum = 0;

    /**
     * 掉网MTBF指标
     */
    private Integer oosMtbf;

    /**
     * DataStall发生次数
     */
    private Integer dataStallNum = 0;

    /**
     * DataStall MTBF
     */
    private Integer datastallMtbf;

    /**
     * 创建时间
     */
    private Long creTime;

    /**
     * 更新时间
     */
    private Long updTime;


    private CellularInfoDto cellularInfoArrays;




}