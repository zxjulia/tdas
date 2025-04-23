package com.newland.modules.tdas.domain.datacenter.service;



import com.newland.modules.tdasapi.entity.TrafficTrendVo;

import java.util.List;

public interface StatisticAppService {

    /**
     * 查询设备实时应用统计信息
     * @param oid
     * @param orgId org id
     * @param devSn device serial number
     * @param appPackageNames package name list
     * @param endDate
     * @param trendDays trend day
     * @return
     */
    List<TrafficTrendVo> selectAppTrafficTrend(String oid, Long orgId, String devSn, List<String> appPackageNames, String endDate, int trendDays);
}
