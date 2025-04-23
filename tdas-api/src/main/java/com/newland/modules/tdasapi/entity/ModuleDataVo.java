package com.newland.modules.tdasapi.entity;


import lombok.Data;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2022/1/28 16:38
 * @description：module info
 * @modified By：
 * @version: $
 */
@Data
public class ModuleDataVo {

    /**
     * module code
     */
    private String moduleCode;

    /**
     * module name
     */
    private String moduleName;

    /**
     * 使用寿命
     */
    private Integer moduleDurability = -1;

    /**
     * 已使用数量
     */
    private Integer usageCount = -1;


    /**
     * 预警值
     *
     * @return
     */
    private Integer warmingCount = -1;

    private List<HardwareModuleDataVo> moduleList;
    /**
     * BATTERY_VERIFIED_STATE 电池是否支持加密 0 否 1 是
     * BATTERY_SN  电池 SN
     * BATTERY_HEALTH  电池健康度，满健康度 100
     * BATTERY_PRODUCTION_DATE   电池生产日期，yyyy-MM-dd
     * BATTERY_REPLACE_TIME 电池更换日期 yyyy-MM-dd
     * BATTERY_QUALITY 电池是否正品  0 否 1 是
     * BATTERY_CYCLES  电池循环次数
     */
    private List<BatteryData> batteryDataList;

}
