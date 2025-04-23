package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppDailyDao;
import com.newland.modules.tdas.domain.datacenter.service.StatisticAppDailyService;
import com.newland.modules.tdas.feign.authorization.RemoteOrganizationApiService;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.entity.AppInstallVo;
import com.newland.modules.tdasapi.entity.AppSummaryVo;
import com.newland.modules.tdasapi.entity.AppTrafficVo;
import com.newland.modules.tdasapi.entity.AppUsageVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/16 18:21
 * @description：应用分析
 * @modified By：
 * @version: $
 */
@Service
public class StatisticAppDailyServiceImpl implements StatisticAppDailyService {

    private static final String DATE_FORMAT = "yyyyMMdd";

    @Autowired
    private StatisticAppDailyDao statisticAppDailyDao;
    @Autowired
    private RemoteOrganizationApiService organizationApiService;

    @Override
    public List<AppUsageVo> rankAppUsage(String oid, Long operatorId, Long orgId, String beginDate, String endDate) {
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        List<Long> summaryDateList = DateUtils.dayslist(beginDate, endDate);
        List<AppUsageVo> appUsageVoList = statisticAppDailyDao.rankByAppUsage(oid, orgIds, summaryDateList);
        return appUsageVoList;
    }

    @Override
    public List<AppInstallVo> rankAppInstall(String oid, Long operatorId, Long orgId, String beginDate, String endDate) {
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        List<Long> summaryDateList = DateUtils.dayslist(beginDate, endDate);
        List<AppInstallVo> appInstallVoList = statisticAppDailyDao.rankByAppInstall(oid, orgIds, summaryDateList);
        return appInstallVoList;
    }

    @Override
    public List<AppTrafficVo> rankAppTraffic(String oid, Long operatorId, Long orgId, String beginDate, String endDate) {
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        List<Long> summaryDateList = DateUtils.dayslist(beginDate, endDate);
        List<AppTrafficVo> appTrafficVoList = statisticAppDailyDao.rankByAppTraffic(oid, orgIds, summaryDateList);
        return appTrafficVoList;
    }

    @Override
    public AppSummaryVo summaryApp(String oid, Long orgId, Long operatorId) {
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        return statisticAppDailyDao.summaryApp(oid, orgIds);
    }
}
