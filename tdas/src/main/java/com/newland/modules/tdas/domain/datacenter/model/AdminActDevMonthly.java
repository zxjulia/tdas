package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * AdminActDevMonthly 类描述
 *
 * @author linbin
 * @date 2026/5/12 14:48
 * @since 1.0
 */
@Data
@Table(name = "`t_location_act_dev_statistic_admin`")
public class AdminActDevMonthly {

    @Id
    @Column(name = "`operator_act_dev_monthly_id`")
    private Long operatorActDevMonthlyId;

    @Column(name = "`devices_count`")
    private Long devicesCount;

    @Column(name = "`statistic_month`")
    private Long statisticMonth;

    @Column(name = "`location_provider`")
    private String locationProvider;

    @Column(name = "`location_type`")
    private String locationType;

    @Column(name = "`cre_time`")
    private Long creTime;

    @Column(name = "`update_time`")
    private Long updateTime;
}
