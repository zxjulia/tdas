package com.newland.modules.tdas.domain.datacollection.model;

import com.newland.modules.tdas.domain.datacollection.dto.DataStallEventDto;
import com.newland.modules.tdas.domain.datacollection.dto.DeviceNetworkStatsDto;
import com.newland.modules.tdas.domain.datacollection.dto.EventItemDto;
import com.newland.modules.tdas.domain.datacollection.dto.ModemAssertEventDto;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import javax.persistence.*;

@Data
@Table(name = "`t_device_network_stats`")
public class DeviceNetworkStats {
    @Id
    @Column(name = "`device_network_stats_id`")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long deviceNetworkStatsId;

    /**
     * 年周
     */
    @Id
    @Column(name = "`year_week`")
    private Integer yearWeek;

    /**
     * 运营商oid
     */
    @Column(name = "`oid`")
    private String oid;

    /**
     * 设备SN
     */
    @Column(name = "`dev_sn`")
    private String devSn;

    /**
     * 设备IMEI
     */
    @Column(name = "`imei`")
    private String imei;

    /**
     * 产品型号
     */
    @Column(name = "`device_model`")
    private String deviceModel;

    /**
     * 模组厂家
     */
    @Column(name = "`module_manufacturer`")
    private String moduleManufacturer;

    /**
     * 模组型号
     */
    @Column(name = "`module_model`")
    private String moduleModel;

    /**
     * 第几年
     */
    @Column(name = "`year_num`")
    private Integer yearNum;

    /**
     * 第几周
     */
    @Column(name = "`week_num`")
    private Integer weekNum;

    /**
     * 基带版本号
     */
    @Column(name = "`baseband`")
    private String baseband;

    /**
     * 开始日期
     */
    @Column(name = "`start_date`")
    private String startDate;

    /**
     * 结束日期
     */
    @Column(name = "`end_date`")
    private String endDate;

    /**
     * 开机总时长(秒)
     */
    @Column(name = "`boot_duration`")
    private Long bootDuration;

    /**
     * SIM卡状态
     */
    @Column(name = "`sim_status`")
    private Byte simStatus;

    /**
     * SIM IMSI
     */
    @Column(name = "`imsi`")
    private String imsi;

    /**
     * SIM ICCID
     */
    @Column(name = "`iccid`")
    private String iccid;

    /**
     * 注册APN名字
     */
    @Column(name = "`apn_name`")
    private String apnName;

    /**
     * 注册上的运营商PLMN
     */
    @Column(name = "`rplmn`")
    private String rplmn;

    /**
     * LTE(4G)驻留时长(秒)
     */
    @Column(name = "`lte_duration`")
    private Integer lteDuration;

    /**
     * UMTS(3G)驻留时长(秒)
     */
    @Column(name = "`umts_duration`")
    private Integer umtsDuration;

    /**
     * GSM(2G)驻留时长(秒)
     */
    @Column(name = "`gsm_duration`")
    private Integer gsmDuration;

    /**
     * 飞行模式时长(秒)
     */
    @Column(name = "`apm_duration`")
    private Integer apmDuration;

    /**
     * LTE(4G)驻留时长占比
     */
    @Column(name = "`lte_ratio`")
    private String lteRatio;

    /**
     * UMTS(3G)驻留时长占比
     */
    @Column(name = "`umts_ratio`")
    private String umtsRatio;

    /**
     * GSM(2G)驻留时长占比
     */
    @Column(name = "`gsm_ratio`")
    private String gsmRatio;

    /**
     * 飞行模式时长占比
     */
    @Column(name = "`apm_ratio`")
    private String apmRatio;

    /**
     * 掉网次数
     */
    @Column(name = "`oos_num`")
    private Integer oosNum = 0;

    /**
     * 掉网MTBF指标
     */
    @Column(name = "`oos_mtbf`")
    private Integer oosMtbf = 0;

    /**
     * DataStall发生次数
     */
    @Column(name = "`data_stall_num`")
    private Integer dataStallNum = 0;

    /**
     * DataStall MTBF
     */
    @Column(name = "`datastall_mtbf`")
    private Integer dataStallMtbf = 0;

    /**
     * DataStall发生次数
     */
    @Column(name = "`modem_assert_mtbf`")
    private Integer modemAssertMtbf = 0;

    /**
     * DataStall MTBF
     */
    @Column(name = "`modem_assert_num`")
    private Integer modemAssertNum = 0;

    /**
     * 创建时间
     */
    @Column(name = "`cre_time`")
    private Long creTime;

    /**
     * 更新时间
     */
    @Column(name = "`upd_time`")
    private Long updTime;

    public DeviceNetworkStats() {
    }

    public DeviceNetworkStats(DeviceNetworkStatsDto deviceNetworkStatsDto) {
        if(deviceNetworkStatsDto != null) {
            BeanUtils.copyProperties(deviceNetworkStatsDto, this);
            if(deviceNetworkStatsDto.getCellularInfoArrays() != null) {
                if (deviceNetworkStatsDto.getCellularInfoArrays().getBasicDeviceSimNetworkInfo() != null) {
                    BeanUtils.copyProperties(deviceNetworkStatsDto.getCellularInfoArrays().getBasicDeviceSimNetworkInfo(), this);
                }
                if (deviceNetworkStatsDto.getCellularInfoArrays().getRegisteredNetworkTechRatio() != null) {
                    BeanUtils.copyProperties(deviceNetworkStatsDto.getCellularInfoArrays().getRegisteredNetworkTechRatio(), this);
                }
                if (deviceNetworkStatsDto.getCellularInfoArrays().getDataStallEvent() != null) {
                    DataStallEventDto dataStallEventDto = deviceNetworkStatsDto.getCellularInfoArrays().getDataStallEvent();

                    Integer dataStallMtbf = dataStallEventDto.getDataStallMtbf();
                    this.dataStallMtbf = (dataStallMtbf != null) ? dataStallMtbf : 0;
                    Integer dataStallNum = dataStallEventDto.getDataStallNum();
                    this.dataStallNum = (dataStallNum != null) ? dataStallNum : 0;
                }
                if (deviceNetworkStatsDto.getCellularInfoArrays().getOosEvent() != null) {
                    BeanUtils.copyProperties(deviceNetworkStatsDto.getCellularInfoArrays().getOosEvent(), this);
                }
                if(deviceNetworkStatsDto.getCellularInfoArrays().getModemAssertEvent()!= null){
                    ModemAssertEventDto modemAssertEventDto = deviceNetworkStatsDto.getCellularInfoArrays().getModemAssertEvent();
                    this.modemAssertMtbf = modemAssertEventDto.getModemAssertMtbf();
                    if(!CollectionUtils.isEmpty(modemAssertEventDto.getItems())) {
                        int countNum = 0;
                        for (EventItemDto eventItemDto :modemAssertEventDto.getItems()){
                            countNum += eventItemDto.getCountNum();
                        }
                        this.modemAssertNum = countNum;
                    }
                }
            }
            this.devSn = deviceNetworkStatsDto.getSn();
            this.deviceModel = deviceNetworkStatsDto.getModel();
            this.yearWeek = deviceNetworkStatsDto.getYearNum() * 100 + deviceNetworkStatsDto.getWeekNum();
        }

    }

}