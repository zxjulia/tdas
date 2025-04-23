package com.newland.modules.tdas.domain.datacollection.entity;

import lombok.Data;

@Data
public class WifiScanEntity {
    /**
     * WIFI 的 MAC 地址
     */
    private String mac;
    /**
     * 信号强度值
     */
    private String level;
}
