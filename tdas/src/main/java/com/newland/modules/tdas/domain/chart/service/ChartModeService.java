package com.newland.modules.tdas.domain.chart.service;

import com.newland.modules.tdas.domain.chart.model.ChartMode;
import com.newland.modules.tdas.domain.chart.model.ChartModeDetail;
import com.newland.modules.tdasapi.dto.ChartModeDto;
import com.newland.modules.tdasapi.entity.*;

import java.util.List;

public interface ChartModeService {

    public void saveChartMode(ChartModeDto chartModeDto);

    public List<ChartModeDetail> findChartModeDetailList(ChartModeDto chartModeDto);

    /**
     * 生成饼图数据
     *
     * @param operatorId
     * @param oid
     * @param orgId
     * @param chartModeDto
     * @return
     */
    public List<PieDataVo> generatePieChartData(Long operatorId, String oid, Long orgId, ChartModeDto chartModeDto);

    /**
     * 生成柱状图和线图数据
     *
     * @param operatorId
     * @param oid
     * @param orgId
     * @param chartModeDto
     * @return
     */
    public TypicalDataVo generateChartData(Long operatorId, String oid, Long orgId, ChartModeDto chartModeDto);

    /**
     * 生成表格数据
     *
     * @param operatorId
     * @param oid
     * @param orgId
     * @param chartModeDto
     * @return
     */
    public TableVo generateTableData(Long operatorId, String oid, Long orgId, ChartModeDto chartModeDto);

    /**
     * 根据菜单查找图形模型
     *
     * @param operatorId 运营商id
     * @param menuCode   菜单编码
     * @return
     */
    public List<ChartModeVo> findChartModeByMenu(Long operatorId, String menuCode);

    /**
     * 查询用户看板图形模型列表
     *
     * @param operatorId 运营商id
     * @param userId     用户id
     * @return
     */
    public List<ChartModeVo> findDashBoardChart(Long operatorId, Long userId);


    /**
     * 保存图形列表
     * @param operatorId    运营商id
     * @param oid           运营商oid
     * @param chartModeList 图形列表数据
     */
    public void saveChartMode(Long operatorId, String oid, List<ChartModeDto> chartModeList);

    /**
     * 删除图形模型及明细
     *
     * @param chartModeIdList
     */
    public void deleteChartMode(List<Long> chartModeIdList);
}
