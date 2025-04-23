package com.newland.modules.tdas.domain.datacenter.service;


import com.github.pagehelper.PageInfo;
import com.newland.modules.tdas.domain.datacenter.dto.DeviceActiveMonthDto;
import com.newland.modules.tdasapi.entity.*;

import java.util.List;


public interface StatisticDevMonthService {


    /**
     * query every card type trade count
     * 按月统计,流量只包含蜂窝流量
     *
     * @param oid
     * @param orgId
     * @param beginDate
     * @param endDate
     * @return
     */
    public CardTradeVo queryCardTradeData(String oid, Long orgId, String devSn, String beginDate, String endDate);


    /**
     * 统计活跃终端数量
     *
     * @param dateRange
     * @param oid
     * @param onlineDay
     * @return
     */
    public ChartDataVo summaryOnlineDevice(int dateRange, String oid, Integer onlineDay);

    /**
     * 统计活跃终端数量
     *
     * @param dateRange
     * @param oid
     * @param onlineDay
     * @return
     */
    public StatisticDimensionVo summaryOnlineDeviceModel(int dateRange, String oid, Integer onlineDay);

    /**
	 * 查询月设备明细数据
     *
     * @param deviceActiveMonthDto
     * @param oid
     * @param summaryMonth
     * @param onlineDay
     * @param dateRange
     * @return
     */
    PageInfo<DeviceActiveMonthVo> findByCondition(DeviceActiveMonthDto deviceActiveMonthDto,String oid, String summaryMonth,Integer onlineDay,Integer dateRange);

    List<OperatorMonthActivityDeviceVo> summaryOperatorActivityDevice(List<String> oids,String summaryMonth,Integer onlineDay);
}
