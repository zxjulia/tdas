package com.newland.modules.tdas.domain.datacollection.model;

import com.newland.modules.tdas.domain.datacollection.entity.annotation.DevStatusAnnotation;
import com.newland.modules.tdas.domain.datacollection.entity.format.*;
import lombok.Data;
import org.fty.web.base.util.StringUtils;
import tk.mybatis.mapper.annotation.KeySql;
import tk.mybatis.mapper.code.IdentityDialect;

import javax.persistence.*;

@Table(name = "t_status_device")
@Data
public class StatusDevice {

    @Id
    @KeySql(dialect = IdentityDialect.MYSQL)
    @Column(name = "id")
    private Long id;

    @Column(name = "oid")
    private String oid;

    @Column(name = "org_id")
    private Long orgId;
    @Column(name = "dev_sn")
    private String devSn;
    @Column(name = "upd_epochsecond")
    private Long updEpochsecond = 0L;

    @Column(name = "power_operation_counts")
    @DevStatusAnnotation(uploadItem = "power_operation_counts", desc = "开关机次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer powerOperationCounts = 0;

    @Column(name = "print_meters_counts")
    @DevStatusAnnotation(uploadItem = "print_miters_counts", desc = "打印米数（毫米）",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer printMetersCounts = 0;

    @Column(name = "software_attack_counts")
    @DevStatusAnnotation(uploadItem = "software_attack_counts", desc = "软件安全攻击次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer softwareAttackCounts = 0;

    @Column(name = "software_attack_time")
    @DevStatusAnnotation(uploadItem = "software_attack_time", desc = "软件安全攻击时间",
            formatter = EpochSecondFmt.class, maxLen = 0)
    private Long softwareAttackTime = 0L;

    @Column(name = "hardware_attack_counts")
    @DevStatusAnnotation(uploadItem = "hardware_attack_counts", desc = "硬件安全攻击次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer hardwareAttackCounts = 0;

    @Column(name = "hardware_attack_time")
    @DevStatusAnnotation(uploadItem = "hardware_attack_time", desc = "硬件安全攻击时间",
            formatter = EpochSecondFmt.class, maxLen = 0)
    private Long hardwareAttackTime = 0L;

    @Column(name = "usb_operation_counts")
    @DevStatusAnnotation(uploadItem = "usb_operation_counts", desc = "usb拔插次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer usbOperationCounts = 0;

    @Column(name = "storage_available")
    @DevStatusAnnotation(uploadItem = "storage_available", desc = "存储器剩余容量(Byte)",
            formatter = LongFmt.class, maxLen = 0)
    private Long storageAvailable = 0L;

    @Column(name = "storage_total")
    @DevStatusAnnotation(uploadItem = "STORAGE_TOTAL", desc = "存储器总容量(Byte)",
            formatter = LongFmt.class, maxLen = 0)
    private Long storageTotal = 0L;

    @Column(name = "storage_brush_counts")
    @DevStatusAnnotation(uploadItem = "storate_brush_counts", desc = "存储器擦写总次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer storageBrushCounts = 0;

    @Column(name = "powerbutton_pressed_counts")
    @DevStatusAnnotation(uploadItem = "powerbutton_pressed_counts", desc = "电源键按键次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer powerbuttonPressedCounts = 0;

    @Column(name = "screen_touched_counts")
    @DevStatusAnnotation(uploadItem = "screen_touched_counts", desc = "触摸屏点击次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer screenTouchedCounts;

    @Column(name = "camera_opened_counts")
    @DevStatusAnnotation(uploadItem = "camera_opened_counts", desc = "摄像头打开次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer cameraOpenedCounts = 0;

    @Column(name = "battery_operation_counts")
    @DevStatusAnnotation(uploadItem = "battery_operation_counts", desc = "充电总次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer batteryOperationCounts = 0;

    @Column(name = "imei")
    @DevStatusAnnotation(uploadItem = "imei", desc = "imei",
            formatter = SimpleStringFmt.class, maxLen = 64)
    private String imei;

    @Column(name = "imei2")
    private String imei2;

    @Column(name = "wifi_status")
    @DevStatusAnnotation(uploadItem = "wifi_status", desc = "wifi状态",
            formatter = SimpleStringFmt.class, maxLen = 5)
    private String wifiStatus;

    //wifi信号可能有特殊字符，进行特殊处理
    @Column(name = "ssid")
    @DevStatusAnnotation(uploadItem = "ssid", desc = "wifi热点名称",
            formatter = SimpleStringFmt.class, maxLen = 16)
    private String ssid;

    @Column(name = "bluetooth_status")
    @DevStatusAnnotation(uploadItem = "bluetooth_status", desc = "蓝牙状态",
            formatter = SimpleStringFmt.class, maxLen = 5)
    private String bluetoothStatus;

    @Column(name = "customer_id")
    @DevStatusAnnotation(uploadItem = "customer_id", desc = "行业标志",
            formatter = SimpleStringFmt.class, maxLen = 16)
    private String customerId;

    //传入{lat:xxxx, lng:yyyyy}, 存储： 纬度,经度
    @Column(name = "lat_lng")
    @DevStatusAnnotation(uploadItem = "lat_lng", desc = "经纬度信息",
            formatter = LatLngFmt.class, maxLen = 16)
    private String latLng;

    @Column(name = "location_id")
    @DevStatusAnnotation(uploadItem = "location_id", desc = "定位ID",
            formatter = SimpleStringFmt.class, maxLen = 256)
    private String locationId;

    @Column(name = "location_source")
    private String locationSource;

    @Column(name = "hardware_config")
    @DevStatusAnnotation(uploadItem = "hardware_config", desc = "硬件配置码",
            formatter = SimpleStringFmt.class, maxLen = 132)
    private String hardwareConfig;

    @Column(name = "hardware_id")
    @DevStatusAnnotation(uploadItem = "hardware_id", desc = "硬件识别码",
            formatter = SimpleStringFmt.class, maxLen = 12)
    private String hardwareId;

    @Column(name = "basebank_version")
    @DevStatusAnnotation(uploadItem = "basebank_version", desc = "基带版本",
            formatter = SimpleStringFmt.class, maxLen = 32)
    private String basebankVersion;

    @Column(name = "secure_app_version")
    @DevStatusAnnotation(uploadItem = "secure_app_version", desc = "安全模块应用版本",
            formatter = SimpleStringFmt.class, maxLen = 18)
    private String secureAppVersion;

    @Column(name = "secure_fw_version")
    @DevStatusAnnotation(uploadItem = "secure_fw_version", desc = "安全模块固件版本",
            formatter = SimpleStringFmt.class, maxLen = 32)
    private String secureFwVersion;

    @Column(name = "secure_boot_version")
    @DevStatusAnnotation(uploadItem = "secure_boot_version", desc = "安全模块boot版本",
            formatter = SimpleStringFmt.class, maxLen = 20)
    private String secureBootVersion;

    @Column(name = "sys_fw_id")
    @DevStatusAnnotation(uploadItem = "sys_fw_id", desc = "系统固件识别码",
            formatter = SimpleStringFmt.class, maxLen = 12)
    private String sysFwId;

    @Column(name = "device_manufacturer")
    @DevStatusAnnotation(uploadItem = "device_manufacturer", desc = "厂家信息",
            formatter = SimpleStringFmt.class, maxLen = 12)
    private String deviceManufacturer;

    @Column(name = "camera_back_model")
    @DevStatusAnnotation(uploadItem = "camera_back_model", desc = "后置摄像头型号",
            formatter = SimpleStringFmt.class, maxLen = 12)
    private String cameraBackModel;

    @Column(name = "camera_front_model")
    @DevStatusAnnotation(uploadItem = "camera_front_model", desc = "前置摄像头型号",
            formatter = SimpleStringFmt.class, maxLen = 12)
    private String cameraFrontModel;

    @Column(name = "device_lock_status")
    @DevStatusAnnotation(uploadItem = "device_lock_status", desc = "终端锁定状态",
            formatter = SimpleStringFmt.class, maxLen = 12)
    private String deviceLockStatus;

    @Column(name = "device_screen_timeout")
    @DevStatusAnnotation(uploadItem = "device_screen_timeout", desc = "屏幕休眠时间(ms)",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer deviceScreenTimeout;

    @Column(name = "device_on_time_str")
    @DevStatusAnnotation(uploadItem = "device_on_time", desc = "本次开机时间点",
            formatter = SimpleStringFmt.class, maxLen = 14)
    private String deviceOnTimeStr;

    @Column(name = "device_on_time")
    @DevStatusAnnotation(uploadItem = "device_on_time_utc", desc = "本次开机时间点",
            formatter = LongFmt.class, maxLen = 0)
    private Long deviceOnTime;

    @Column(name = "device_up_time")
    @DevStatusAnnotation(uploadItem = "device_up_time", desc = "本次累计开机时长",
            formatter = SimpleStringFmt.class, maxLen = 12)
    private String deviceUpTime;

    @Column(name = "battery_available")
    @DevStatusAnnotation(uploadItem = "battery_available", desc = "电池电量",
            formatter = SimpleStringFmt.class, maxLen = 3)
    private String batteryAvailable;

    @Column(name = "network_type")
    @DevStatusAnnotation(uploadItem = "network_type", desc = "网络类型",
            formatter = IntegerFmt.class, maxLen = 3)
    private Integer networkType;


    @Column(name = "device_model")
    @DevStatusAnnotation(uploadItem = "device_model", desc = "终端型号",
            formatter = SimpleStringFmt.class, maxLen = 16)
    private String deviceModel;

    @Column(name = "contact_count")
    @DevStatusAnnotation(uploadItem = "card_contact_counts", desc = "插卡次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer contactCount = 0;

    @Column(name = "swipe_count")
    @DevStatusAnnotation(uploadItem = "card_swip_counts", desc = "刷卡次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer swipeCount = 0;

    @Column(name = "contactless_count")
    @DevStatusAnnotation(uploadItem = "card_contactless_counts", desc = "挥卡次数",
            formatter = IntegerFmt.class, maxLen = 0)
    private Integer contactlessCount = 0;


    @Column(name = "time_zone")
    @DevStatusAnnotation(uploadItem = "device_timezone", desc = "终端时区",
            formatter = SimpleStringFmt.class, maxLen = 16)
    private String timeZone;
    // 终端当前的 卡序列号
    @Column(name = "sim_card_sn")
    @DevStatusAnnotation(uploadItem = "sim_card_sn", desc = "sim卡序列号",
            formatter = SimpleStringFmt.class, maxLen = 64)
    private String simCardSn;
    // 终端当前的 卡序列号
    @Column(name = "sim_card_sn2")
    private String simCardSn2;
    // 库里面旧的卡序列号
    @Transient
    private String oldSimCardSn;
    // 终端当前实际的 apn
    @Column(name = "default_apn")
    @DevStatusAnnotation(uploadItem = "default_apn", desc = "终端默认的APN",
            formatter = SimpleStringFmt.class, maxLen = 64)
    private String defaultApn;
    // 库里面旧的 apn
    @Transient
    private String oldDefaultApn;

    @Column(name = "network_ipv4")
    @DevStatusAnnotation(uploadItem = "network_ipv4", desc = "IP v4",
            formatter = SimpleStringFmt.class, maxLen = 64)
    private String networkIpv4;

    @Column(name = "sim_slot_status")
    @DevStatusAnnotation(uploadItem = "sim_slot_status", desc = "SIM卡卡槽状态",
            formatter = SimpleStringFmt.class, maxLen = 8)
    private String simSlotStatus;
    @Column(name = "sim_slot_status2")
    private String simSlotStatus2;
    @Column(name = "sim_operator_id")
    @DevStatusAnnotation(uploadItem = "sim_operator_id", desc = "SIM卡运营商",
            formatter = SimpleStringFmt.class, maxLen = 8)
    private String simOperatorId;
    @Column(name = "sim_operator_id2")
    private String simOperatorId2;
    @Column(name = "sim_signal_strength")
    @DevStatusAnnotation(uploadItem = "sim_signal_strength", desc = "SIM卡信号强度",
            formatter = SimpleStringFmt.class, maxLen = 8)
    private String simSignalStrength;
    @Column(name = "sim_signal_strength2")
    private String simSignalStrength2;
    /**
     * sim 卡电话号码
     */
    @Column(name = "sim_num")
    private String simNum;
    /**
     * sim 卡电话号码
     */
    @Column(name = "sim_num2")
    private String simNum2;

    @Column(name = "printer_status")
    @DevStatusAnnotation(uploadItem = "printer_status", desc = "打印机状态",
            formatter = SimpleStringFmt.class, maxLen = 20)
    private String printerStatus;

    @Column(name = "charge_status")
    @DevStatusAnnotation(uploadItem = "charge_status", desc = "充电状态",
            formatter = IntegerFmt.class, maxLen = 8)
    private Integer chargeStatus;

    @Column(name = "battery_health")
    @DevStatusAnnotation(uploadItem = "battery_health", desc = "电池健康度",
            formatter = IntegerFmt.class, maxLen = 4)
    private Integer batteryHealth;

    @Column(name = "battery_production_date")
    @DevStatusAnnotation(uploadItem = "battery_production_date", desc = "电池生产日期",
            formatter = SimpleStringFmt.class, maxLen = 13)
    private String batteryProductionDate;

    @Column(name = "battery_quality")
    @DevStatusAnnotation(uploadItem = "battery_quality", desc = "电池是否正品",
            formatter = IntegerFmt.class, maxLen = 1)
    private Integer batteryQuality;

    @Column(name = "battery_sn")
    @DevStatusAnnotation(uploadItem = "battery_sn", desc = "电池SN",
            formatter = SimpleStringFmt.class, maxLen = 32)
    private String batterySn;

    @Column(name = "battery_cycles")
    @DevStatusAnnotation(uploadItem = "battery_cycles", desc = "电池循环次数",
            formatter = IntegerFmt.class, maxLen = 10)
    private Integer batteryCycles;
    // 电池更换日期
    @Column(name = "battery_replace_date")
    private Long batteryReplaceDate;

    @Column(name = "battery_verified_state")
    @DevStatusAnnotation(uploadItem = "battery_verified_state", desc = "是否支持电池加密",
            formatter = IntegerFmt.class, maxLen = 1)
    private Integer batteryVerifiedState;


    @Column(name = "device_name")
    @DevStatusAnnotation(uploadItem = "device_name", desc = "昵称",
            formatter = SimpleStringFmt.class, maxLen = 128)
    private String deviceName;


    @Column(name = "build_serial")
    @DevStatusAnnotation(uploadItem = "build_serial", desc = "序列号",
            formatter = SimpleStringFmt.class, maxLen = 64)
    private String buildSerial;


    @Column(name = "adb_enabled")
    @DevStatusAnnotation(uploadItem = "adb_enabled", desc = "已启用android调试桥",
            formatter = IntegerFmt.class, maxLen = 8)
    private Integer adbEnabled;


    @Column(name = "build_manufacturer")
    @DevStatusAnnotation(uploadItem = "build_manufacturer", desc = "品牌",
            formatter = SimpleStringFmt.class, maxLen = 64)
    private String buildManufacturer;


    @Column(name = "os_version")
    @DevStatusAnnotation(uploadItem = "os_version", desc = "已启用android调试桥",
            formatter = SimpleStringFmt.class, maxLen = 32)
    private String osVersion;

    @Column(name = "admin_app")
    @DevStatusAnnotation(uploadItem = "admin_app", desc = "有管理员权限的应用",
        formatter = SimpleStringFmt.class, maxLen = 256)
    private String adminApp;

    @Column(name = "security_patch")
    @DevStatusAnnotation(uploadItem = "security_patch", desc = "ROOT状态",
        formatter = SimpleStringFmt.class, maxLen = 16)
    private String securityPatch;

    @Column(name = "root_status")
    @DevStatusAnnotation(uploadItem = "root_status", desc = "ROOT状态",
            formatter = IntegerFmt.class, maxLen = 8)
    private Integer rootStatus;


    @Column(name = "wifi_connected_ip")
    private String wifiConnectedIp;

    @Column(name = "wifi_connected_mac")
    private String wifiConnectedMac;


    /**
     * 开发者模式
     *  0：正常模式（生产机）
     *  1：开发者模式（测试机）
     */
    @Column(name="developer_mode")
    @DevStatusAnnotation(uploadItem = "developer_mode", desc = "开发者模式",
        formatter = IntegerFmt.class, maxLen = 8)
    private Integer developerMode;

    /**
     * 安全触发状态
     */
    @Column(name="security_tamper_status")
    @DevStatusAnnotation(uploadItem = "security_tamper_status", desc = "安全触发状态",
        formatter = IntegerFmt.class, maxLen = 8)
    private Integer securityTamperStatus;

    /**
     * 安全触发原因
     */
    @Column(name="security_tamper_reason")
    @DevStatusAnnotation(uploadItem = "security_tamper_reason", desc = "安全触发原因",
        formatter = SimpleStringFmt.class, maxLen = 64)
    private String securityTamperReason;

    /**
     * 最后一次有效的GPS时间
     */
    @Column(name="last_valid_gps_time")
    private Long lastValidGpsTime;

    /**
     * GPS状态 1:正常 0:异常
     */
    @Column(name="gps_status")
    private Integer gpsStatus;


    private boolean locationFromStation;

    @Transient
    private Long lastUpdateTime;

    // 在保存前截取
    @PrePersist
    @PreUpdate
    public void trimFields() {
        SimpleStringFmt simpleStringFmt = new SimpleStringFmt();
        this.imei = simpleStringFmt.format(imei, 32);
        this.imei2 = simpleStringFmt.format(imei2, 32);
        this.simCardSn = simpleStringFmt.format(simCardSn, 32);
        this.simCardSn2 = simpleStringFmt.format(simCardSn2, 32);
        this.simNum = simpleStringFmt.format(simNum, 32);
        this.simNum2= simpleStringFmt.format(simNum2, 32);
        this.wifiConnectedIp= simpleStringFmt.format(wifiConnectedIp, 64);
        this.wifiConnectedMac= simpleStringFmt.format(wifiConnectedMac, 64);
        this.securityTamperReason = simpleStringFmt.format(securityTamperReason, 64);
    }
}
