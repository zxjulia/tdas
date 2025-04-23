package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;

/**
 *  按小时记录终端的明细信息
 */
@Data
public class DeviceOnlineHourDetail {
    @Id
    @Column(name = "`device_online_hour_detail_id`")
    private Long deviceOnlineHourDetailId;
    @Column(name = "`operator_id`")
    private Long operatorId;
    @Column(name = "`oid`")
    private String oid;
    @Column(name = "`org_id`")
    private Long orgId;
    @Column(name = "`online_hour`")
    private String onlineHour;
    @Column(name = "`dev_sn`")
    private String devSn;
    @Column(name = "`cre_time`")
    private Long creTime;
}
