package com.newland.modules.tdasapi.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @FileName DataVo
 * @Description TODO
 * @Author VJ
 * @Date 2021/12/3 15:35
 * @Version 1.0
 **/
@Data
@Accessors(chain = true)
public class TypicalDataVo {

    private List<String> xAxisData;

    private List<Series> seriesList;
}
