package com.newland.modules.tdasapi.dto;

import lombok.Data;

import java.util.List;

@Data
public class StatusDeviceDto {

    private List<String> devSnList;

    private String deviceModel;
    /**
     * 打印机状态
     */
    private Integer printerStatus;
    /**
     * sim card sn
     */
    private String simCardSn;

    private Long orgId;

    private List<Long> orgIds;

    private Long operatorId;

}
