package com.newland.modules.tdas.domain.datacenter.model;

import lombok.Data;
import lombok.experimental.Accessors;
import tk.mybatis.mapper.annotation.KeySql;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;


@Data
@Accessors(chain = true)
@Table(name = "`t_system_parameter`")
public class SystemParameter {
    @Id
    @Column(name = "`system_parameter_id`")
    @KeySql(useGeneratedKeys = true)
    private Long systemParameterId;

    /**
     * device serial number
     */
    @Column(name = "`dev_sn`")
    private String devSn;

    /**
     * 运营商id
     */
    @Column(name = "`oid`")
    private String oid;

    /**
     * 机构id
     */
    @Column(name = "`operator_id`")
    private Long operatorId;

    /**
     * 机构id
     */
    @Column(name = "`org_id`")
    private Long orgId;

    /**
     * 参数名
     */
    @Column(name = "`param_key`")
    private String paramKey;

    /**
     * 参数值
     */
    @Column(name = "`param_value`")
    private String paramValue;

    /**
     * 创建时间
     */
    @Column(name = "`cre_time`")
    private Long creTime;

    /**
     * 更新时间
     */
    @Column(name = "`upd_time`")
    private Long updTime;

}