package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;

/**
 * 按小时统计终端信息，在这里，主要是按小时记录终端在线数
 */
@Data
public class StatisticOrganizationHour {
    @Id
    @Column(name = "`statistic_organization_hour_id`")
    private Long statisticOrganizationHourId;
    @Column(name = "`operator_id`")
    private Long operatorId;
    @Column(name = "`oid`")
    private String oid;
    @Column(name = "`org_id`")
    private Long orgId;
    @Column(name = "`online_counts`")
    private Long onlineCounts;
    @Column(name = "`summary_hour`")
    private String summaryHour;
    @Column(name = "`cre_time`")
    private Long creTime;
}
