package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDailyDao;
import com.newland.modules.tdas.domain.datacenter.service.StatisticAppService;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.entity.DeviceAppDataVo;
import com.newland.modules.tdasapi.entity.TrafficTrendVo;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/16 18:21
 * @description：设备应用日统计数据
 * @modified By：
 * @version: $
 */
@Service
public class StatisticAppServiceImpl implements StatisticAppService {

		private static final String DATE_FORMAT = "yyyyMMdd";

		@Autowired
		private StatisticAppDao statisticAppDao;


		@Override
		public List<TrafficTrendVo> selectAppTrafficTrend(String oid, Long orgId, String devSn, List<String> appPackageNames, String endDate, int trendDays) {
				LocalDate endDateTime = DateUtils.converToLocalDate(endDate);
				LocalDate beginDateTime;
				beginDateTime = DateUtils.daysDelta(endDateTime, 1 - trendDays);
				String beginDate = DateUtils.format(beginDateTime);
				int tableHash = DatabaseTableSplit.getTableIndex(oid);
				List<TrafficTrendVo> trafficTrendVoList = statisticAppDao.selectAppTrafficTrend(tableHash, oid, orgId, devSn, appPackageNames, beginDate, endDate);
				//List<TrafficTrendVo> trafficTrendVoAllList = statisticAppDao.summaryTrafficTrend(tableHash, oid, orgId, devSn,beginDate,endDate);
				//if(trafficTrendVoAllList.size() == 0){
				//		TrafficTrendVo trafficTrendVo = new TrafficTrendVo();
				//		trafficTrendVo.setAppPackageName("ALL");
				//		trafficTrendVo.setTrafficCount(0L);
				//		trafficTrendVo.setSummaryDate(endDate);
				//		trafficTrendVoAllList.add(trafficTrendVo);
				//}
				//List<TrafficTrendVo> allList = new ArrayList<>();
				//trafficTrendVoAllList.forEach(trafficTrendVo -> {
				//		trafficTrendVo.setAppPackageName("ALL");
				//		allList.add(trafficTrendVo);
				//});
				//allList.addAll(trafficTrendVoList);
				return trafficTrendVoList;
		}
}
