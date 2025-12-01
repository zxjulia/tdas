package com.newland.modules.tdasapi.dto;

import lombok.Data;

@Data
public class DeviceRuntimeDto {

    private String devSn;

    private String oid;

    /**
     * language
     * 语言
     */
    private String language;
    /**
     * sleep time
     * 休眠时间
     */
    private String sleepTime;
    /**
     * time zone
     * 时区
     */
    private String timeZone;
    /**
     * area code for time zone, such as Asia/Shanghai
     */
    private String areaCode;
    /**
     * location
     * 当前地址
     */
    private String location;
    /**
     * input methods
     * 当前输入法
     */
    private String inputMethods;
    /**
     * screen brightness
     * 屏幕亮度
     */
    private String screenBrightness;
    /**
     * secondary screen brightness
     * 副屏亮度
     */
    private String secondaryScreenBrightness;
    /**
     * bluetooth switch
     * 蓝牙开关
     */
    private String bluetoothSwitch;
    /**
     * gps switch
     * GPS开关
     */
    private String gpsSwitch;
    /**
     * media volume
     * 媒体音量
     */
    private String mediaVolume;
    /**
     * ring volume
     * 铃声音量
     */
    private String ringVolume;
    /**
     * mag card switch
     * 刷卡开关
     */
    private String magCardSwitch;
    /**
     * ic card switch
     * 接触卡开关
     */
    private String icCardSwitch;
    /**
     *
     * 非接开关
     */
    private String rfCardSwitch;
    /**
     * print switch
     * 打印开关
     */
    private String printSwitch;
    /**
     * WIFI switch
     * WIFI开关
     */
    private String wifiSwitch;
    /**
     * WIFI的ssid
     */
    private String wifiSsid;
    /**
     * 移动网络开关
     */
    private String cellularNetworksSwitch;
    /**
     * 是否充电中
     */
    private String isCharge;
    /**
     * 当前电压
     */
    private String currentVoltage;
    /**
     * 当前电量
     */
    private String batteryAllowance;
    /**
     * 当前网络类型
     */
    private String networkType;
    /**
     * 平均下载速度
     */
    private String downloadSpeed;
    /**
     * 移动网络信号强度
     */
    private String signalStrength;
    /**
     * 已用存储
     */
    private String usedStorage;
    /**
     * 总存储
     */
    private String totalStorage;
    /**
     * 已用内存
     */
    private String usedMemory;
    /**
     * 总内存
     */
    private String totalMemory;
    /**
     * USB HOST开关状态
     */
    private String usbHostSwitch;
    /**
     * 打印机当前状态
     */
    private String printerStatus;
    /**
     * 开机时间
     */
    private String bootTime;
    /**
     * 本次开机累计时长
     */
    private String upTime;
    /**
     * 推送服务连接状态
     */
    private String pushServiceConnectStatus;
    /**
     * 当前网络APN的name
     */
    private String apnName;
    /**
     * 当前网络APN的apn
     */
    private String apnApn;
    /**
     * 当前网络APN的mnc
     */
    private String apnMnc;
    /**
     * 当前网络APN的mcc
     */
    private String apnMcc;
    /**
     * 当前网络APN的Type
     */
    private String apnType;
    /**
     * 当前不可卸载的应用列表
     */
    private String notUninstallApps;
    /**
     * 当前不可强制停止的应用列表
     */
    private String notForcedStopApps;
    /**
     * List of current domination apps
     * 当前霸屏应用列表
     */
    private String occupyScreenApps;
    /**
     * Current CPU usage
     * 当前CPU使用率
     */
    private String cpuUsage;
    /**
     * Whether the current status bar can be pulled down
     * 当前状态栏是否可下拉
     */
    private String isStatusBarExpandable;

    /**
     * status bar switch
     * 状态栏开关
     */
    private String statusBarSwitch;

    /**
     * upload time
     */
    private Long uploadTime;

    private String wifiSignalStrength;

    private String mobileSignalLevel;

    private String wifiSignalLevel;

    /**
     * 代理
     */
    private String apnProxy;
    /**
     * 端口
     */
    private String apnPort;
    /**
     * 用户名
     */
    private String apnUsername;
    /**
     * 密码
     */
    private String apnPassword;
    /**
     * 服务器
     */
    private String apnServer;
    /**
     * 多媒体信息服务中心地址
     */
    private String apnMmsc;
    /**
     * 彩信代理
     */
    private String apnMmsproxy;
    /**
     * 彩信代理端口
     */
    private String apnMmsport;
    /**
     * 身份验证类型
     */
    private String apnAuthtype;
    /**
     * apn协议
     */
    private String apnProtocol;
    /**
     * apn漫游协议
     */
    private String apnRoamingprotocol;
    /**
     * 承载系统
     */
    private String apnBearer;
    /**
     * 虚拟运营商类型
     */
    private String apnMvnotype;

    /**
     * 虚拟运营商值
     */
    private String apnMvnomatchdata;

    /**
     * SIM卡序列号
     */
    private String simCardSN;

    /**
     * 设备是否支持远程桌面
     * 1：支持
     * -1：不支持，固件不支持远程桌面
     * -2：不支持，固件支持但没安装远程桌面客户端
     * -3：不支持，已安装的远程桌面客户端版本过低
     */
    private String supportFlyDesk;

    /**
     * 经纬度
     */
    private String latLng;

    /**
     * 媒体音量最大值
     */
    private String maxMediaVolume;

    /**
     * 铃声音量最大值
     */
    private String maxRingVolume;

    /**
     * 0：设备未休眠，1：设备休眠
     */
    private String sleepStatus;

    private String hotspotMenuSwitch;

    private String wifiConnectedList;

    private String batteryProtectionInfo;

    /**
     * 以太网开关 0-开启 1-关闭
     */
    private String ethernetSwitch;

    /**
     * wifi的网络配置
     */
    private String wifiNetConfigDto;

    /**
     * 以太网的网络配置
     */
    private String netConfigDto;

    /**
     * 是否自动同步时间
     */
    private Integer autoTimeSwitch;

    /**
     * 是否自动同步时区
     */
    private Integer autoTimeZoneSwitch;



    private String systemConfiguration;
}
