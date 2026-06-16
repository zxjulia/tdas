package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * t_operator_act_dev_monthly 类描述
 *
 * @author linbin
 * @date 2026/5/12 11:35
 * @since 1.0
 */
@Data
@Table(name = "`t_location_act_dev_statistic_operator`")
public class OperatorActDevMonthly {

    @Id
    @Column(name = "`operator_act_dev_monthly_id`")
    private Long operatorActDevMonthlyId;

    @Column(name = "`model_code`")
    private String modelCode;

    @Column(name = "`org_id`")
    private Long orgId;

    @Column(name = "`oid`")
    private String oid;

    @Column(name = "`devices_count`")
    private Long devicesCount;

    @Column(name = "`statistic_month`")
    private Long statisticMonth;

    @Column(name = "`cre_time`")
    private Long creTime;

    @Column(name = "`update_time`")
    private Long updateTime;
}
