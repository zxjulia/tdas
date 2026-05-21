package com.newland.modules.tdas.domain.datacenter.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * ApiLocationStatsMonthlyVO 类描述
 *
 * @author linbin
 * @date 2026/5/12 16:20
 * @since 1.0
 */
@Data
public class ApiLocationStatsMonthlyVO {
    /**
     * 统计日期，格式：20250108
     */
    private Long statisticDay;

    /**
     * 成功总次数
     */
    private Long totalSuccessCount;

    /**
     * 失败总次数
     */
    private Long totalFailCount;

    private String successRate;

    public void calculateSuccessRate() {
        Long total = totalSuccessCount + totalFailCount;
        if (total != null && total > 0) {
            // 简单计算百分比
            double rate = (totalSuccessCount.doubleValue() / total.doubleValue()) * 100;
            // 保留两位小数，直接拼接字符串
            long roundedRate = Math.round(rate * 100);
            double formattedRate = roundedRate / 100.0;
            this.successRate = formattedRate + "%";
        } else {
            this.successRate = "0%";
        }
    }

}
