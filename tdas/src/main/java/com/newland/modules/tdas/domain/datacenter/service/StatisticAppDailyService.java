package com.newland.modules.tdas.domain.datacenter.service;


import com.newland.modules.tdasapi.entity.AppInstallVo;
import com.newland.modules.tdasapi.entity.AppSummaryVo;
import com.newland.modules.tdasapi.entity.AppTrafficVo;
import com.newland.modules.tdasapi.entity.AppUsageVo;

import java.util.List;


public interface StatisticAppDailyService {

    /**
     * 根据使用时长排名
     * @param oid
     * @param operatorId
     * @param orgId
     * @param beginDate
     * @param endDate
     * @return
     */
    public List<AppUsageVo> rankAppUsage(String oid, Long operatorId, Long orgId, String beginDate, String endDate);

    /**
     * 根据安装次数排名
     * @param oid
     * @param orgId
     * @param endDate
     * @param beginDate
     * @return
     */
    public List<AppInstallVo> rankAppInstall(String oid, Long operatorId, Long orgId, String beginDate, String endDate);
    /**
     * 根据流量排名
     * @param oid
     * @param operatorId
     * @param orgId
     * @param beginDate
     * @param endDate
     * @return
     */
    public List<AppTrafficVo> rankAppTraffic(String oid, Long operatorId, Long orgId, String beginDate, String endDate);

    public AppSummaryVo summaryApp(String oid,Long orgId,Long operatorId);
}
