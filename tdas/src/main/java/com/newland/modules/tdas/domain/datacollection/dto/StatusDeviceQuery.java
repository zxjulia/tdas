package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

import java.util.List;
@Data
public class StatusDeviceQuery {
    private List<String> devSnList;
    // 是否需要查询 sim 卡平均信号强度, 0 否 1是
    private Integer avgSimSignal = 0;
    // 平均起始时间
    private Long avgSimSignalStartTime;
    // 平均结束时间
    private Long avgSimSignalEndTime;
}
