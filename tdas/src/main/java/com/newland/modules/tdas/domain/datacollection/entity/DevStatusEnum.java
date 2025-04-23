package com.newland.modules.tdas.domain.datacollection.entity;


public enum DevStatusEnum {
    power_operation_counts	("开关机次数", "IntegerFmt",0),
    print_miters_counts	("print_meters_counts","打印米数（毫米）", "IntegerFmt",0),
    software_attack_counts("软件安全攻击次数", "IntegerFmt",0),
    software_attack_time	("软件安全攻击时间", "EpochSecondFmt", 0),
    hardware_attack_counts	("硬件安全攻击次数", "IntegerFmt",0),
    hardware_attack_time	("硬件安全攻击时间", "EpochSecondFmt",0),
    usb_operation_counts	("usb拔插次数", "IntegerFmt", 0),
    storage_available	("存储器剩余容量（字节）", "LongFmt",0),
    storate_brush_counts("存储器擦写总次数", "IntegerFmt", 0),
    powerbutton_pressed_counts("电源键按键次数", "IntegerFmt", 0),
    screen_touched_counts("触摸屏点击次数", "IntegerFmt", 0),
    camera_opened_counts("摄像头打开次数", "IntegerFmt", 0),
    battery_operation_counts("充电总次数", "IntegerFmt", 0),
    imei("imei/meid", "SimpleStringFmt", 15),
    wifi_status	("wifi状态", "SimpleStringFmt", 5),
    ssid("wifi热点名称", "SimpleStringFmt", 16),
    bluetooth_status("蓝牙状态", "SimpleStringFmt", 5),
    customer_id("行业标志", "SimpleStringFmt", 16),
    lat_lng("经纬度信息", "LatLngFmt", 25),
    hardware_config("硬件配置码", "SimpleStringFmt", 132),
    hardware_id("硬件识别码", "SimpleStringFmt", 12),
    basebank_version("基带版本", "SimpleStringFmt", 12),
    secure_app_version("安全模块应用版本", "SimpleStringFmt", 18),
    secure_fw_version("安全模块固件版本", "SimpleStringFmt", 14),
    secure_boot_version("安全模块boot版本", "SimpleStringFmt", 20),
    sys_fw_id("系统固件识别码", "SimpleStringFmt", 12),
    device_manufacturer("厂家信息", "SimpleStringFmt", 12),
    camera_back_model("后置摄像头型号", "SimpleStringFmt", 12),
    camera_front_model("前置摄像头型号", "SimpleStringFmt", 12),
    device_lock_status("终端锁定状态", "SimpleStringFmt", 12),
    device_screen_timeout("屏幕休眠时间(毫秒)", "IntegerFmt", 0),
    device_on_time("本次开机时间点","EpochSecondFmt",0),
    device_up_time("累计开机时长", "SimpleStringFmt",12),
    battery_available("电池电量", "SimpleStringFmt", 3),
    online_status("推送在线状态","PushOnlineStatusFmt",0),
    device_model("终端型号", "SimpleStringFmt", 16)
            ;

    private String desc;
    private String format;
    private int maxLength;
    private String key; // 数据库对应的字段，纠正上送字段和数据库表命名不匹配的情况

    DevStatusEnum(String desc, String format, int maxLength) {
        this.desc = desc;
        this.format = format;
        this.maxLength = maxLength;
        this.key = name();
    }
    DevStatusEnum(String key, String desc, String format, int maxLength) {
        this.desc = desc;
        this.format = format;
        this.maxLength = maxLength;
        this.key = key;
    }


    public static DevStatusEnum getEnum(String key){
        for (DevStatusEnum enumConstant : DevStatusEnum.class.getEnumConstants()) {
            if(enumConstant.name().equalsIgnoreCase(key)){
                return enumConstant;
            }
        }
        return null;
    }

    public String getFormat() {
        return format;
    }

    public int getMaxLength() {
        return maxLength;
    }
}
