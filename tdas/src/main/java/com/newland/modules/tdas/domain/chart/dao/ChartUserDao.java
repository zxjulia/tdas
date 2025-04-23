package com.newland.modules.tdas.domain.chart.dao;

import com.newland.modules.tdas.domain.chart.model.ChartUser;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface ChartUserDao extends DefaultMapper<ChartUser> {

		/**
		 * 根据用户查询看板图形模型
		 * @param operatorId
		 * @param userId
		 * @return
		 */
		List<ChartUser> selectByUser(Long operatorId,Long userId);

		/**
		 * 批量删除数据
		 * @param deleteList
		 */
		void deleteBatch(List<ChartUser> deleteList);

		/**
		 * 批量新增数据
		 * @param list
		 */
		void saveBatch(List<ChartUser> list);

		/**
		 * 批量更新数据
		 * @param updateList
		 */
		void updateBatch(List<ChartUser> updateList);

		/**
		 * 根据图形模型id删除图形用户数据
		 */
		void deleteByChartModeId(List<Long> chartModeIdList);
}




