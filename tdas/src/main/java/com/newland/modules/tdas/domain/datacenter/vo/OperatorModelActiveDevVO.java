package com.newland.modules.tdas.domain.datacenter.vo;

import lombok.Data;

/**
 * OperatorModelActiveDevVO 类描述
 *
 * @author linbin
 * @date 2026/5/12 11:38
 * @since 1.0
 */
@Data
public class OperatorModelActiveDevVO {
    /**
     * 运营商
     */
    private String oid;

    /**
     * 设备型号
     */
    private String modelCode;

    /**
     * 统计月份
     */
    private Long statisticMonth;

    /**
     * 活跃终端数
     */
    private Long devicesCount;
}
