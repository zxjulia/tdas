package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

import java.util.List;

/**
 * @author zengxx
 * @create 2025/11/18
 * @description
 */
@Data
public class SecurityTamperDto {
    private Integer status;

    private List<String> reason;
}
