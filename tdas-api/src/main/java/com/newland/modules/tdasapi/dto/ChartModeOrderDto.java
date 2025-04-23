package com.newland.modules.tdasapi.dto;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/21 10:24
 * @description：图形模型明细
 * @modified By：
 * @version: $
 */
@Data
public class ChartModeOrderDto {

    private String name;

    private String code;

    /**
     * 排序方式： desc：倒序 asc:正序
     */
    private String orderType;
}
