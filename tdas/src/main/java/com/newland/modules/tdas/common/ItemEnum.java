package com.newland.modules.tdas.common;

/**
 * 终端大数据上送枚举字段
 */
public enum ItemEnum {

    BASE_STATION("BASE_STATION", "0xDF26", "Base station information"),

    WIFI_SCAN("WIFI_SCAN", "0XDF62", "Scanned wifi");

    private String key;

    private String tag;

    private String description;

    ItemEnum(String key, String tag, String description) {
        this.key = key;
        this.tag = tag;
        this.description = description;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
