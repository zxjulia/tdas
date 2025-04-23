package com.newland.modules.tdasapi.entity;

import lombok.Data;

@Data
public class DeviceOnlineHourDetailEntity {
    private Long operatorId;
    private String oid;
    private Long orgId;
    private String onlineHour;
    private String devSn;
    private String devTid;
    private Long creTime;
}
