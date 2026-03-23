package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

/**
 * @author zengxx
 * @create 2025/10/24
 * @description
 */
@Data
public class EventItemDto {
    private String eventType;

    private String apnName;

    private Integer cause;

    private Long countNum;
}
