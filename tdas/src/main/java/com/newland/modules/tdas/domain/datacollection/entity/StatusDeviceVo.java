package com.newland.modules.tdas.domain.datacollection.entity;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.entity.annotation.DevStatusAnnotation;
import com.newland.modules.tdas.domain.datacollection.entity.format.*;
import lombok.Data;
import org.apache.tomcat.util.buf.HexUtils;
import org.fty.web.base.util.StringUtils;
import tk.mybatis.mapper.annotation.KeySql;
import tk.mybatis.mapper.code.IdentityDialect;
import tk.mybatis.mapper.util.StringUtil;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;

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
     * imei2
     */
    private String imei2;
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
     * sim卡序列号
     */
    private String simCardSn2;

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
    private Long wifiTraffic;
    /**
     * 当月流量使用量
     */
    private Long cellularTraffic;

    /**
     * SIM卡卡槽状态
     */
    private String simSlotStatus;

    /**
     * SIM卡卡槽状态
     */
    private String simSlotStatus2;

    /**
     * sim卡运营商
     */
    private String simOperatorId;

    /**
     * sim卡运营商
     */
    private String simOperatorId2;
    /**
     * sim卡信号强度
     */
    private String simSignalStrength;

    /**
     * sim卡信号强度
     */
    private String simSignalStrength2;
    /**
     * sim 卡号码
     */
    private String simNum;

    /**
     * sim 卡号码
     */
    private String simNum2;


    /**
     * 当月WIFI使用量
     */
    private Long trafficWifi;
    /**
     * 当月流量使用量
     */
    private Long trafficCellular;

    /**
     * 打印机状态
     */
    private Integer printerStatus;
    /**
     * 充电状态
     */
    private Integer chargeStatus;

    private Integer batteryHealth;

    private String batteryProductionDate;

    private Integer batteryQuality;

    private String batterySn;

    private Long batteryCycles;
    // 电池更换日期
    private Long batteryReplaceDate;

    private Integer batteryVerifiedState;
    // 平均信号强度
    private Double avgSimSignal;

    public String getSsid() {
        String ssid = this.ssid;
        //wifi信号可能有特殊字符，进行特殊处理
        if(this.ssid != null && StringUtils.isNotBlank(this.ssid)){
            try {
              ssid = new String(HexUtils.fromHexString(this.ssid));
            }catch (Exception e){

            }
        }
        return ssid;
    }
    public String getSimCardSn(){
        //兼容旧版的sim卡序列号格式转化成统一的将[89860490192080440761, 89860490192080441458] 转成 89860490192080440761|89860490192080441458
        String simCardSn = this.simCardSn;
        if(StringUtils.isNotBlank(simCardSn) && simCardSn.indexOf('[') >= 0){
            simCardSn = simCardSn.substring(1,simCardSn.length() -1);
            if(simCardSn.indexOf(',') >= 0){
                simCardSn = simCardSn.replaceAll(", ","|");
            }
            return simCardSn;
        }
        return Const.concatSimInfo(this.simCardSn,this.simCardSn2);
    }

    public String getImei(){
        return Const.concatSimInfo(this.imei,this.imei2);
    }

    public String getSimNum(){
        return Const.concatSimInfo(this.simNum,this.simNum2);
    }

    public String getSimOperatorId(){
        return Const.concatSimInfo(this.simOperatorId,this.simOperatorId2);
    }

    public String getSimSignalStrength(){
        return Const.concatSimInfo(this.simSignalStrength,this.simSignalStrength2);
    }

    public String getSimSlotStatus(){
        return Const.concatSimInfo(this.simSlotStatus,this.simSlotStatus2);
    }

}
