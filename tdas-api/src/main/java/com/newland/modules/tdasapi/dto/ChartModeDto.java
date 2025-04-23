package com.newland.modules.tdasapi.dto;

import lombok.Data;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/21 10:23
 * @description：图形模型
 * @modified By：
 * @version: $
 */
@Data
public class ChartModeDto {

    private Long chartModeId;

    private Long operatorId;

    private Long orgId;

    /**
     * 模型名称
     */
    private String modeName;

    /**
     * 模型code
     */
    private String modeCode;

    /**
     * 归属菜单
     */
    private String menuCode;

    /**
     * 图形排列顺序
     */
    private Integer chartOrder;

    /**
     * 数据源
     */
    private String datasourceCode;

    /**
     * 表名
     */
    private String tableName;

    /**
     * 图形类型
     */
    private String chartType;

    /**
     * 字段明细
     */
    private List<ChartModeDetailDto> chartModeDetailList;

    /**
     * 筛选条件
     */
    private List<ChartModeConditionDto> chartModeConditionList;

    /**
     * 排序
     */
    private List<ChartModeOrderDto> chartModeOrderList;


}
