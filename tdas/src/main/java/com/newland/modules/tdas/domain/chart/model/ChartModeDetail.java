package com.newland.modules.tdas.domain.chart.model;


import javax.persistence.*;

@Table(name = "`t_chart_mode_detail`")
public class ChartModeDetail {
    /**
     * 图形模型明细id
     */
    @Id
    @Column(name = "`chart_mode_detail_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long chartModeDetailId;

    @Column(name = "`chart_mode_id`")
    private Long chartModeId;

    @Column(name = "`name`")
    private String name;

    @Column(name = "`code`")
    private String code;

    /**
     * 数据类型
     */
    @Column(name = "`data_type`")
    private Integer dataType;

    /**
     * 获取图形模型明细id
     *
     * @return chart_mode_detail_id - 图形模型明细id
     */
    public Long getChartModeDetailId() {
        return chartModeDetailId;
    }

    /**
     * 设置图形模型明细id
     *
     * @param chartModeDetailId 图形模型明细id
     */
    public void setChartModeDetailId(Long chartModeDetailId) {
        this.chartModeDetailId = chartModeDetailId;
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
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * @param code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * 获取数据类型
     *
     * @return data_type - 数据类型
     */
    public Integer getDataType() {
        return dataType;
    }

    /**
     * 设置数据类型
     *
     * @param dataType 数据类型
     */
    public void setDataType(Integer dataType) {
        this.dataType = dataType;
    }
}