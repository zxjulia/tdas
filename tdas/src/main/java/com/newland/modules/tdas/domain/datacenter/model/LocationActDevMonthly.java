package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * LocationActDevMonthly 类描述
 *
 * @author linbin
 * @date 2026/5/12 9:59
 * @since 1.0
 */
@Data
@Table(name = "`t_location_act_dev_monthly`")
public class LocationActDevMonthly {
    @Id
    @Column(name = "`location_act_dev_monthly_id`")
    private Long locationActDevMonthlyId;

    @Column(name = "`dev_sn`")
    private String devSn;

    @Column(name = "`org_id`")
    private Long orgId;

    @Column(name = "`merchant_id`")
    private Long merchantId;

    @Column(name = "`location_provider`")
    private String locationProvider;

    @Column(name = "`location_type`")
    private String locationType;

    @Column(name = "`model_code`")
    private String modelCode;

    @Column(name = "`oid`")
    private String oid;

    @Column(name = "`month`")
    private Long month;

    @Column(name = "`cre_time`")
    private Long creTime;
}
