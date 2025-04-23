package com.newland.modules.tdas.domain.chart.model;

import org.checkerframework.checker.units.qual.C;

import javax.persistence.*;

@Table(name = "`t_chart_mode`")
public class ChartMode {

    @Id
    @Column(name = "`chart_mode_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long chartModeId;

    /**
     * 运营商id
     */
    @Column(name = "`operator_id`")
    private Long operatorId;
    /**
     * 机构id
     */
    @Column(name = "`org_id`")
    private Long orgId;
    /**
     * 模型名称
     */
    @Column(name = "`mode_name`")
    private String modeName;

    /**
     * 模型code
     */
    @Column(name = "`mode_code`")
    private String modeCode;

    /**
     * 归属菜单
     */
    @Column(name = "`menu_code`")
    private String menuCode;

    /**
     * 图形排列顺序
     */
    @Column(name = "`chart_order`")
    private Integer chartOrder;

    /**
     * 数据源
     */
    @Column(name = "`datasource_code`")
    private String datasourceCode;

    /**
     * 表名
     */
    @Column(name = "`table_name`")
    private String tableName;


    /**
     * 图形类型
     */
    @Column(name = "`chart_type`")
    private String chartType;

    /**
     * 创建时间
     */
    @Column(name = "`cre_time`")
    private Long creTime;

    /**
     * 获取模型名称
     *
     * @return mode_name - 模型名称
     */
    public String getModeName() {
        return modeName;
    }

    /**
     * 设置模型名称
     *
     * @param modeName 模型名称
     */
    public void setModeName(String modeName) {
        this.modeName = modeName;
    }

    /**
     * 获取模型code
     *
     * @return mode_code - 模型code
     */
    public String getModeCode() {
        return modeCode;
    }

    /**
     * 设置模型code
     *
     * @param modeCode 模型code
     */
    public void setModeCode(String modeCode) {
        this.modeCode = modeCode;
    }

    /**
     * 获取归属菜单
     *
     * @return menu_code - 归属菜单
     */
    public String getMenuCode() {
        return menuCode;
    }

    /**
     * 设置归属菜单
     *
     * @param menuCode 归属菜单
     */
    public void setMenuCode(String menuCode) {
        this.menuCode = menuCode;
    }

    /**
     * 获取图形排列顺序
     *
     * @return chart_order - 图形排列顺序
     */
    public Integer getChartOrder() {
        return chartOrder;
    }

    /**
     * 设置图形排列顺序
     *
     * @param chartOrder 图形排列顺序
     */
    public void setChartOrder(Integer chartOrder) {
        this.chartOrder = chartOrder;
    }

    /**
     * 获取数据源
     *
     * @return datasource_code - 数据源
     */
    public String getDatasourceCode() {
        return datasourceCode;
    }

    /**
     * 设置数据源
     *
     * @param datasourceCode 数据源
     */
    public void setDatasourceCode(String datasourceCode) {
        this.datasourceCode = datasourceCode;
    }

    /**
     * 获取表名
     *
     * @return table_name - 表名
     */
    public String getTableName() {
        return tableName;
    }

    /**
     * 设置表名
     *
     * @param tableName 表名
     */
    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    /**
     * @return chart_code_id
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

    public String getChartType() {
        return chartType;
    }

    public void setChartType(String chartType) {
        this.chartType = chartType;
    }

    public Long getCreTime() {
        return creTime;
    }

    public void setCreTime(Long creTime) {
        this.creTime = creTime;
    }

    public Long getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(Long operatorId) {
        this.operatorId = operatorId;
    }

    public Long getOrgId() {
        return orgId;
    }

    public void setOrgId(Long orgId) {
        this.orgId = orgId;
    }
}