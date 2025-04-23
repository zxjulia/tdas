package com.newland.modules.tdasapi.entity;

import lombok.Data;

@Data
public class SystemParameterVo {

    private Long systemParameterId;


    private String devSn;

    private String oid;

    private Long operatorId;

    /**
     * 机构id
     */
    private Long orgId;

    /**
     * 参数名
     */
    private String paramKey;

    /**
     * 参数值
     */
    private String paramValue;

    /**
     * 创建时间
     */
    private Long creTime;

    /**
     * 更新时间
     */
    private Long updTime;

}