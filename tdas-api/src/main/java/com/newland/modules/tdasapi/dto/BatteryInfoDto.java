package com.newland.modules.tdasapi.dto;

import lombok.Data;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2023/1/4 15:22
 * @description：Device information
 * @modified By：
 * @version: $
 */
@Data
public class BatteryInfoDto {

    private String devSn;

    private List<String> oids;

    private Long operatorId;

    private String batterySn;

    private String deviceModel;

    private List<Integer> healths;

    private Long orgId;

    private List<Long> orgIds;

    private Long beginTime;

    private Long endTime;

    private Integer limitCount;

    /**
     * 左上的筛选框，把两个合并成一个，然后出下面四个选项（如果不选就是全部）：
     * 1.健康（不曾红过也不曾黄过）
     * 2.曾经黄过(不管是否曾经红过，只要曾经黄过就是yes)
     * 3.曾经红过(不管是否曾经黄过，只要曾经红过就是yes)
     * 4.曾经黄过或曾经红过
     */
    private Integer warned;

}
