package com.newland.modules.tdas.domain.datacenter.model;


import lombok.Data;
import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author linbin
 * @since 2026-03-04
 */
@Table(name = "`t_statistic_operator_month`")
@Data
public class StatisticOperatorMonth implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "`statistic_operator_month_id`")
    private Long statisticOperatorMonthId;

    /**
     * 运营商
     */
    @Column(name = "oid")
    private String oid;

    /**
     * 机构
     */
    @Column(name = "org_id")
    private Long orgId;

    /**
     * 商户
     */
    @Column(name = "merchant_id")
    private Long merchantId;

    /**
     * 代理商
     */
    @Column(name = "reseller_id")
    private Long resellerId;

    /**
     * 统计月份
     */
    @Column(name = "summary_month")
    private String summaryMonth;

    /**
     * 设备类型
     */
    @Column(name = "os")
    private String os;

    /**
     * 设备型号
     */
    @Column(name = "model_code")
    private String modelCode;

    /**
     * 设备使用时长
     */
    @Column(name = "device_usage_count")
    private Long deviceUsageCount;

    /**
     * 刷卡次数
     */
    @Column(name = "swip_count")
    private Long swipCount;

    /**
     * 插卡次数
     */
    @Column(name = "contact_count")
    private Long contactCount;

    /**
     * 挥卡次数
     */
    @Column(name = "contactless_count")
    private Long contactlessCount;

    /**
     * 打印笔数
     */
    @Column(name = "print_count")
    private Long printCount;

    /**
     * 打印纸长度
     */
    @Column(name = "print_meters_count")
    private Long printMetersCount;

    /**
     * 2G流量
     */
    @Column(name = "traffic_2g")
    private Long traffic2g;

    /**
     * 3G流量
     */
    @Column(name = "traffic_3g")
    private Long traffic3g;

    /**
     * 4G流量
     */
    @Column(name = "traffic_4g")
    private Long traffic4g;

    /**
     * 5G流量
     */
    @Column(name = "traffic_5g")
    private Long traffic5g;

    /**
     * wifi流量
     */
    @Column(name = "traffic_wifi")
    private Long trafficWifi;

    /**
     * 网线流量
     */
    @Column(name = "traffic_lan")
    private Long trafficLan;

    /**
     * 历史的开机时长
     */
    @Column(name = "device_up_time_history")
    private Long deviceUpTimeHistory;

    /**
     * 当月在线一天以上的终端数量
     */
    @Column(name = "online_one_day_device_num")
    private Byte onlineOneDayDeviceNum;

    /**
     * 当月在线5天以上的终端数量
     */
    @Column(name = "online_five_day_device_num")
    private Byte onlineFiveDayDeviceNum;
}
