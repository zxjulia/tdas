package com.newland.modules.tdas.domain.datacenter.service;

import com.newland.modules.tdas.domain.datacenter.model.StatisticOrganizationHour;
import org.fty.web.base.exception.AppBizException;

import java.util.List;

public interface StatisticOrganizationHourService {
    void statisticDeviceOnlineCount(String onlineHour) throws AppBizException;

    List<StatisticOrganizationHour>  countBySummaryHour(Long operatorId, String oid, List<Long> orgIds, String startSummaryHour, String endSummaryHour);

    /**
     * 删除 summaryHour（不包含） 之前的数据
     * @param summaryHour
     */
    void deleteBeforeSummaryHour(String summaryHour);
}
