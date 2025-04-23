package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDailyDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevMonthDao;
import com.newland.modules.tdas.domain.datacenter.model.StatisticDev;
import com.newland.modules.tdas.domain.datacenter.service.StatisticDevDailyService;
import com.newland.modules.tdas.feign.authorization.RemoteOrganizationApiService;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.entity.CardTradeVo;
import com.newland.modules.tdasapi.entity.ConvensionsVo;
import com.newland.modules.tdasapi.entity.DeviceAppDataVo;
import com.newland.modules.tdasapi.entity.TrafficTrendVo;
import org.checkerframework.checker.units.qual.A;
import org.fty.web.base.common.AppExCode;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.exception.AppBizException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.TabableView;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/16 18:21
 * @description：设备日统计数据
 * @modified By：
 * @version: $
 */
@Service
public class StatisticDevDailyServiceImpl implements StatisticDevDailyService {

    private static final String DATE_FORMAT = "yyyyMMdd";

    @Autowired
    private StatisticDevDailyDao statisticDevDailyDao;

    @Autowired
    private StatisticDevMonthDao statisticDevMonthDao;

    @Autowired
    private StatisticAppDao statisticAppDao;

    @Autowired
    private StatisticDevDao statisticDevDao;

    @Autowired
    private RemoteOrganizationApiService organizationApiService;

    @Override
    public List<TrafficTrendVo> queryTrafficTrend(String oid, Long orgId, String devSn, String endDate, int trendDays, String dateUnit) throws AppBizException {
        if(!Const.DateUnit.DAY.equals(dateUnit) && !Const.DateUnit.MONTH.equals(dateUnit)) {
            throw new AppBizException(AppExCode.PARAMS_ERROR, "Unknown date unit:" + dateUnit);
        }
        LocalDate endDateTime = DateUtils.converToLocalDate(endDate);
        LocalDate beginDateTime = DateUtils.daysDelta(endDateTime, 1 - trendDays);
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        List<TrafficTrendVo> trafficTrendVoList;
        if(Const.DateUnit.MONTH.equals(dateUnit)) {
            beginDateTime = DateUtils.monthDelta(endDateTime, 1 - trendDays);
            // 调整至所在月的第一天
            beginDateTime = beginDateTime.with(TemporalAdjusters.firstDayOfMonth());
        }
        String beginDate = DateUtils.format(beginDateTime);
        if(Const.DateUnit.DAY.equals(dateUnit)) {
            List summaryDateList = DateUtils.dayslist(beginDate, endDate);
            trafficTrendVoList = statisticDevDailyDao.queryTrafficTrend(tableHash, oid, orgId, devSn, summaryDateList, dateUnit);
        }else {
            List<String> summaryMonthList = DateUtils.getMonthList(beginDate,endDate);
            trafficTrendVoList = statisticDevMonthDao.queryTrafficTrend(oid, devSn, summaryMonthList);
        }
        //按天(月)数补齐数据
        List<TrafficTrendVo> trafficTrendVoMakeUpList = new ArrayList<>(trendDays);
        LocalDate summaryDateTime = beginDateTime;
        while (summaryDateTime.compareTo(endDateTime) <= 0) {
            String summaryDate = DateUtils.format(summaryDateTime);
            if(Const.DateUnit.MONTH.equals(dateUnit)) {
                summaryDate = summaryDate.substring(0, 6);
            }
            TrafficTrendVo trafficTrendVoMakeUp = new TrafficTrendVo();
            trafficTrendVoMakeUp.setSummaryDate(summaryDate);
            trafficTrendVoMakeUp.setTrafficWifi(0L);
            trafficTrendVoMakeUp.setTrafficCellular(0L);
            trafficTrendVoMakeUp.setTrafficCount(0L);
            for (TrafficTrendVo trafficTrendVo : trafficTrendVoList) {
                if (summaryDate.equals(trafficTrendVo.getSummaryDate())) {
                    trafficTrendVoMakeUp.setTrafficWifi(trafficTrendVo.getTrafficWifi());
                    trafficTrendVoMakeUp.setTrafficCellular(trafficTrendVo.getTrafficCellular());
                    trafficTrendVoMakeUp.setTrafficCount(trafficTrendVo.getTrafficCount());
                    break;
                }
            }
            trafficTrendVoMakeUpList.add(trafficTrendVoMakeUp);
            if(Const.DateUnit.MONTH.equals(dateUnit)) {
                summaryDateTime = DateUtils.monthDelta(summaryDateTime, 1);
            } else {
                summaryDateTime = DateUtils.daysDelta(summaryDateTime, 1);
            }
        }

        return trafficTrendVoMakeUpList;
    }

    //@Override
    //public CardTradeVo queryCardTradeData(String oid, Long orgId, String devSn, String beginDate, String endDate) {
    //		CardTradeVo cardTradeVo = statisticDevDailyDao.queryCardTradeData(oid,orgId,devSn,beginDate,endDate);
    //		String today = DateUtils.format();
    //		int tableHash = DatabaseTableSplit.getTableIndex(oid);
    //		//如果结束日期为当天则补上当天数据
    //		if(endDate.equals(today)) {
    //				StatisticDev statisticDev = statisticDevDao.findByDevAndDate(tableHash, oid, endDate, orgId, devSn);
    //				if(statisticDev != null) {
    //						Long contactCount = statisticDev.getContactCountLast() >= statisticDev.getContactCountFirst() ? statisticDev.getContactCountLast() - statisticDev.getContactCountFirst() : statisticDev.getContactCountLast();
    //						Long contactLessCount = statisticDev.getContactlessCountLast() >= statisticDev.getContactlessCountFirst() ? statisticDev.getContactlessCountLast() - statisticDev.getContactlessCountFirst() : statisticDev.getContactlessCountLast();
    //						Long swipCount = statisticDev.getSwipCountLast() >= statisticDev.getSwipCountFirst() ? statisticDev.getSwipCountLast() - statisticDev.getSwipCountFirst() : statisticDev.getSwipCountLast();
    //						cardTradeVo.setContactCount(cardTradeVo.getContactCount() + contactCount);
    //						cardTradeVo.setContactLessCount(cardTradeVo.getContactLessCount() + contactLessCount);
    //						cardTradeVo.setSwipCount(cardTradeVo.getSwipCount() + swipCount);
    //				}
    //		}
    //		return cardTradeVo;
    //}

    @Override
    public List<ConvensionsVo> queryConversions(String oid, Long orgId, String devSn, String endDate, int trendDays) {
        String today = DateUtils.format();
        LocalDate endDateTime = DateUtils.converToLocalDate(endDate);
        LocalDate beginDateTime = DateUtils.daysDelta(endDateTime, 1 - trendDays);
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        List summaryDateList = DateUtils.dayslist(endDate, trendDays);
        List<ConvensionsVo> convensionsVoList = statisticDevDailyDao.queryConvensions(oid, orgId, devSn, summaryDateList, tableHash);
        //如果结束日期为当天则补上当天数据
        if (endDate.equals(today)) {
            StatisticDev statisticDev = statisticDevDao.findByDevAndDate(tableHash, oid, endDate, orgId, devSn);
            if (statisticDev != null) {
                ConvensionsVo convensionsVo = new ConvensionsVo();
                convensionsVo.setSummaryDate(today);
                convensionsVo.setDeviceUpTime(statisticDev.getDeviceUpTimeHistory()- statisticDev.getDeviceUpTimeToday());
                DeviceAppDataVo deviceAppDataVo = statisticAppDao.queryTrafficTrend(tableHash, oid, orgId, devSn, today);
                if (deviceAppDataVo != null) {
                    convensionsVo.setDeviceUsageCount(deviceAppDataVo.getAppUsageCount());
                }
                convensionsVoList.add(convensionsVo);
            }
        }
        //按天数补齐数据
        List<ConvensionsVo> convensionsVoMakeUpList = new ArrayList<>(trendDays);
        LocalDate summaryDateTime = beginDateTime;
        while (summaryDateTime.compareTo(endDateTime) <= 0) {
            String summaryDate = DateUtils.format(summaryDateTime);
            ConvensionsVo convensionsVoMakeUp = new ConvensionsVo();
            convensionsVoMakeUp.setSummaryDate(summaryDate);
            convensionsVoMakeUp.setDeviceUpTime(0L);
            convensionsVoMakeUp.setDeviceUsageCount(0L);
            for (ConvensionsVo convensionsVo : convensionsVoList) {
                if (summaryDate.equals(convensionsVo.getSummaryDate())) {
                    convensionsVoMakeUp.setDeviceUpTime(convensionsVo.getDeviceUpTime());
                    convensionsVoMakeUp.setDeviceUsageCount(convensionsVo.getDeviceUsageCount());
                    break;
                }
            }
            convensionsVoMakeUpList.add(convensionsVoMakeUp);
            summaryDateTime = DateUtils.daysDelta(summaryDateTime, 1);
        }

        return convensionsVoMakeUpList;
    }

    @Override
    public List<String> selectAllModelCode(String oid, Long operatorId, Long orgId) {
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        return statisticDevDailyDao.selectAllModelCode(oid, orgIds,tableHash);
    }
}
