package com.newland.modules.tdas.domain.chart.service;

import com.newland.modules.tdas.domain.chart.model.ChartModeDetail;
import com.newland.modules.tdasapi.dto.ChartModeDto;
import com.newland.modules.tdasapi.entity.ChartModeVo;
import com.newland.modules.tdasapi.entity.ChartUserDto;
import com.newland.modules.tdasapi.entity.PieDataVo;
import com.newland.modules.tdasapi.entity.TypicalDataVo;

import java.util.List;

public interface ChartUserService {

		/**
		 * 保存用户图形列表
		 * @param operatorId 运营商id
		 * @param userId 用户id
		 * @param chartUserList 用户图形列表数据
		 */
		public void saveChartUser(Long operatorId,Long userId,List<ChartUserDto> chartUserList);

}
