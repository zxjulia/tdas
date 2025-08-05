package com.newland.modules.tdas.domain.datacollection.entity;

import lombok.Data;

@Data
public class StorageModuleInfo {
    /**
     *  厂家名称
     */
    private String manuName;

    /**
     * 厂家ID
     */
    private String manuId;

    /**
     * 版本号
     */
    private String fwVersion;

    /**
     * 寿命
     */
    private String lifeTime;


}
