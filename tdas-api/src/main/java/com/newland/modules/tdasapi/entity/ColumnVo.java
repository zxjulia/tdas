package com.newland.modules.tdasapi.entity;

import lombok.Data;
import lombok.experimental.Accessors;

/**
* @Author: zengxx
* @Description:  表格列
* @DateTime:  2022/7/6 17:34
**/
@Data
@Accessors(chain = true)
public class ColumnVo {

    private String label;

    private String prop;
}
