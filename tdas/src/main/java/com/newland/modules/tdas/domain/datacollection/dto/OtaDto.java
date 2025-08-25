package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

@Data
public class OtaDto {
    /**
     * 设备型号
     */
    private String dt;

    /**
     * 固件版本
     */
    private String v;

    /**
     * 子包
     */
    private String subv;
}
