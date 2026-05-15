package com.newland.modules.tdas.domain.datacenter.vo;

import lombok.Data;

/**
 * MonthlyOperatorActiveDevVO 类描述
 *
 * @author linbin
 * @date 2026/5/12 11:55
 * @since 1.0
 */
@Data
public class MonthlyOperatorActiveDevVO {
    /**
     * 统计月份，格式：202501
     */
    private Long statisticMonth;

    /**
     * 活跃终端数
     */
    private Long devicesCount;
}
