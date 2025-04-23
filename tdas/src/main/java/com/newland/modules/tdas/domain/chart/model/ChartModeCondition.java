package com.newland.modules.tdas.domain.chart.model;

import javax.persistence.*;

@Table(name = "`t_chart_mode_condition`")
public class ChartModeCondition {
    @Column(name = "`chart_mode_id`")
    private Long chartModeId;

    /**
     * 字段名
     */
    @Column(name = "`code`")
    private String code;

    /**
     * 筛选类型（1：前N个）
     */
    @Column(name = "`condition_type`")
    private Integer conditionType;

    /**
     * 条件值
     */
    @Column(name = "`condition_value`")
    private Integer conditionValue;

    /**
     * id
     */
    @Column(name = "`chart_mode_condition`")
    private Long chartModeCondition;

    /**
     * @return chart_mode_id
     */
    public Long getChartModeId() {
        return chartModeId;
    }

    /**
     * @param chartModeId
     */
    public void setChartModeId(Long chartModeId) {
        this.chartModeId = chartModeId;
    }

    /**
     * 获取字段名
     *
     * @return code - 字段名
     */
    public String getCode() {
        return code;
    }

    /**
     * 设置字段名
     *
     * @param code 字段名
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * 获取筛选类型（1：前N个）
     *
     * @return condition_type - 筛选类型（1：前N个）
     */
    public Integer getConditionType() {
        return conditionType;
    }

    /**
     * 设置筛选类型（1：前N个）
     *
     * @param conditionType 筛选类型（1：前N个）
     */
    public void setConditionType(Integer conditionType) {
        this.conditionType = conditionType;
    }

    /**
     * 获取条件值
     *
     * @return condition_value - 条件值
     */
    public Integer getConditionValue() {
        return conditionValue;
    }

    /**
     * 设置条件值
     *
     * @param conditionValue 条件值
     */
    public void setConditionValue(Integer conditionValue) {
        this.conditionValue = conditionValue;
    }

    /**
     * 获取id
     *
     * @return chart_mode_condition - id
     */
    public Long getChartModeCondition() {
        return chartModeCondition;
    }

    /**
     * 设置id
     *
     * @param chartModeCondition id
     */
    public void setChartModeCondition(Long chartModeCondition) {
        this.chartModeCondition = chartModeCondition;
    }
}