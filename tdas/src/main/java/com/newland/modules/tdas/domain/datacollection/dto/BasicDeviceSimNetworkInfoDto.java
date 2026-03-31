package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

/**
 * @author zengxx
 * @create 2025/10/24
 * @description
 */
@Data
public class BasicDeviceSimNetworkInfoDto {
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
}
