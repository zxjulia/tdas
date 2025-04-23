package com.newland.modules.tdas.domain.datacollection.vo;

import lombok.Data;

@Data
public class DeviceSummaryResult {
    private String devSn;
    private Double simSignal;
    private Integer simSignalUpTime;
}
