package com.newland.modules.tdas.domain.datacollection.entity;

import lombok.Data;

@Data
public class SimCardEntity {
    /**
     * 卡槽状态
     */
    private String slotStatus;

    /**
     * sim卡序列号
     */
    private String sn;

    /**
     * SIM卡运营商
     */
    private String operatorId;

    /**
     * IMEI
     */
    private String imei;

    /**
     * 信号值
     */
    private Integer signalStrength;
    /**
     * SIM 卡电话号吗
     */
    private String num;

}
