package com.newland.modules.tdas.domain.datacollection.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.newland.modules.tdas.domain.datacollection.enums.AdapterDetectState;
import lombok.Data;

import javax.persistence.*;


@Data
public class BatteryInfoTerminalDto {


    /**
     * 电池
     */
    private String batterySn;


    /**
     * 充放电状态
     */
    private Integer status;

    /**
     * 是否充电中
     */
    private Integer isCharging;

    /**
     * 电池电压
     */
    private Integer voltage;


    /**
     * 判断持续充电；
     */
    private Integer isContinueOnline;

    /**
     * 用户是否设置永不休眠；
     默认值 false。
     */
    private Integer isNeverSleep;

    /**
     * 带内置EEPROM的电池循环次数；
     */
    private Integer cycleCount;

    /**
     * 运营商oid
     */
    private String oid;

    private String devSn;

    /**
     * 设备型号
     */
    private String deviceModel;

    /**
     * 带内置EEPROM的电池客户开始使用时间；
     */
    private String startDate;

    /**
     * 电池使用时长，当前时间-startTime；
     单位：天；
     默认0x5A5A5A5A。
     */
    private Integer useDays;

    /**
     * 环境温度，数据来源于打印机传感器，打印机冷却后获取作为有效温度，单位摄氏度，默认0x5A5A5A5A。
     */
    private Integer temperature;

    /**
     * 电池内阻；
     默认值 根据dtb配置；
     单位毫欧。
     */
    private Integer internalResistance;

    /**
     * 复充档次；
     默认值0x5A5A5A5A；
     3：电池复充电量范围110%~120%
     2：电池复充电量范围100%~110%
     1：电池复充电量范围90%~100%
     */
    private Integer rechargingLevel;


    /**
     * 电池健康状态
     */
    private Integer healthStatus;

    /**
     * 死亡原因
     */
    private Integer redYellowReason;

    /**
     * 复充档次对应的电量上限线配置。
     */
    private String rechargingLevelParam;

    /**
     * 电池内阻异常报警参数。
     */
    private String warningInternalResistanceParam;

    /**
     * 充电时间异常报警参数
     */
    private String warningChargingTimeParam;

    /**
     * 带内置EEPROM的电池寿命循环次数 黄色警报限制，默认700。
     */
    private Integer yellowCycleCount;

    private Integer redCycleCount;

    /**
     * 电池过压报警限制，单位mV；
     */
    private Integer overVoltageLimit;

    /**
     * 电池安全等级。
     */
    private Integer securityLevel;

    /**
     * 打印温度采集时间间隔，单位分钟，默认60分钟
     */
    private Integer printerDetectDelay;

    /**
     * 打印头温度下降等待时间，单位分钟，默认15分钟。
     */
    private Integer printerCoolDown;

    /**
     * 持续充电限制时间(单位 小时，默认值为72，即3天)
     */
    private Integer batteryChargingTimeLimit;

    /**
     * 黄色警报弹窗开关
     */
    private Integer yellowWarningOn;

    /**
     * 红色警报弹窗开关
     0 关闭
     1 开启
     其他值不做设置；
     默认值 0。
     */
    private Integer redWarningOn;

    private Integer protectionUpperLimit;

    private Integer protectionLowerLimit;

    /**
     * 充电保护是否开启
     0 关闭
     1 开启
     其他值不做设置；
     默认值 0。
     */
    private Integer isProtectionEnabled;

    /**
     * 充电总次数
     */
    private Integer batteryOperationCounts = 0;

    /**
     * 是否红色预警过
     */
    private Integer redWarned;

    /**
     * 最后一次红色预警时间
     */
    private Long redWarnedTime;

    /**
     * 是否黄色预警过
     */
    private Integer yellowWarned;

    /**
     * 最近一次黄色预警时间
     */
    private Long yellowWarnedTime;



    /**
     * 电池电量
     */
    private String batteryAvailable;



    /**
     * 是否支持电池加密
     */
    private Integer batteryVerifiedState;

    /**
     * 电量状态
     */
    private Integer batteryStatus;

    /**
     * 电池健康度
     */
    private Integer batteryHealth;


    private String batteryProductionDate;

    /**
     * 是否正品
     */
    private Integer batteryQuality;

    /**
     * 没有触屏调暗屏幕开关
     */
    private Integer screenPowerSaveEnabled;

    /**
     * 没有触屏调暗屏幕亮度时间。
     */
    private Integer neverSleepScreenDimConfig;


    /**
     * 电池更换模式
     */
    private Integer replaceMode;


    /**
     * 电池一键更换次数
     */
    private Integer oneKeyReplaceNum;


    /**
     * 满充亮屏最大放电电压
     */
    private Integer maxDischargeVol;

    /**
     * 低温容量小充电时间
     */
    private Integer lowTempChargingTime;

    /**
     * 高温容量小充电时间
     */
    private Integer highTempChargingTime;

    /**
     * 高低温内阻参数值
     */
    private String lastFiveResistance;

    /**
     * 充电方式
     */
    private Integer chargingMethod;

    private String voltErrParam;

    /**
     * A10电池健康预留区域
     */
    private Integer healthReserve1;

    /**
     * A10电池健康预留区域
     */
    private Integer healthReserve2;

    /**
     * A10电池健康预留区域
     */
    private Integer healthReserve3;


    /**
     * 电池出厂时间，时间格式 yyyy-MM-dd
     *
     */
    private String batteryFactoryStartTime;



    /**
     * 电池真实电压
     *
     */
    private String voltageNow;

    /**
     * 电池驱动电量
     */
    private String batteryRealLevel;


    /**
     * 电池过压报警限制，单位mAh
     */
    private Integer overCurrLimit;

    /**
     * 带内置EEPROM的电池出厂使用时间报警参数
     */
    private String productionAgeThreshold;

    /**
     * 带内置EEPROM的电池使用时间报警参数，时间格式：YY,YY
     */
    private String useAgeThreshold;

    /**
     * 固件版本号
     */
    private String otaVersion;


    /**
     * 电池满电续航时间，单位毫秒
     */
    private Long fullBatteryLifeTime;


    /**
     * 完成适配器检测的时间点的时间戳
     */
    private Long adapterDetectTimestamp;

    /**
     * "适配器状态
     * 1:detecting: 检测中
     * 2:normal: 功率正常
     * 3:underload: 功率较低"
     */
    private String adapterDetectState;

    /**
     * 此次检测到的充电时长，单位分钟，当没有测出值时，字段值为'-1'。
     */
    private Long adapterDetectChargeTime;

}