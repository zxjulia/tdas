package com.newland.modules.tdas.domain.datacenter.service;


import com.github.pagehelper.PageInfo;
import com.newland.modules.tdas.domain.datacenter.model.DeviceOnlineHourDetail;
import com.newland.modules.tdasapi.dto.OperatorModelTrendDto;
import com.newland.modules.tdasapi.entity.*;
import org.fty.web.base.dao.Pageable;

import java.util.List;


public interface StatisticOperatorDailyService {

    /**
     * 根据机构或者代理商查询激活、撤机、使用时长、使用率数量按设备型号按天或按月趋势数据
     */
    List<OperatorModelTrendVo> findByOperatorModelTrendDay(Long operatorId, String oid, Long orgId, String endDate, OperatorModelTrendDto operatorModelTrendDto);

    /**
     *
     * 根据运营商，查询指定小时范围的终端在线数量
     */
    List<OperatorModelTrendVo> findByOperatorTrendHour(Long operatorId, String oid, Long orgId, String endHour, OperatorModelTrendDto operatorModelTrendDto);

    /**
     * 查询某一小时的在线终端明细
     * @return
     */
    PageInfo<DeviceOnlineHourDetailEntity> findDetailByOperatorTrendHour(Long operatorId, String oid, Long orgId, String onlineHour, Pageable pageable);
    /**
     * 查询激活、撤机、使用时长、使用率数量按设备型号按天或按月趋势数据
     */
    List<OperatorModelTrendVo> findByOperatorModelTrendDay(String endDate, OperatorModelTrendDto operatorModelTrendDto);

    /**
     * 根据机构或者代理商查询设备库存数量按设备型号按天或按月趋势数据
     */
    List<OperatorModelInventoryTrendVo> findInventoryByOperatorModelTrendDay(Long operatorId, String oid, Long orgId, String endDate, OperatorModelTrendDto operatorModelTrendDto);


    /**
     * 根据运营商，机构，或者代理商查询支付方式数据
     * @param oid
     * @param orgId
     * @param beginDate
     * @param endDate
     * @return
     */
    OperatorPayVo findByOperatorPay(Long operatorId, String oid, Long orgId, String beginDate, String endDate);

    /**
     * 根据机构或者代理商以操作系统维度统计趋势数据
     * @param oid
     * @param orgId
     * @param endDate
     * @param trendMonths
     * @return
     */
    List<OperatorOsTrendMonthVo> findByOperatorOsTrendMonth(Long operatorId, String oid, Long orgId, String endDate, int trendMonths);


    /**
     * 根据机构或者代理商查询打印次数、打印米数按天趋势数据
     * @param oid
     * @param orgId
     * @param endDate
     * @param operatorModelTrendDto
     * @return
     */
    List<OperatorTrendDayVo> findByOperatorTrendDay(Long operatorId, String oid, Long orgId, String endDate, OperatorModelTrendDto operatorModelTrendDto);

    List<OperatorOsThirtyVo> findByOperatorOsThirty(Long operatorId, String oid, Long orgId, String beginDate, String endDate);


    List<OperatorTrendDayVo> findMerchantTrendDayVo(Long operatorId,String oid,Long orgId,Long merchantId,String endDate,int trendDays);

}
