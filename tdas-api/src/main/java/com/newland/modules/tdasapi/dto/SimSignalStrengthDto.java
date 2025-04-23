package com.newland.modules.tdasapi.dto;

import lombok.Data;

@Data
public class SimSignalStrengthDto {

    private Long operatorId;

    private Long ordId;

    private String devSn;
    // 是否根据 sim 卡运营商 group by
    private Integer groupBySimOperator = 0;

    private String endDate;
    // endDate 往前推的天数，包括endDate
    private Integer dateRange;

}
