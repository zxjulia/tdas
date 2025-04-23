package com.newland.modules.tdas.domain.chart.dao;

import com.newland.modules.tdas.domain.chart.model.ChartModeDetail;
import com.newland.modules.tdas.domain.chart.model.ChartModeOrder;
import com.newland.modules.tdas.domain.chart.model.DatasourceMode;
import com.newland.modules.tdas.domain.chart.vo.DatasourceDataVo;
import com.newland.modules.tdas.domain.chart.vo.DatasourceVo;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 通用 Mapper 代码生成器
 *
 * @author mapper-generator
 */
@Repository
public interface DatasourceModeDao extends DefaultMapper<DatasourceMode> {

    List<DatasourceVo> findGroupByDatasource();

    List<DatasourceDataVo> findByDatasource(String datasourceCode, Integer dataType);

    /**
     * 查询表数据
     *
     * @param oid
     * @param orgIds
     * @param tableName
     * @param chartModeDetailList 表字段明细
     * @param isGroup
     * @param conditionValue
     * @param chartModeOrder
     * @param xAxis
     * @param legend
     * @return
     */
    List<Map> selectByTable(String oid, List<Long> orgIds, String tableName, List<ChartModeDetail> chartModeDetailList,boolean isGroup, Integer conditionValue, ChartModeOrder chartModeOrder,String xAxis,String legend);
}




