package com.newland.modules.tdas.domain.datacollection.vo;

import lombok.Data;

@Data
public class BatterySummaryHealthVo {
    private String deviceModel;
    private Long healthCount;
    private Long unHealthCount;
}
