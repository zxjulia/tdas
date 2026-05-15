package com.newland.modules.tdas.domain.datacollection.entity;

import lombok.Data;

@Data
public class BaseStationEntity {
    /**
     * 基站编号
     */
    private int cid;
    /**
     * 位置区域码
     */
    private int lac;
    /**
     * 移动国家代码
     */
    private int mcc;
    /**
     *移动网络号码
     */
    private int mnc;

    /**
     * 信号强度值
     */
    private String level;
}
