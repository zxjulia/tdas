package com.newland.modules.tdasapi.common;

public enum LocationSourceEnum {


    DEV_BAIDU("DEV_BAIDU"),
    DEV_GPS("DEV_GPS"),
    DEV_GOOGLE("DEV_GOOGLE"),
    WEB_BAIDU("WEB_BAIDU"),
    WEB_GOOGLE("WEB_GOOGLE"),
    WEB_MAPBOX("WEB_MAPBOX");


    private String code;

    public String getCode() {
        return code;
    }

    LocationSourceEnum(String code) {
        this.code = code;
    }

}
