package com.newland.modules.tdas.domain.datacollection.model;

import lombok.Data;

import javax.persistence.*;

@Table(name = "`t_exception_info`")
@Data
public class ExceptionInfo {
    @Id
    @Column(name = "`exception_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long exceptionId;

    @Column(name = "`oid`")
    private String oid;

    @Column(name = "`device_model`")
    private String deviceModel;

    @Column(name = "`dev_sn`")
    private String devSn;

    @Column(name = "`module_code`")
    private String moduleCode;

    @Column(name = "`exception_code`")
    private Integer exceptionCode;

    @Column(name = "`collect_month`")
    private Long collectMonth;

    @Column(name = "`cre_time`")
    private Long creTime;

    @Column(name = "`upd_time`")
    private Long updTime;


}