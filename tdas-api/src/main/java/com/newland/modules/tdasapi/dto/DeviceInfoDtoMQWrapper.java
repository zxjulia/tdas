package com.newland.modules.tdasapi.dto;

import lombok.Data;

@Data
public class DeviceInfoDtoMQWrapper {

    private String oid;
    private String devSn;
    private DeviceInfoDto deviceInfoDto;

}
