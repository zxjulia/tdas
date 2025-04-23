package com.newland.modules.tdasapi.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @FileName Series
 * @Description TODO
 * @Author VJ
 * @Date 2021/12/6 20:17
 * @Version 1.0
 **/
@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
public class Series {

    private List<Long> data;
    /**
     * line
     * bar
     * pie
     */
    private String type;

    /**
     * 数据名称
     */
    private String name;

    /**
     * 数据单位名
     */
    private String unitName;
}
