package com.newland.modules.tdas.domain.chart.service;

import com.newland.modules.tdas.domain.chart.model.ChartModeDetail;
import com.newland.modules.tdas.domain.chart.model.ChartModeOrder;
import com.newland.modules.tdas.domain.chart.vo.DatasourceDataVo;
import com.newland.modules.tdas.domain.chart.vo.DatasourceVo;

import java.util.List;
import java.util.Map;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/17 9:43
 * @description：数据模型
 * @modified By：
 * @version: $
 */
public interface DatasourceModeService {

		/**
		 * 查询所有数据模型
		 * @return
		 */
		List<DatasourceVo> findDatasourceList();

		/**
		 * 查询数据模型对应的数据列
		 * @param datasource
		 * @param dataType
		 * @return
		 */
		List<DatasourceDataVo> findDatasourceModeList(String datasource,Integer dataType);


		/**
		 * 根据表名，x轴，y轴对应列查询数据
		 *
		 *
		 * @param operatorId
		 * @param oid
		 * @param orgId
		 * @param tableName 表名
		 * @param chartModeDetailList 表字段明细
		 * @param isGroup 是否group by
		 * @param chartModeOrder 排序
		 * @return
		 */
		List<Map> findByTableName(Long operatorId, String oid, Long orgId, String tableName, List<ChartModeDetail> chartModeDetailList,boolean isGroup, Integer conditionValue, ChartModeOrder chartModeOrder);

}
