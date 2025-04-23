package com.newland.modules.tdasapi.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

/**
 * @FileName PieDataVo
 * @Description TODO
 * @Author VJ
 * @Date 2021/12/6 21:12
 * @Version 1.0
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PieDataVo {
    private Long value;
    private String name;
}
