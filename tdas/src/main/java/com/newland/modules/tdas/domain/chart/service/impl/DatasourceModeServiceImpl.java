package com.newland.modules.tdas.domain.chart.service.impl;

import com.newland.modules.authorizationapi.api.OrganizationApiService;
import com.newland.modules.authorizationapi.common.CharacterEnum;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.chart.dao.DatasourceModeDao;
import com.newland.modules.tdas.domain.chart.model.ChartModeDetail;
import com.newland.modules.tdas.domain.chart.model.ChartModeOrder;
import com.newland.modules.tdas.domain.chart.service.DatasourceModeService;
import com.newland.modules.tdas.domain.chart.vo.DatasourceDataVo;
import com.newland.modules.tdas.domain.chart.vo.DatasourceVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/17 9:46
 * @description：
 * @modified By：
 * @version: $
 */
@Service
public class DatasourceModeServiceImpl implements DatasourceModeService {

		@Autowired
		private DatasourceModeDao datasourceModeDao;

		@Autowired
		private OrganizationApiService organizationApiService;

		@Override
		public List<DatasourceVo> findDatasourceList() {
				return datasourceModeDao.findGroupByDatasource();
		}

		@Override
		public List<DatasourceDataVo> findDatasourceModeList(String datasource, Integer dataType) {
				return datasourceModeDao.findByDatasource(datasource,dataType);
		}

		@Override
		public List<Map> findByTableName(Long operatorId, String oid, Long orgId, String tableName, List<ChartModeDetail> chartModeDetailList, boolean isGroup, Integer conditionValue, ChartModeOrder chartModeOrder) {
				List<Long> orgIds = organizationApiService.getAllSubOrgIds(orgId, CharacterEnum.OPERATOR.getCode(),operatorId,true);
				String xAxis = "";
				String legend = "";
				for(ChartModeDetail chartModeDetail:chartModeDetailList){
					if(Const.DataType.X_AXIS.equals(chartModeDetail.getDataType())){
						xAxis = chartModeDetail.getCode();
					}
					if(Const.DataType.LEGEND.equals(chartModeDetail.getDataType())){
						legend = chartModeDetail.getCode();
					}
				}
				List<Map> dataList = datasourceModeDao.selectByTable(oid, orgIds, tableName, chartModeDetailList, isGroup, conditionValue, chartModeOrder,xAxis ,legend );
				return dataList;
		}
}
