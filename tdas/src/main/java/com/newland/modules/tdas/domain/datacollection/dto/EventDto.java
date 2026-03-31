package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

import java.util.List;

/**
 * @author zengxx
 * @create 2025/10/24
 * @description
 */
@Data
public class EventDto {
    private Integer itemNum;

    private List<EventItemDto> items;

}
