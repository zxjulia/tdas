package com.newland.modules.tdas.domain.chart.dao;

import com.newland.modules.tdas.domain.chart.model.ChartModeCondition;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface ChartModeConditionDao extends DefaultMapper<ChartModeCondition> {

		/**
		 * 根据图形模型id查询筛选条件
		 * @param chartModeId
		 * @return
		 */
		List<ChartModeCondition> findChartModeCondition(@Param("chartModeId")Long chartModeId);


		/**
		 * 根据图形模型id删除筛选条件
		 * @param chartModeIdList
		 */
		void deleteByChartModeId(List<Long> chartModeIdList);
}




