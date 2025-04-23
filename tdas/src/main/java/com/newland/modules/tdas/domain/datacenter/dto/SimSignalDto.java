package com.newland.modules.tdas.domain.datacenter.dto;

import lombok.Data;

@Data
public class SimSignalDto {
    private Long simSignalStrength;
    private Integer simSignalUpTime;
    private String simOperatorId;
    private String date;
}
