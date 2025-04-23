package com.newland.modules.tdas.domain.chart.model;

import javax.persistence.*;

@Table(name = "`t_chart_user`")
public class ChartUser {
    @Column(name = "`chart_user_id`")
    private Long chartUserId;

    @Column(name = "`user_id`")
    private Long userId;

    @Column(name = "`operator_id`")
    private Long operatorId;

    /**
     * 图形模型id
     */
    @Column(name = "`chart_mode_id`")
    private Long chartModeId;

    /**
     * 图形顺序
     */
    @Column(name = "`chart_order`")
    private Integer chartOrder;

    /**
     * 看板非动态图标签
     */
    @Column(name = "`label`")
    private String label;


    /**
     * @return chart_user_id
     */
    public Long getChartUserId() {
        return chartUserId;
    }

    /**
     * @param chartUserId
     */
    public void setChartUserId(Long chartUserId) {
        this.chartUserId = chartUserId;
    }

    /**
     * @return user_id
     */
    public Long getUserId() {
        return userId;
    }

    /**
     * @param userId
     */
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    /**
     * @return operator_id
     */
    public Long getOperatorId() {
        return operatorId;
    }

    /**
     * @param operatorId
     */
    public void setOperatorId(Long operatorId) {
        this.operatorId = operatorId;
    }

    /**
     * 获取图形模型id
     *
     * @return chart_mode_id - 图形模型id
     */
    public Long getChartModeId() {
        return chartModeId;
    }

    /**
     * 设置图形模型id
     *
     * @param chartModeId 图形模型id
     */
    public void setChartModeId(Long chartModeId) {
        this.chartModeId = chartModeId;
    }

    public Integer getChartOrder() {
        return chartOrder;
    }

    public void setChartOrder(Integer chartOrder) {
        this.chartOrder = chartOrder;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }
}