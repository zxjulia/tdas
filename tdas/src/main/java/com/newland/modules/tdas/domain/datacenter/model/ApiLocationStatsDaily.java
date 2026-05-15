package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * ApiLocationStatsDaily 类描述
 *
 * @author linbin
 * @date 2026/5/12 15:55
 * @since 1.0
 */
@Data
@Table(name = "`t_location_stats_api_daily`")
public class ApiLocationStatsDaily {

    @Id
    @Column(name = "`api_location_stats_daily_id`")
    private Long apiLocationStatsDailyId;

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

    @Column(name = "`statistic_day`")
    private Long statisticDay;

    @Column(name = "`cre_time`")
    private Long creTime;
}
