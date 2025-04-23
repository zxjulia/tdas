package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/21 10:23
 * @description：图形模型
 * @modified By：
 * @version: $
 */
@Data
public class ChartUserDto {

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 运营商id
     */
    private Long operatorId;

    /**
     * 图形模型id
     */
    private Long chartModeId;

    /**
     * 图形顺序
     */
    private Integer chartOrder;

    /**
     * 看板非动态图标签
     */
    private String label;

}
