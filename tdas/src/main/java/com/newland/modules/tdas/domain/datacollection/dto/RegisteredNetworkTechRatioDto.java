package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

/**
 * @author zengxx
 * @create 2025/10/24
 * @description
 */
@Data
public class RegisteredNetworkTechRatioDto {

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
}
