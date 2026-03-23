package com.newland.modules.tdas.domain.datacollection.entity;

import lombok.Data;

/**
 * DeviceActivationEntity 类描述
 *
 * @author linbin
 * @date 2026/3/11 14:48
 * @since 1.0
 */
@Data
public class DeviceActivationEntity {

    private Long DeviceActivationTimeId;
    private String devSn;
    private Long activationTime;

}
