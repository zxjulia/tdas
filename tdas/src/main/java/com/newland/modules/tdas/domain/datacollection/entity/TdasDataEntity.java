package com.newland.modules.tdas.domain.datacollection.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * TdasDataEntity 类描述
 *
 * @author linbin
 * @date 2026/3/25 19:20
 * @since 1.0
 */
@Data
public class TdasDataEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    private String oid;

    private String devSn;

    private Long orgId;

    private Long merchantId;

    private String content;

    private String deviceModel;
}
