package com.newland.modules.tdasapi.entity;

import lombok.Data;

@Data
public class StatusDeviceVo {

    private Long id;


    private String oid;
    private String devSn;
    private Long updEpochsecond;

    /**
     * 开关机次数
     */
    private Integer powerOperationCounts;

    /**
     * 打印米数（毫米）
     */
    private Integer printMetersCounts;

    /**
     * 软件安全攻击次数
     */
    private Integer softwareAttackCounts;

    /**
     * 软件安全攻击时间
     */
    private Long softwareAttackTime;

    /**
     * 硬件安全攻击次数
     */
    private Integer hardwareAttackCounts;

    /**
     * 硬件安全攻击时间
     */
    private Long hardwareAttackTime;

    /**
     * usb拔插次数
     */
    private Integer usbOperationCounts;

    /**
     * 存储器剩余容量(Byte)
     */
    private Long storageAvailable;

    /**
     * 存储器总容量(Byte)
     */
    private Long storageTotal;

    /**
     * 存储器擦写总次数
     */
    private Integer storageBrushCounts;

    /**
     * 电源键按键次数
     */
    private Integer powerbuttonPressedCounts;

    /**
     * 触摸屏点击次数
     */
    private Integer screenTouchedCounts;

    /**
     * 摄像头打开次数
     */
    private Integer cameraOpenedCounts;

    /**
     * 充电总次数
     */
    private Integer batteryOperationCounts;
    /**
     * imei
     */
    private String imei;
    /**
     * wifi状态
     */
    private String wifiStatus;
    /**
     * wifi热点名称
     */
    private String ssid;
    /**
     * 蓝牙状态
     */
    private String bluetoothStatus;
    /**
     * 行业标志
     */
    private String customerId;
    /**
     * 经纬度信息
     */
    private String latLng;

    /**
     * 硬件配置码
     */
    private String hardwareConfig;

    /**
     * 硬件识别码
     */
    private String hardwareId;

    /**
     * 基带版本
     */
    private String basebankVersion;

    /**
     * 安全模块应用版本
     */
    private String secureAppVersion;

    /**
     * 安全模块固件版本
     */
    private String secureFwVersion;

    /**
     * 安全模块boot版本
     */
    private String secureBootVersion;

    /**
     * 系统固件识别码
     */
    private String sysFwId;

    /**
     * 厂家信息
     */
    private String deviceManufacturer;

    /**
     * 后置摄像头型号
     */
    private String cameraBackModel;

    /**
     * 前置摄像头型号
     */
    private String cameraFrontModel;

    /**
     * 终端锁定状态
     */
    private String deviceLockStatus;

    /**
     * 屏幕休眠时间
     */
    private Integer deviceScreenTimeout;

    /**
     * 本次开机时间点
     */
    private Long deviceOnTime;

    /**
     * 本次开机时间点
     */
    private String deviceOnTimeStr;

    /**
     * 本次累计开机时长
     */
    private String deviceUpTime;

    /**
     * 电池电量
     */
    private String batteryAvailable;

    /**
     * 网络类型
     */
    private Integer networkType;

    /**
     * 推送在线状态
     */
    private Byte onlineStatus;

    /**
     * 终端型号
     */
    private String deviceModel;

    /**
     * 插卡次数
     */
    private Integer contactCount;

    /**
     * 刷卡次数
     */
    private Integer swipeCount;

    /**
     * 挥卡次数
     */
    private Integer contactlessCount;

    /**
     * 终端时区
     */
    private String timeZone;

    /**
     * sim卡序列号
     */
    private String simCardSn;

    /**
     * 终端默认的APN
     */
    private String defaultApn;

    /**
     * IP v4
     */
    private String networkIpv4;

    /**
     * 当月WIFI使用量
     */
    private Long trafficWifi;
    /**
     * 当月流量使用量
     */
    private Long trafficCellular;

    /**
     * SIM卡卡槽状态
     */
    private String simSlotStatus;

    /**
     * sim卡运营商
     */
    private String simOperatorId;
    /**
     * sim卡信号强度
     */
    private String simSignalStrength;
    /**
     * sim 卡号码
     */
    private String simNum;

    /**
     * 打印机状态
     */
    private Integer printerStatus;
    /**
     * 充电状态
     */
    private Integer chargeStatus;
    /**
     * 电池健康度
     */
    private Integer batteryHealth;
    /**
     * 电池生产日期
     */
    private String batteryProductionDate;
    /**
     * 电池是否正品 0 否 1 是
     */
    private Integer batteryQuality;
    /**
     * 电池 SN 号
     */
    private String batterySn;
    /**
     * 电池充放电次数(电池循环次数)
     */
    private Long batteryCycles;
    /**
     * 电池更换日期
     */
    private Long batteryReplaceDate;

    /**
     * 是否支持电池加密 0 否 1 是
     */
    private Integer batteryVerifiedState;
    // 平均信号强度
    private Double avgSimSignal;
}
