package com.newland.modules.tdasapi.entity;

import lombok.Data;

@Data
public class SimSignalStrengthVo {
    private String simOperatorId;
    // yyyy-mm-dd
    private String date;
    private Double simSignal;
}
