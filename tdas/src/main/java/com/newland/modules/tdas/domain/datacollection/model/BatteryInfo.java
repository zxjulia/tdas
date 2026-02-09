package com.newland.modules.tdas.domain.datacollection.model;

import com.newland.modules.tdas.domain.datacollection.entity.annotation.DevStatusAnnotation;
import com.newland.modules.tdas.domain.datacollection.entity.format.FieldLength;
import com.newland.modules.tdas.domain.datacollection.entity.format.IntegerFmt;
import com.newland.modules.tdas.domain.datacollection.entity.format.LongFmt;
import com.newland.modules.tdas.domain.datacollection.entity.format.SimpleStringFmt;
import com.newland.modules.tdas.domain.datacollection.enums.AdapterDetectState;
import lombok.Data;
import org.fty.web.base.util.StringUtils;

import javax.persistence.*;

@Table(name = "`t_battery_info`")
@Data
public class BatteryInfo {
    @Id
    @Column(name = "`battery_info_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long batteryInfoId;

    /**
     * 电池
     */
    @Column(name = "battery_sn",length = 32)
    private String batterySn;
    /**
     * 充放电状态
     */
    @Column(name = "status")
    private Integer status;

    /**
     * 是否充电中
     */
    @Column(name = "`is_charging`")
    private Integer isCharging;

    /**
     * 电池电压
     */
    @Column(name = "`voltage`")
    private Integer voltage;

    /**
     * 判断持续充电；
     */
    @Column(name = "`is_continue_online`")
    private Integer isContinueOnline;

    /**
     * 用户是否设置永不休眠；
        默认值 false。
     */
    @Column(name = "`is_never_sleep`")
    private Integer isNeverSleep;

    /**
     * 带内置EEPROM的电池循环次数；
     */
    @Column(name = "`cycle_count`")
    private Integer cycleCount;

    /**
     * 机构
     */
    @Column(name = "`org_id`")
    private Long orgId;

    /**
     * 运营商oid
     */
    @Column(name = "`oid`",length = 64)
    private String oid;

    @Column(name = "`dev_sn`")
    private String devSn;

    @Column(name = "`dev_tid`")
    private String devTid;

    /**
     * 设备型号
     */
    @Column(name = "`device_model`",length = 16)
    private String deviceModel;

    /**
     * 带内置EEPROM的电池客户开始使用时间；
     */
    @Column(name = "`start_date`")
    private String startDate;

    /**
     * 电池使用时长，当前时间-startTime；
        单位：天；
        默认0x5A5A5A5A。
     */
    @Column(name = "`use_days`")
    private Integer useDays;

    /**
     * 环境温度，数据来源于打印机传感器，打印机冷却后获取作为有效温度，单位摄氏度，默认0x5A5A5A5A。
     */
    @Column(name = "`temperature`")
    private Integer temperature;

    /**
     * 电池内阻；
        默认值 根据dtb配置；
        单位毫欧。
     */
    @Column(name = "`internal_resistance`")
    private Integer internalResistance;

    /**
     * 复充档次；
默认值0x5A5A5A5A；
3：电池复充电量范围110%~120%
2：电池复充电量范围100%~110%
1：电池复充电量范围90%~100%
     */
    @Column(name = "`recharging_level`")
    private Integer rechargingLevel;

    /**
     * 电池健康状态
     */
    @Column(name = "`health_status`")
    private Integer healthStatus;

    /**
     * 死亡原因
     */
    @Column(name = "`red_yellow_reason`")
    private Integer redYellowReason;

    /**
     * 复充档次对应的电量上限线配置。
     */
    @Column(name = "`recharging_level_param`",length = 256)
    private String rechargingLevelParam;

    /**
     * 电池内阻异常报警参数。
     */
    @Column(name = "`warning_internal_resistance_param`",length = 256)
    private String warningInternalResistanceParam;

    /**
     * 充电时间异常报警参数
     */
    @Column(name = "`warning_charging_time_param`",length = 256)
    private String warningChargingTimeParam;

    /**
     * 带内置EEPROM的电池寿命循环次数 黄色警报限制，默认700。
     */
    @Column(name = "`yellow_cycle_count`")
    private Integer yellowCycleCount;

    @Column(name = "`red_cycle_count`")
    private Integer redCycleCount;

    /**
     * 电池过压报警限制，单位mV；
     */
    @Column(name = "`over_voltage_limit`")
    private Integer overVoltageLimit;

    /**
     * 电池安全等级。
     */
    @Column(name = "`security_level`")
    private Integer securityLevel;

    /**
     * 打印温度采集时间间隔，单位分钟，默认60分钟
     */
    @Column(name = "`printer_detect_delay`")
    private Integer printerDetectDelay;

    /**
     * 打印头温度下降等待时间，单位分钟，默认15分钟。
     */
    @Column(name = "`printer_cool_down`")
    private Integer printerCoolDown;

    /**
     * 持续充电限制时间(单位 小时，默认值为72，即3天)
     */
    @Column(name = "`battery_charging_time_limit`")
    private Integer batteryChargingTimeLimit;

    /**
     * 黄色警报弹窗开关
     */
    @Column(name = "`yellow_warning_on`")
    private Integer yellowWarningOn;

    /**
     * 红色警报弹窗开关
0 关闭
1 开启
其他值不做设置；
默认值 0。
     */
    @Column(name = "`red_warning_on`")
    private Integer redWarningOn;

    @Column(name = "`protection_upper_limit`")
    private Integer protectionUpperLimit;

    @Column(name = "`protection_lower_limit`")
    private Integer protectionLowerLimit;

    /**
     * 充电保护是否开启
        0 关闭
        1 开启
        其他值不做设置；
        默认值 0。
     */
    @Column(name = "`is_protection_enabled`")
    private Integer isProtectionEnabled;

    /**
     * 是否红色预警过
     */
    @Column(name = "`red_warned`")
    private Integer redWarned;

    /**
     * 最后一次红色预警时间
     */
    @Column(name = "`red_warned_time`")
    private Long redWarnedTime;

    /**
     * 是否黄色预警过
     */
    @Column(name = "`yellow_warned`")
    private Integer yellowWarned;

    /**
     * 最近一次黄色预警时间
     */
    @Column(name = "`yellow_warned_time`")
    private Long yellowWarnedTime;

    /**
     * 是否正品
     */
    @Column(name = "`BATTERY_QUALITY`")
    private Integer batteryQuality;

    /**
     * 电池电量
     */
    @Column(name = "battery_available")
    private String batteryAvailable;

    /**
     * 充电总次数
     */
    @Column(name = "battery_operation_counts")
    private Integer batteryOperationCounts = 0;

    /**
     * 是否支持电池加密
     */
    @Column(name = "battery_verified_state")
    private Integer batteryVerifiedState;

    /**
     * 电量状态
     */
    @Column(name = "battery_status")
    private Integer batteryStatus;

    /**
     * 电池健康度
     */
    @Column(name = "battery_health")
    private Integer batteryHealth;

    /**
     * 电池生产日期
     */
    @Column(name = "battery_production_date",length = 16)
    private String batteryProductionDate;



    /**
     * 没有触屏调暗屏幕开关
     */
    @Column(name = "screen_power_save_enabled")
    private Integer screenPowerSaveEnabled;

    /**
     * 没有触屏调暗屏幕亮度时间。
     */
    @Column(name = "never_sleep_screen_dim_config")
    private Integer neverSleepScreenDimConfig;

    /**
     * 最大内阻
     */
    @Column(name = "max_resistance")
    private Integer maxResistance;

    /**
     * 最大内阻时间
     */
    @Column(name = "max_resistance_time")
    private Long maxResistanceTime;

    /**
     * 最后一次异常值
     */
    @Column(name = "last_exception_value")
    private Integer lastExceptionValue;

    /**
     * 电池更换模式
     */
    @Column(name = "replace_mode")
    private Integer replaceMode;
    /**
     * 电池一键更换次数
     */
    @Column(name = "one_key_replace_num")
    private Integer oneKeyReplaceNum;

    /**
     * 满充亮屏最大放电电压
     */
    @Column(name = "max_discharge_vol")
    private Integer maxDischargeVol;

    /**
     * 低温容量小充电时间
     */
    @Column(name = "low_temp_charging_time")
    private Integer lowTempChargingTime;

    /**
     * 高温容量小充电时间
     */
    @Column(name = "high_temp_charging_time")
    private Integer highTempChargingTime;

    /**
     * 高低温内阻参数值
     */
    @Column(name = "last_five_resistance",length = 128)
    private String lastFiveResistance;

    /**
     * 充电方式
     */
    @Column(name = "charging_method")
    private Integer chargingMethod;

    /**
     * 压差大异常报警参数
     */
    @Column(name = "volt_err_param",length = 128)
    private String voltErrParam;


    /**
     * 带内置EEPROM的电池出厂使用时间报警参数
     */
    @Column(name = "production_age_threshold",length = 16)
    private String productionAgeThreshold;

    /**
     * 带内置EEPROM的电池使用时间报警参数，时间格式：YY,YY
     */
    @Column(name = "use_age_threshold",length = 16)
    private String useAgeThreshold;

    /**
     * A10电池健康预留区域
     */
    @Column(name = "health_reserve1")
    private Integer healthReserve1;

    /**
     * A10电池健康预留区域
     */
    @Column(name = "health_reserve2")
    private Integer healthReserve2;

    /**
     * A10电池健康预留区域
     */
    @Column(name = "health_reserve3")
    private Integer healthReserve3;

    /**
     * 电池出厂时间，时间格式 yyyy-MM-dd
     *
     */
    @Column(name="battery_factory_start_time",length = 16)
    private String batteryFactoryStartTime;



    /**
     * 电池真实电压
     *
     */
    @Column(name="voltage_now")
    private String voltageNow;


    /**
     * 电池驱动电量
     */
    @Column(name="battery_real_level")
    private String batteryRealLevel;


    /**
     * 电池过压报警限制，单位mAh
     */
    @Column(name="over_curr_limit")
    private Integer overCurrLimit;



    /**
     * 固件版本号
     */
    @Column(name = "ota_version",length = 64)
    private String otaVersion;


    /**
     * 更新时间
     */
    @Column(name = "`upd_time`")
    private Long updTime;

    /**
     * 创建时间
     */
    @Column(name = "`cre_time`")
    private Long creTime;

    /**
     * 电池满电续航时间，单位毫秒
     */
    @Column(name = "full_battery_life_time")
    private Long fullBatteryLifeTime;

    /**
     * 完成适配器检测的时间点的时间戳
     */
    @Column(name = "adapter_detect_timestamp")
    private Long adapterDetectTimestamp;

    /**
     * "适配器状态
     * 1:detecting: 检测中
     * 2:normal: 功率正常
     * 3:underload: 功率较低"
     */
    @Column(name = "adapter_detect_state")
    private Integer adapterDetectState;

    /**
     * 此次检测到的充电时长，单位分钟，当没有测出值时，字段值为'-1'。
     */
    @Column(name = "adapter_detect_charge_time")
    private Long adapterDetectChargeTime;


    /**
     * 电池错误白名单，在白名单里的错误类型只统计不上报RED/YELLOW
     */
    @Column(name = "health_white_list",length = 255)
    private String healthWhiteList;


    /**
     * 电池年龄检测功能开关
     */
    @Column(name = "age_err_enable",length = 16)
    private String ageErrEnable;


    /**
     * 内阻大检测功能开关
     */
    @Column(name = "resistance_err_enable",length = 16)
    private String resistanceErrEnable;

    /**
     * 电池衰减检测功能开关
     */
    @Column(name = "bat_attenuation_enable",length = 16)
    private String batAttenuationEnable;

    /**
     * 压差大检测功能开关
     */
    @Column(name = "volt_diff_err_enable",length = 16)
    private String voltDiffErrEnable;


    /**
     * 电池健康总开关，开关电池健康模块步骤较多为异步操作，可以间隔一秒后获取开关状态
     */
    @Column(name = "health_enable",length = 16)
    private String healthEnable;




}