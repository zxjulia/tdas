package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

/**
 * OperatorLocationStatsMonth 类描述
 *
 * @author linbin
 * @date 2026/5/12 17:01
 * @since 1.0
 */
@Data
@Table(name = "`t_location_stats_month_operator`")
public class OperatorLocationStatsMonth implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Column(name = "`operator_location_stats_month_id`")
    private Long operatorLocationStatsMonthId;

    @Column(name = "`oid`")
    private String oid;

    @Column(name = "`location_provider`")
    private String locationProvider;

    @Column(name = "`location_type`")
    private String locationType;

    @Column(name = "`success_count`")
    private Long successCount;

    @Column(name = "`fail_count`")
    private Long failCount;

    @Column(name = "`statistic_month`")
    private Long statisticMonth;

    @Column(name = "`total`")
    private Long total;

    @Column(name = "`cre_time`")
    private Long creTime;

    @Column(name = "`update_time`")
    private Long updateTime;
}
