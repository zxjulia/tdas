package com.newland.modules.tdas.domain.chart.model;

import javax.persistence.*;

@Table(name = "`t_chart_mode_order`")
public class ChartModeOrder {
    @Column(name = "`chart_mode_order_id`")
    private Long chartModeOrderId;

    @Column(name = "`chart_mode_id`")
    private Long chartModeId;

    /**
     * 字段名
     */
    @Column(name = "`name`")
    private String name;

    /**
     * 字段编码
     */
    @Column(name = "`code`")
    private String code;

    /**
     * 排序方式（desc:倒序，asc:正序）
     */
    @Column(name = "`order_type`")
    private String orderType;

    /**
     * @return chart_mode_order_id
     */
    public Long getChartModeOrderId() {
        return chartModeOrderId;
    }

    /**
     * @param chartModeOrderId
     */
    public void setChartModeOrderId(Long chartModeOrderId) {
        this.chartModeOrderId = chartModeOrderId;
    }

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
     * @return name - 字段名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置字段名
     *
     * @param name 字段名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取字段编码
     *
     * @return code - 字段编码
     */
    public String getCode() {
        return code;
    }

    /**
     * 设置字段编码
     *
     * @param code 字段编码
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * 获取排序方式（desc:倒序，asc:正序）
     *
     * @return order_type - 排序方式（desc:倒序，asc:正序）
     */
    public String getOrderType() {
        return orderType;
    }

    /**
     * 设置排序方式（desc:倒序，asc:正序）
     *
     * @param orderType 排序方式（desc:倒序，asc:正序）
     */
    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }
}