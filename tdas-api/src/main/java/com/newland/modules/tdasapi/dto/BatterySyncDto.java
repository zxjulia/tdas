package com.newland.modules.tdasapi.dto;

import lombok.Data;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2023/1/4 15:22
 * @description：Battery Sync information
 * @modified By：
 * @version: $
 */
@Data
public class BatterySyncDto {

    private String batterySn;

    private Long batteryReplaceDate;


}
