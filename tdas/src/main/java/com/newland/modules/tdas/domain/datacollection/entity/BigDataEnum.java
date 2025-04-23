package com.newland.modules.tdas.domain.datacollection.entity;

/**
 * 上送到大数据平台的统计项
 */
public enum BigDataEnum {
    BATTERY_STATUS("电量状态"),
    NETWORK_TYPE("网络类型"),
    SIGNAL_STRENGTH("信号强度"),
    SIGNAL_LEVEL("信号强度级别"),
    MODEL_ONLINE_STATUS("在线状态"),
    ONLINE_STATUS("在线状态"),
    OTA_VERSION_V1("固件信息"),
    LAT_LNG("经纬度信息"),
    OTA_EVENT_UPDATE	("固件升级次数")
            ;

    private String desc;
    BigDataEnum(String desc){
        this.desc = desc;
    }

    public static BigDataEnum getEnum(String key){
        for (BigDataEnum enumConstant : BigDataEnum.class.getEnumConstants()) {
            if(enumConstant.name().equalsIgnoreCase(key))
                return enumConstant;
        }
        return null;
    }
}
