package com.newland.modules.tdas.domain.datacollection.model;

import lombok.Data;

import javax.persistence.*;

/**
 * DeviceActivationTime 类描述
 *
 * @author linbin
 * @date 2026/3/11 11:12
 * @since 1.0
 */
@Table(name = "`t_device_activation_time`")
@Data
public class DeviceActivationTime {

    @Id
    @Column(name = "`device_activation_time_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deviceActivationTimeId;

    @Column(name = "`dev_sn`")
    private String devSn;
    @Column(name = "`activation_time`")
    private Long activationTime;
}
