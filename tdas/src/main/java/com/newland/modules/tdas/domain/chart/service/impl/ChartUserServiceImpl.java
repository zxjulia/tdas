package com.newland.modules.tdas.domain.chart.service.impl;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.chart.dao.ChartModeConditionDao;
import com.newland.modules.tdas.domain.chart.dao.ChartModeDao;
import com.newland.modules.tdas.domain.chart.dao.ChartModeDetailDao;
import com.newland.modules.tdas.domain.chart.dao.ChartUserDao;
import com.newland.modules.tdas.domain.chart.model.ChartMode;
import com.newland.modules.tdas.domain.chart.model.ChartModeCondition;
import com.newland.modules.tdas.domain.chart.model.ChartModeDetail;
import com.newland.modules.tdas.domain.chart.model.ChartUser;
import com.newland.modules.tdas.domain.chart.service.ChartModeService;
import com.newland.modules.tdas.domain.chart.service.ChartUserService;
import com.newland.modules.tdas.domain.chart.service.DatasourceModeService;
import com.newland.modules.tdasapi.dto.ChartModeConditionDto;
import com.newland.modules.tdasapi.dto.ChartModeDetailDto;
import com.newland.modules.tdasapi.dto.ChartModeDto;
import com.newland.modules.tdasapi.entity.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/21 10:26
 * @description：图形模型服务
 * @modified By：
 * @version: $
 */
@Service
public class ChartUserServiceImpl implements ChartUserService {

		@Autowired
		private ChartUserDao chartUserDao;

		@Override
		public void saveChartUser(Long operatorId,Long userId,List<ChartUserDto> chartUserList) {
				List<ChartUser> chartUserPreList = chartUserDao.selectByUser(operatorId,userId);
				for(int i = 0; i < chartUserList.size();i++){
						ChartUserDto chartUserDto = chartUserList.get(i);
						chartUserDto.setChartOrder(i);
				}
				Function<ChartUserDto, ChartUser> transfer = (data) -> {
						ChartUser chartUser = new ChartUser();
						chartUser.setChartModeId(data.getChartModeId());
						chartUser.setUserId(userId);
						chartUser.setOperatorId(operatorId);
						chartUser.setLabel(data.getLabel());
						chartUser.setChartOrder(data.getChartOrder());
						return chartUser;
				};

				//region 新增列表 库里没有但上送有
				List<ChartUser> newCollect = chartUserList.stream()
								.filter(chartUserDto ->
												!chartUserPreList.stream().anyMatch(preChartUser ->
														Objects.equals(preChartUser.getChartModeId(),chartUserDto.getChartModeId())
														&&Objects.equals(preChartUser.getLabel(),chartUserDto.getLabel()))
								).map(transfer).collect(Collectors.toList());
				if(newCollect.size() > 0) {
						chartUserDao.saveBatch(newCollect);
				}
				//endregion

				//region 更新列表 库里和本次上送的版本不一样的
				List<ChartUser> updateCollect = chartUserList.stream()
								.filter(chartUserDto ->
												chartUserPreList.stream().anyMatch(preChartUser ->
														Objects.equals(preChartUser.getChartModeId(),chartUserDto.getChartModeId())
																&&Objects.equals(preChartUser.getLabel(),chartUserDto.getLabel()))
								).map(transfer).collect(Collectors.toList());
				if(updateCollect.size() > 0) {
						chartUserDao.updateBatch(updateCollect);
				}
				//endregion

				//region 删除列表 库里有，而本次没有上送的
				List<ChartUser> delCollect = chartUserPreList.stream().filter(chartUser ->
								!chartUserList.stream().anyMatch(preChartUser ->
										Objects.equals(preChartUser.getChartModeId(),chartUser.getChartModeId())
												&&Objects.equals(preChartUser.getLabel(),chartUser.getLabel()))
				).collect(Collectors.toList());
				if(delCollect.size() > 0) {
						chartUserDao.deleteBatch(delCollect);
				}
		}
}
