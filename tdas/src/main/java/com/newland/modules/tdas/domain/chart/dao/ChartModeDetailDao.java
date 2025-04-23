package com.newland.modules.tdas.domain.chart.dao;

import com.newland.modules.tdas.domain.chart.model.ChartModeDetail;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface ChartModeDetailDao extends DefaultMapper<ChartModeDetail> {
		/**
		 * 根据图形模型id查询明细列表
		* @param chartModeId
		 * @return
		 */
		List<ChartModeDetail> findChartModeDetail(Long chartModeId);

		/**
		 * 根据图形模型id删除明细列表
		 * @param chartModeIdList
		 */
		void deleteByChartModeId(List<Long> chartModeIdList);
}




