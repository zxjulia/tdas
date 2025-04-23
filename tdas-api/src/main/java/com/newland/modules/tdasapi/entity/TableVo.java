package com.newland.modules.tdasapi.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
import java.util.Map;

/**
 * @FileName DataVo
 * @Description TODO
 * @Author VJ
 * @Date 2021/12/3 15:35
 * @Version 1.0
 **/
@Data
@Accessors(chain = true)
public class TableVo {

    private List<ColumnVo> columnList;

    private List<Map> dataList;
}
