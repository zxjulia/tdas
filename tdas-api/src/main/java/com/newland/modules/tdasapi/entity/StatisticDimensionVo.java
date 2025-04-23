package com.newland.modules.tdasapi.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class StatisticDimensionVo {

    List<String> xAxisData;

    List<GroupData> groupData;

    List<DrillDownData> drillDownData;

}
