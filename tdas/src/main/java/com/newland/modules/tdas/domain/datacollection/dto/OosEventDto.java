package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

/**
 * @author zengxx
 * @create 2025/10/24
 * @description
 */
@Data
public class OosEventDto {
    /**
     * 掉网次数
     */
    private Integer oosNum;

    /**
     * 掉网MTBF指标
     */
    private Integer oosMtbf;
}
