package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticOperatorDailyDao;

import com.newland.modules.tdas.domain.datacenter.model.DeviceOnlineHourDetail;
import com.newland.modules.tdas.domain.datacenter.model.StatisticOrganizationHour;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;
import com.newland.modules.tdas.domain.datacenter.service.StatisticOrganizationHourService;
import com.newland.modules.tdas.domain.datacollection.dao.StatusDeviceDao;
import com.newland.modules.tdasapi.entity.*;
import com.newland.modules.tdas.domain.datacenter.service.StatisticOperatorDailyService;
import com.newland.modules.tdas.feign.authorization.RemoteOrganizationApiService;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.dto.OperatorModelTrendDto;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.dao.Pageable;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/16 18:21
 * @description：运营商日统计数据
 * @modified By：
 * @version: $
 */
@Service
public class StatisticOperatorDailyServiceImpl implements StatisticOperatorDailyService {

    private static final String DATE_FORMAT = "yyyyMMdd";

    @Autowired
    private StatisticOperatorDailyDao statisticOperatorDailyDao;

    @Autowired
    private RemoteOrganizationApiService organizationApiService;

    @Autowired
    private StatisticDevDao statisticDevDao;

    @Autowired
    private StatusDeviceDao statusDeviceDao;
		@Autowired
		private StatisticOrganizationHourService statisticOrganizationHourService;
		@Autowired
		private DeviceOnlineHourDetailService deviceOnlineHourDetailService;

    @Override
    public List<OperatorModelTrendVo> findByOperatorModelTrendDay(Long operatorId, String oid, Long orgId, String endDate, OperatorModelTrendDto operatorModelTrendDto) {
        LocalDate endDateTime = DateUtils.converToLocalDate(endDate);
        LocalDate beginDateTime;
        if (Const.DateUnit.DAY.equals(operatorModelTrendDto.getDateUnit())) {
            beginDateTime = DateUtils.daysDelta(endDateTime, 1 - operatorModelTrendDto.getDateRange());
        } else {
            LocalDate monthOfFirstDate = LocalDate.parse(endDate,
                    DateTimeFormatter.ofPattern(DATE_FORMAT)).with(TemporalAdjusters.firstDayOfMonth());
            beginDateTime = DateUtils.monthDelta(monthOfFirstDate, 1 - operatorModelTrendDto.getDateRange());

        }
        String beginDate = DateUtils.format(beginDateTime);
        List<Long> orgIds = null;
        if (orgId != null) {
            orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        }
        List summaryDateList = DateUtils.dayslist(beginDate, endDate);
        List<OperatorModelTrendVo> operatorModelTrendVoList = statisticOperatorDailyDao.findByTrendDay(oid, orgIds, summaryDateList, operatorModelTrendDto);                //按天数补齐数据
        return operatorModelTrendVoList;
    }

	@Override
	public List<OperatorModelTrendVo> findByOperatorTrendHour(Long operatorId, String oid, Long orgId, String endHour, OperatorModelTrendDto operatorModelTrendDto) {
		LocalDateTime endHourDateTime = LocalDateTime.parse(endHour, DateTimeFormatter.ofPattern(DateUtils.DEFAULT_FMT_HOUR));
		LocalDateTime startHourDateTime = endHourDateTime.plusHours(1-operatorModelTrendDto.getDateRange());
		String startSummaryHour = DateUtils.formatDateTime(startHourDateTime, DateUtils.DEFAULT_FMT_HOUR);
		String endSummaryHour  = DateUtils.formatDateTime(endHourDateTime, DateUtils.DEFAULT_FMT_HOUR);
		List<Long> orgIds = null;
		if(orgId != null) {
			orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
		}
		List<StatisticOrganizationHour> statisticOrganizationHours = statisticOrganizationHourService.countBySummaryHour(operatorId, oid, orgIds,startSummaryHour, endSummaryHour);
		List<OperatorModelTrendVo> result = new ArrayList<>();
		if(statisticOrganizationHours != null && statisticOrganizationHours.size() > 0) {
			for(StatisticOrganizationHour item : statisticOrganizationHours) {
				OperatorModelTrendVo vo = new OperatorModelTrendVo();
				vo.setDeviceOnlineCount(item.getOnlineCounts());
				vo.setSummaryDate(item.getSummaryHour());
				result.add(vo);
			}
		}
		return result;
	}

	public PageInfo findDetailByOperatorTrendHour(Long operatorId, String oid, Long orgId, String onlineHour, Pageable pageable) {

		PageInfo pageInfo = PageHelper.startPage(pageable.getPageNo(),pageable.getPageSize()).doSelectPageInfo(
				() -> {
					List<Long> orgIds = null;
					if(orgId != null) {
						orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
					}
					deviceOnlineHourDetailService.getByOnlineHour(operatorId, oid, onlineHour, orgIds);
				}
		);
		List<DeviceOnlineHourDetailEntity> pageData = pageInfo.getList();
		List<DeviceOnlineHourDetailEntity> entities = new ArrayList<>();
		if(pageData != null && pageData.size() > 0) {
			for(DeviceOnlineHourDetailEntity detail : pageData) {
				DeviceOnlineHourDetailEntity entity = new DeviceOnlineHourDetailEntity();
				BeanUtils.copyProperties(detail, entity);
				entities.add(entity);
			}
		}
		pageInfo.setList(entities);
		return pageInfo;
	}

    @Override
    public List<OperatorModelTrendVo> findByOperatorModelTrendDay(String endDate, OperatorModelTrendDto operatorModelTrendDto) {
        LocalDate endDateTime = DateUtils.converToLocalDate(endDate);

        LocalDate beginDateTime;
        if (Const.DateUnit.DAY.equals(operatorModelTrendDto.getDateUnit())) {
            beginDateTime = DateUtils.daysDelta(endDateTime, 1 - operatorModelTrendDto.getDateRange());
        } else {
            LocalDate monthOfFirstDate = LocalDate.parse(endDate,
                    DateTimeFormatter.ofPattern(DATE_FORMAT)).with(TemporalAdjusters.firstDayOfMonth());
            beginDateTime = DateUtils.monthDelta(monthOfFirstDate, 1 - operatorModelTrendDto.getDateRange());
        }
        String beginDate = DateUtils.format(beginDateTime);
        String today = DateUtils.format();
        List summaryDateList = DateUtils.dayslist(beginDate, endDate);
        List<OperatorModelTrendVo> operatorModelTrendVoList = statisticOperatorDailyDao.findByTrendDay(null, null, summaryDateList, operatorModelTrendDto);                //按天数补齐数据
        if (today.equalsIgnoreCase(endDate)) {
            Long todayBeginTime = DateUtils.getTodayStartTime() / 1000;
            Long deviceOnlineCount = statusDeviceDao.summaryDeviceOnlineCount(null, todayBeginTime, Instant.now().getEpochSecond());
            OperatorModelTrendVo operatorModelTrendVo = new OperatorModelTrendVo();
            operatorModelTrendVo.setDeviceOnlineCount(deviceOnlineCount);
            operatorModelTrendVo.setSummaryDate(today);
            operatorModelTrendVoList.add(operatorModelTrendVo);
        }
        return operatorModelTrendVoList;
    }

    @Override
    public List<OperatorModelInventoryTrendVo> findInventoryByOperatorModelTrendDay(Long operatorId, String oid, Long orgId, String endDate, OperatorModelTrendDto operatorModelTrendDto) {
        LocalDate endDateTime = DateUtils.converToLocalDate(endDate);
        LocalDate beginDateTime;
        if (Const.DateUnit.DAY.equals(operatorModelTrendDto.getDateUnit())) {
            beginDateTime = DateUtils.daysDelta(endDateTime, 1 - operatorModelTrendDto.getDateRange());
        } else {
            LocalDate monthOfFirstDate = LocalDate.parse(endDate,
                    DateTimeFormatter.ofPattern(DATE_FORMAT)).with(TemporalAdjusters.firstDayOfMonth());
            beginDateTime = DateUtils.monthDelta(monthOfFirstDate, 1 - operatorModelTrendDto.getDateRange());

        }
        String beginDate = DateUtils.format(beginDateTime);
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        List<String> summaryDateList = DateUtils.dayslist(beginDate,endDate);
        List<OperatorModelInventoryTrendVo> operatorModelTrendVoList = statisticOperatorDailyDao.findInventoryByTrendDay(oid, orgIds, summaryDateList, operatorModelTrendDto);                //按天数补齐数据
        return operatorModelTrendVoList;
    }

    @Override
    public OperatorPayVo findByOperatorPay(Long operatorId, String oid, Long orgId, String beginDate, String endDate) {
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        List<String> summaryDateList = DateUtils.dayslist(beginDate, endDate);
        OperatorPayVo operatorPayVo = statisticOperatorDailyDao.findByOperatorPay(oid, orgIds, summaryDateList,tableHash);
        return operatorPayVo;
    }


    @Override
    public List<OperatorOsTrendMonthVo> findByOperatorOsTrendMonth(Long operatorId, String oid, Long orgId, String endDate, int trendMonths) {
        //获取月初
        LocalDate monthOfFirstDate = LocalDate.parse(endDate,
                DateTimeFormatter.ofPattern(DATE_FORMAT)).with(TemporalAdjusters.firstDayOfMonth());
        LocalDate beginDateTime = DateUtils.monthDelta(monthOfFirstDate, 1 - trendMonths);
        String beginDate = DateUtils.format(beginDateTime);
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        List summaryDateList = DateUtils.dayslist(beginDate, endDate);
        List<OperatorOsTrendMonthVo> operatorOsTrendMonthVoList = statisticOperatorDailyDao.findByOperatorOsTrendMonth(oid, orgIds, summaryDateList);
        return operatorOsTrendMonthVoList;
    }

    @Override
    public List<OperatorTrendDayVo> findByOperatorTrendDay(Long operatorId, String oid, Long orgId, String endDate, OperatorModelTrendDto operatorModelTrendDto) {
        LocalDate endDateTime = DateUtils.converToLocalDate(endDate);
        LocalDate beginDateTime;
        if (Const.DateUnit.DAY.equals(operatorModelTrendDto.getDateUnit())) {
            beginDateTime = DateUtils.daysDelta(endDateTime, 1 - operatorModelTrendDto.getDateRange());
        } else {
            LocalDate monthOfFirstDate = LocalDate.parse(endDate,
                    DateTimeFormatter.ofPattern(DATE_FORMAT)).with(TemporalAdjusters.firstDayOfMonth());
            beginDateTime = DateUtils.monthDelta(monthOfFirstDate, 1 - operatorModelTrendDto.getDateRange());

        }
        String beginDate = DateUtils.format(beginDateTime);
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        List<String> summaryDateList = DateUtils.dayslist(beginDate,endDate);
        List<OperatorTrendDayVo> operatorOsTrendDayVoList = statisticOperatorDailyDao.findByOperatorTrendDay(oid, orgIds, summaryDateList, operatorModelTrendDto);
        //按天数补齐数据
        List<OperatorTrendDayVo> makeUpList = new ArrayList<>(operatorModelTrendDto.getDateRange());
        LocalDate summaryDateTime = beginDateTime;
        //补充数据
        while (summaryDateTime.compareTo(endDateTime) <= 0) {
            String summaryDate = DateUtils.format(summaryDateTime);
            OperatorTrendDayVo makeUp = new OperatorTrendDayVo();
            if (Const.DateUnit.MONTH.equalsIgnoreCase(operatorModelTrendDto.getDateUnit())) {
                summaryDate = summaryDate.substring(0, 6);
            }
            makeUp.setSummaryDate(summaryDate);
            for (OperatorTrendDayVo operatorTrendDayVo : operatorOsTrendDayVoList) {
                if (summaryDate.equals(operatorTrendDayVo.getSummaryDate())) {
                    makeUp = operatorTrendDayVo;
                    break;
                }
            }
            makeUpList.add(makeUp);
            if (Const.DateUnit.DAY.equalsIgnoreCase(operatorModelTrendDto.getDateUnit())) {
                summaryDateTime = DateUtils.daysDelta(summaryDateTime, 1);
            } else {
                summaryDateTime = DateUtils.monthDelta(summaryDateTime, 1);
            }
        }
        return makeUpList;
    }

    @Override
    public List<OperatorOsThirtyVo> findByOperatorOsThirty(Long operatorId, String oid, Long orgId, String beginDate, String endDate) {
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        List<String> summaryDateList = DateUtils.dayslist(beginDate,endDate);
        List<OperatorOsThirtyVo> operatorOsThirtyVoList = statisticOperatorDailyDao.findByOperatorOsThirty(oid, orgIds, summaryDateList, null);
        return operatorOsThirtyVoList;
    }


    @Override
    public List<OperatorTrendDayVo> findMerchantTrendDayVo(Long operatorId, String oid, Long orgId, Long merchantId, String endDate, int trendDays) {
        LocalDate endDateTime = DateUtils.converToLocalDate(endDate);
        LocalDate beginDateTime = DateUtils.daysDelta(endDateTime, 1 - trendDays);
        List<OperatorTrendDayVo> operatorTrendDayVoList;
        List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(), operatorId, true);
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        List<String> collectDateList = DateUtils.dayslist(endDate,trendDays);
        operatorTrendDayVoList = statisticDevDao.findMerchantTrendDay(tableHash, oid, collectDateList, orgIds, merchantId);
        //按天数补齐数据
        List<OperatorTrendDayVo> makeUpList = new ArrayList<>(trendDays);
        LocalDate summaryDateTime = beginDateTime;
        //补充数据
        while (summaryDateTime.compareTo(endDateTime) <= 0) {
            String summaryDate = DateUtils.format(summaryDateTime);
            OperatorTrendDayVo makeUp = new OperatorTrendDayVo();
            makeUp.setSummaryDate(summaryDate);
            for (OperatorTrendDayVo operatorTrendDayVo : operatorTrendDayVoList) {
                if (summaryDate.equals(operatorTrendDayVo.getSummaryDate())) {
                    makeUp = operatorTrendDayVo;
                    break;
                }
            }
            makeUpList.add(makeUp);
            summaryDateTime = DateUtils.daysDelta(summaryDateTime, 1);
        }
        return makeUpList;
    }
}
