package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

/**
 * @author zengxx
 * @create 2025/10/24
 * @description
 */
@Data
public class ModemAssertEventItemDto {
    private String modemAssertType;

    private Integer modemAssertCause;

    private Long count;
}
