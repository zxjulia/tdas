package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.tdas.domain.datacenter.dao.StatisticOrganizationHourDao;
import com.newland.modules.tdas.domain.datacenter.model.StatisticOrganizationHour;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;
import com.newland.modules.tdas.domain.datacenter.service.StatisticOrganizationHourService;
import com.newland.modules.tdas.utils.DateUtils;
import org.fty.web.base.exception.AppBizException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class StatisticOrganizationHourServiceImpl implements StatisticOrganizationHourService {

    @Autowired
    private DeviceOnlineHourDetailService deviceOnlineHourDetailService;
    @Autowired
    private StatisticOrganizationHourDao statisticOrganizationHourDao;

    @Override
    public void statisticDeviceOnlineCount(String onlineHour) throws AppBizException {

        List<StatisticOrganizationHour> statisticOrganizationHours = new ArrayList<>();
        for(int tableIndex=0; tableIndex<16; tableIndex++) {
            List<StatisticOrganizationHour> tmp = deviceOnlineHourDetailService.statDevOnlineCountByHour(tableIndex, onlineHour);

            if(tmp != null && tmp.size() > 0) {
                statisticOrganizationHours.addAll(tmp);
            }
        }
        if(statisticOrganizationHours.size() > 0) {
            statisticOrganizationHourDao.batchInsert(statisticOrganizationHours);
        }
    }

    /**
     *
     * @param operatorId
     * @param orgIds
     * @param startSummaryHour yyyyMMddHH
     * @param endSummaryHour yyyyMMddHH
     * @return
     */
    public List<StatisticOrganizationHour> countBySummaryHour(Long operatorId, String oid, List<Long> orgIds, String startSummaryHour, String endSummaryHour) {

        LocalDateTime now = LocalDateTime.now();
        String currentHour = DateUtils.formatDateTime(now, DateUtils.DEFAULT_FMT_HOUR);
        // 如果当前小时等于需要查询的结束小时
        boolean currentEqualsQuery = false;
        if(currentHour.equalsIgnoreCase(endSummaryHour)) {
            endSummaryHour = DateUtils.formatDateTime(now.minusHours(1), DateUtils.DEFAULT_FMT_HOUR);
            currentEqualsQuery = true;
        }
        List<StatisticOrganizationHour> statisticOrganizationHours = new ArrayList<>();
        // 结束时间大于开始时间才是一个合法的时间范围
        if(endSummaryHour.compareTo(startSummaryHour) > 0) {
            statisticOrganizationHours = statisticOrganizationHourDao.countByHourRange(operatorId, orgIds, startSummaryHour, endSummaryHour);
        }
        // 如果当前小时等于需要查询的结束小时，那么结束小时的数据需要从详情表中实时统计
        if(currentEqualsQuery) {
            StatisticOrganizationHour currentHourStatResult = deviceOnlineHourDetailService.statDevOnlineCountByOperator(operatorId,oid,currentHour,orgIds);
            statisticOrganizationHours.add(currentHourStatResult);
        }
        return statisticOrganizationHours;
    }

    public void deleteBeforeSummaryHour(String summaryHour) {
        statisticOrganizationHourDao.deleteBeforeSummaryHour(summaryHour);
    }






}
