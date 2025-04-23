package com.newland.modules.tdas.domain.chart.model;

import javax.persistence.*;

@Table(name = "`t_datasource_mode`")
public class DatasourceMode {
    /**
     * 数据源模型id
     */
    @Id
    @Column(name = "`datasource_mode_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long datasourceModeId;

    /**
     * 数据源名称
     */
    @Column(name = "`datasource_name`")
    private String datasourceName;

    /**
     * 数据源code
     */
    @Column(name = "`datasource_code`")
    private String datasourceCode;

    /**
     * 名称
     */
    @Column(name = "`name`")
    private String name;

    /**
     * code
     */
    @Column(name = "`code`")
    private String code;

    /**
     * 数据类型（0：x轴，1：y轴）
     */
    @Column(name = "`data_type`")
    private Byte dataType;

    /**
     * 表名
     */
    @Column(name = "`table_name`")
    private String tableName;

    /**
     * 获取数据源模型id
     *
     * @return datasource_mode_id - 数据源模型id
     */
    public Long getDatasourceModeId() {
        return datasourceModeId;
    }

    /**
     * 设置数据源模型id
     *
     * @param datasourceModeId 数据源模型id
     */
    public void setDatasourceModeId(Long datasourceModeId) {
        this.datasourceModeId = datasourceModeId;
    }

    /**
     * 获取数据源名称
     *
     * @return datasource_name - 数据源名称
     */
    public String getDatasourceName() {
        return datasourceName;
    }

    /**
     * 设置数据源名称
     *
     * @param datasourceName 数据源名称
     */
    public void setDatasourceName(String datasourceName) {
        this.datasourceName = datasourceName;
    }

    /**
     * 获取数据源code
     *
     * @return datasource_code - 数据源code
     */
    public String getDatasourceCode() {
        return datasourceCode;
    }

    /**
     * 设置数据源code
     *
     * @param datasourceCode 数据源code
     */
    public void setDatasourceCode(String datasourceCode) {
        this.datasourceCode = datasourceCode;
    }

    /**
     * 获取名称
     *
     * @return name - 名称
     */
    public String getName() {
        return name;
    }

    /**
     * 设置名称
     *
     * @param name 名称
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取code
     *
     * @return code - code
     */
    public String getCode() {
        return code;
    }

    /**
     * 设置code
     *
     * @param code code
     */
    public void setCode(String code) {
        this.code = code;
    }

    /**
     * 获取数据类型（0：x轴，1：y轴）
     *
     * @return data_type - 数据类型（0：x轴，1：y轴）
     */
    public Byte getDataType() {
        return dataType;
    }

    /**
     * 设置数据类型（0：x轴，1：y轴）
     *
     * @param dataType 数据类型（0：x轴，1：y轴）
     */
    public void setDataType(Byte dataType) {
        this.dataType = dataType;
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
}