package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticOperatorMerchantDailyDao;
import com.newland.modules.tdas.domain.datacenter.service.StatisticOperatorMerchantDailyService;
import com.newland.modules.tdas.feign.authorization.RemoteOrganizationApiService;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.dto.OperatorModelTrendDto;
import com.newland.modules.tdasapi.entity.OperatorMerchantTrendDayVo;
import com.newland.modules.tdasapi.entity.OperatorMerchantVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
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
public class StatisticOperatorMerchantDailyServiceImpl implements StatisticOperatorMerchantDailyService {

		private static final String DATE_FORMAT = "yyyyMMdd";

		@Autowired
		private RemoteOrganizationApiService organizationApiService;

		@Autowired
		private StatisticOperatorMerchantDailyDao statisticOperatorMerchantDailyDao;

		@Override
		public List<OperatorMerchantTrendDayVo> findByOperatorMerchantTrendDay(Long operatorId, String oid, Long orgId, String endDate, OperatorModelTrendDto operatorModelTrendDto) {
				LocalDate endDateTime = DateUtils.converToLocalDate(endDate);
				LocalDate beginDateTime;
				if(Const.DateUnit.DAY.equals(operatorModelTrendDto.getDateUnit())) {
						beginDateTime = DateUtils.daysDelta(endDateTime, 1 - operatorModelTrendDto.getDateRange());
				}else{
						LocalDate monthOfFirstDate=LocalDate.parse(endDate,
										DateTimeFormatter.ofPattern(DATE_FORMAT)).with(TemporalAdjusters.firstDayOfMonth());
						beginDateTime = DateUtils.monthDelta(monthOfFirstDate,1-operatorModelTrendDto.getDateRange());

				}
				String beginDate = DateUtils.format(beginDateTime);
				List summaryDateList = DateUtils.dayslist(beginDate, endDate);
				List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(),operatorId,true);
				List<OperatorMerchantTrendDayVo> operatorMerchantTrendDayVoList = statisticOperatorMerchantDailyDao.findByOperatorMerchantTrendDay(oid,orgIds,summaryDateList,operatorModelTrendDto);
				//按天数补齐数据
				List<OperatorMerchantTrendDayVo> makeUpList = new ArrayList<>(operatorModelTrendDto.getDateRange());
				LocalDate summaryDateTime = beginDateTime;
				//补充数据
				while (summaryDateTime.compareTo(endDateTime) <= 0) {
						String summaryDate = DateUtils.format(summaryDateTime);
						OperatorMerchantTrendDayVo makeUp = new OperatorMerchantTrendDayVo();
						if(Const.DateUnit.MONTH.equalsIgnoreCase(operatorModelTrendDto.getDateUnit())){
								summaryDate = summaryDate.substring(0,6);
						}
						makeUp.setSummaryDate(summaryDate);
						makeUp.setMerchantActiveCount(0L);
						makeUp.setNewMerchantCount(0L);
						for(OperatorMerchantTrendDayVo operatorMerchantTrendDayVo:operatorMerchantTrendDayVoList){
								if(summaryDate.equals(operatorMerchantTrendDayVo.getSummaryDate())){
										makeUp = operatorMerchantTrendDayVo;
										break;
								}
						}
						makeUpList.add(makeUp);
						if(Const.DateUnit.DAY.equalsIgnoreCase(operatorModelTrendDto.getDateUnit())) {
								summaryDateTime = DateUtils.daysDelta(summaryDateTime,1);
						}else{
								summaryDateTime = DateUtils.monthDelta(summaryDateTime,1);
						}
				}
				return makeUpList;
		}

		@Override
		public List<OperatorMerchantVo> summaryMerchantByOids(List<String> oids, String summaryDate) {
				return statisticOperatorMerchantDailyDao.summaryMerchantByOids(oids,summaryDate);
		}
}
