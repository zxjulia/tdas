package com.newland.modules.tdasapi.dto;

import lombok.Data;

@Data
public class DeviceLocationModifyDto {

    /**
     * oid
     */
    private String oid;
    /**
     * operatorId
     */
    private Long operatorId;
    /**
     * orgId
     */
    private Long orgId;
    /**
     * 终端 SN 号
     */
    private String devSn;
    /**
     * 经纬度  {纬度，经度}
     * example： 26.022634,119.413822
     */
    private String location;
    /**
     * 地理位置信息来源
     * DEV_BAIDU 终端，百度
     * DEV_GPS 终端，GPS
     * WEB_BAIDU  WEB,百度
     * WEB_GOOGLE  WEB,谷歌
     * WEB_MAPBOX  WEB,mapbox
     */
    private String locationSource;

    /**
     * 1-开启; 0-关闭；为空时，参考 运营商的默认配置； GEO_TRACE_DEFAULT(为空，表示0，0 / 1）
     */
    private Integer geoTraceFlag;
}
