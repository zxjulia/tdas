package com.newland.modules.tdas.domain.chart.service.impl;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.chart.dao.*;
import com.newland.modules.tdas.domain.chart.model.*;
import com.newland.modules.tdas.domain.chart.service.ChartModeService;
import com.newland.modules.tdas.domain.chart.service.DatasourceModeService;
import com.newland.modules.tdasapi.dto.ChartModeConditionDto;
import com.newland.modules.tdasapi.dto.ChartModeDetailDto;
import com.newland.modules.tdasapi.dto.ChartModeDto;
import com.newland.modules.tdasapi.dto.ChartModeOrderDto;
import com.newland.modules.tdasapi.entity.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
public class ChartModeServiceImpl implements ChartModeService {

    @Autowired
    private ChartModeDao chartModeDao;

    @Autowired
    private ChartModeDetailDao chartModeDetailDao;

    @Autowired
    private DatasourceModeService datasourceModeService;

    @Autowired
    private ChartModeConditionDao chartModeConditionDao;

    @Autowired
    private ChartModeOrderDao chartModeOrderDao;

    @Autowired
    private ChartUserDao chartUserDao;

    @Override
    public void saveChartMode(ChartModeDto chartModeDto) {
        ChartMode chartMode = new ChartMode();
        List<ChartModeDetail> chartModeDetailList = new ArrayList<>();
        ChartModeDetail chartModeDetail;
        ChartModeCondition chartModeCondition;
        ChartModeOrder chartModeOrder;
        BeanUtils.copyProperties(chartModeDto, chartMode);
        chartMode.setCreTime(Instant.now().getEpochSecond());
        chartModeDao.insert(chartMode);
        for (ChartModeDetailDto chartModeDetailDto : chartModeDto.getChartModeDetailList()) {
            chartModeDetail = new ChartModeDetail();
            BeanUtils.copyProperties(chartModeDetailDto, chartModeDetail);
            chartModeDetail.setChartModeId(chartMode.getChartModeId());
            chartModeDetailDao.insert(chartModeDetail);
            chartModeDetailList.add(chartModeDetail);
        }
        if (chartModeDto.getChartModeConditionList() != null) {
            for (ChartModeConditionDto chartModeConditionDto : chartModeDto.getChartModeConditionList()) {
                chartModeCondition = new ChartModeCondition();
                BeanUtils.copyProperties(chartModeConditionDto, chartModeCondition);
                chartModeCondition.setChartModeId(chartMode.getChartModeId());
                chartModeConditionDao.insert(chartModeCondition);
            }
        }
        if(chartModeDto.getChartModeOrderList() != null){
            for(ChartModeOrderDto chartModeOrderDto:chartModeDto.getChartModeOrderList()){
                chartModeOrder = new ChartModeOrder();
                BeanUtils.copyProperties(chartModeOrderDto,chartModeOrder);
                chartModeOrder.setChartModeId(chartMode.getChartModeId());
                chartModeOrderDao.insert(chartModeOrder);
            }
        }
//				chartModeDetailDao.insertList(chartModeDetailList);
    }

    @Override
    public List<ChartModeDetail> findChartModeDetailList(ChartModeDto chartModeDto) {
        return null;
    }

    @Override
    public List<PieDataVo> generatePieChartData(Long operatorId, String oid, Long orgId, ChartModeDto chartModeDto) {

        List<ChartModeDetail> chartModeDetailList = chartModeDetailDao.findChartModeDetail(chartModeDto.getChartModeId());
        List<ChartModeCondition> chartModeConditionList = chartModeConditionDao.findChartModeCondition(chartModeDto.getChartModeId());
        List<ChartModeOrder> chartModeOrderList = chartModeOrderDao.findChartModeOrder(chartModeDto.getChartModeId());

        String xAxis = "";
        List<String> yAxiss = new ArrayList<>();
        List<String> yAxissName = new ArrayList<>();
        String legend = "";
        boolean isGroup = false;
        for (ChartModeDetail chartModeDetail : chartModeDetailList) {
            if (Const.DataType.X_AXIS.equals(chartModeDetail.getDataType())) {
                xAxis = chartModeDetail.getCode();
            }
            if (Const.DataType.Y_AXIS.equals(chartModeDetail.getDataType())) {
                yAxiss.add(chartModeDetail.getCode());
                yAxissName.add(chartModeDetail.getName());
            }
            if (Const.DataType.LEGEND.equals(chartModeDetail.getDataType())) {
                legend = chartModeDetail.getCode();
            }
            if(!Const.DataType.Y_AXIS.equals(chartModeDetail.getDataType())){
                isGroup = true;
            }
        }
        Integer conditionValue = null;
        if (chartModeConditionList != null && chartModeConditionList.size() > 0) {
            conditionValue = chartModeConditionList.get(0).getConditionValue();
        }
        ChartModeOrder chartModeOrder = null;
        if(chartModeOrderList != null && chartModeOrderList.size() > 0){
            chartModeOrder = chartModeOrderList.get(0);
        }
        List<Map> dataList = datasourceModeService.findByTableName(operatorId, oid, orgId, chartModeDto.getTableName(), chartModeDetailList, isGroup, conditionValue, chartModeOrder);
        List<PieDataVo> pieDataVoList = new ArrayList<>();
        PieDataVo pieDataVo;
        if (StringUtils.isNotBlank(legend)) {
            for (Map data : dataList) {
                pieDataVo = new PieDataVo();
                pieDataVo.setName((String) data.get(legend));
                pieDataVo.setValue(((BigDecimal) data.get(yAxiss.get(0))).longValue());
                pieDataVoList.add(pieDataVo);
            }
        } else {
            if (dataList != null && dataList.size() > 0) {
                Map data = dataList.get(0);
                for (int i = 0; i < yAxiss.size(); i++) {
                    pieDataVo = new PieDataVo();
                    pieDataVo.setName(yAxissName.get(i));
                    pieDataVo.setValue(((BigDecimal) data.get(yAxiss.get(i))).longValue());
                    pieDataVoList.add(pieDataVo);
                }
            }
        }
        return pieDataVoList;
    }

    @Override
    public TypicalDataVo generateChartData(Long operatorId, String oid, Long orgId, ChartModeDto chartModeDto) {

        List<ChartModeDetail> chartModeDetailList = chartModeDetailDao.findChartModeDetail(chartModeDto.getChartModeId());
        List<ChartModeCondition> chartModeConditionList = chartModeConditionDao.findChartModeCondition(chartModeDto.getChartModeId());
        List<ChartModeOrder> chartModeOrderList = chartModeOrderDao.findChartModeOrder(chartModeDto.getChartModeId());
        TypicalDataVo typicalDataVo = new TypicalDataVo();
        if (chartModeDetailList.size() > 0) {
            String xAxis = "";
            List<String> yAxiss = new ArrayList<>();
            List<String> yAxisNames = new ArrayList<>();
            String legend = "";
            boolean isGroup = false;
            for (ChartModeDetail chartModeDetail : chartModeDetailList) {
                if (Const.DataType.X_AXIS.equals(chartModeDetail.getDataType())) {
                    xAxis = chartModeDetail.getCode();
                }
                if (Const.DataType.Y_AXIS.equals(chartModeDetail.getDataType())) {
                    yAxiss.add(chartModeDetail.getCode());
                    yAxisNames.add(chartModeDetail.getName());
                }
                if (Const.DataType.LEGEND.equals(chartModeDetail.getDataType())) {
                    legend = chartModeDetail.getCode();
                }
                if(!Const.DataType.Y_AXIS.equals(chartModeDetail.getDataType())){
                    isGroup = true;
                }
            }
            Integer conditionValue = null;
            if (chartModeConditionList != null && chartModeConditionList.size() > 0) {
                conditionValue = chartModeConditionList.get(0).getConditionValue();
            }
            ChartModeOrder chartModeOrder = null;
            if(chartModeOrderList != null && chartModeOrderList.size() > 0){
                chartModeOrder = chartModeOrderList.get(0);
            }
            List<Map> dataList = datasourceModeService.findByTableName(operatorId, oid, orgId, chartModeDto.getTableName(), chartModeDetailList, isGroup, conditionValue, chartModeOrder);

            List<Series> seriesList = new ArrayList<>();
            List<String> xAxisList = new ArrayList<>();
            Series series;
            if (StringUtils.isBlank(legend)) {
                for (int i = 0; i < yAxisNames.size(); i++) {
                    series = new Series();
                    series.setName(yAxisNames.get(i));
                    series.setData(new ArrayList<>());
                    series.setType(chartModeDto.getChartType());
                    seriesList.add(series);
                }
                for (Map data : dataList) {
                    xAxisList.add((String) data.get(xAxis));
                    for (int i = 0; i < yAxiss.size(); i++) {
                        seriesList.get(i).getData().add(((BigDecimal) data.get(yAxiss.get(i))).longValue());
                    }
                }
            } else {
                Map<String, Integer> xAxisMap = new HashMap<>();
                Map<String, Integer> yAxisMap = new HashMap<>();
                for (Map data : dataList) {
                    String xAxisValue = (String) data.get(xAxis);
                    Integer xAxisIndex = xAxisMap.get(xAxisValue);
                    if (xAxisIndex == null) {
                        xAxisIndex = xAxisList.size();
                        xAxisMap.put(xAxisValue, xAxisList.size());
                        xAxisList.add(xAxisValue);
                    }
                    String legendValue = (String) data.get(legend);
                    Integer yAxisIndex = yAxisMap.get(legendValue);
                    if (yAxisIndex == null) {
                        series = new Series();
                        series.setName(legendValue);
                        series.setData(new ArrayList<>());
                        series.setType(chartModeDto.getChartType());
                        for(int i = series.getData().size(); i < xAxisIndex; i++){
                            series.getData().add(0L);
                        }
                        series.getData().add(((BigDecimal) data.get(yAxiss.get(0))).longValue());
                        yAxisMap.put(legendValue,seriesList.size());
                        seriesList.add(series);
                    } else {
                        series = seriesList.get(yAxisIndex);
                        for(int i = series.getData().size(); i < xAxisIndex; i++){
                            series.getData().add(0L);
                        }
                        series.getData().add(((BigDecimal) data.get(yAxiss.get(0))).longValue());
                    }
                }
            }
            typicalDataVo.setXAxisData(xAxisList);
            typicalDataVo.setSeriesList(seriesList);
        }
        return typicalDataVo;
    }

    @Override
    public TableVo generateTableData(Long operatorId, String oid, Long orgId, ChartModeDto chartModeDto) {
        List<ChartModeDetail> chartModeDetailList = chartModeDetailDao.findChartModeDetail(chartModeDto.getChartModeId());
        List<ChartModeCondition> chartModeConditionList = chartModeConditionDao.findChartModeCondition(chartModeDto.getChartModeId());
        List<ChartModeOrder> chartModeOrderList = chartModeOrderDao.findChartModeOrder(chartModeDto.getChartModeId());
        TableVo tableVo = new TableVo();
        List<ColumnVo> columnList = new ArrayList<>();
        Integer conditionValue = null;
        if (chartModeConditionList != null && chartModeConditionList.size() > 0) {
            conditionValue = chartModeConditionList.get(0).getConditionValue();
        }
        boolean isGroup = false;
        // 动态生成列结构
        if (chartModeDetailList != null && chartModeDetailList.size() > 0) {
            for (ChartModeDetail chartModeDetail : chartModeDetailList) {
                ColumnVo columnVo = new ColumnVo();
                columnVo.setLabel(chartModeDetail.getName());
                columnVo.setProp(chartModeDetail.getCode());
                columnList.add(columnVo);
                if(!Const.DataType.Y_AXIS.equals(chartModeDetail.getDataType())){
                    isGroup = true;
                }
            }
            ChartModeOrder chartModeOrder = null;
            if(chartModeOrderList != null && chartModeOrderList.size() > 0){
                chartModeOrder = chartModeOrderList.get(0);
            }
            List<Map> dataList = datasourceModeService.findByTableName(operatorId, oid, orgId, chartModeDto.getTableName(), chartModeDetailList, isGroup, conditionValue, chartModeOrder);
            tableVo.setColumnList(columnList);
            tableVo.setDataList(dataList);
        }
        return tableVo;
    }

    @Override
    public List<ChartModeVo> findChartModeByMenu(Long operatorId, String menuCode) {
        return chartModeDao.findByMenuCode(operatorId, menuCode);
    }


    @Override
    public List<ChartModeVo> findDashBoardChart(Long operatorId, Long userId) {
        List<ChartModeVo> chartModeList = chartModeDao.findDashBoardChart(operatorId, userId);
        List<ChartModeVo> filterList = chartModeList.stream().filter(chartModeVo -> (chartModeVo.getChartModeId() != -1 && StringUtils.isNotBlank(chartModeVo.getDatasourceCode()))||(chartModeVo.getChartModeId() == -1 && StringUtils.isNotBlank(chartModeVo.getLabel()))).collect(Collectors.toList());
        return filterList;
    }


    @Override
    public void saveChartMode(Long operatorId, String oid, List<ChartModeDto> chartModeList) {
        List<ChartMode> chartModePreList = chartModeDao.findByOperatorId(operatorId);
        for (int i = 0; i < chartModeList.size(); i++) {
            ChartModeDto chartModeDto = chartModeList.get(i);
            chartModeDto.setChartOrder(i);
        }
        Function<ChartModeDto, ChartMode> transfer = (data) -> {
            ChartMode chartMode = new ChartMode();
            chartMode.setChartModeId(data.getChartModeId());
            chartMode.setOperatorId(operatorId);
            chartMode.setChartOrder(data.getChartOrder());
            return chartMode;
        };

        //region 新增列表 库里没有但上送有
        List<ChartMode> newCollect = chartModeList.stream()
                .filter(chartModeDto ->
                        !chartModePreList.stream().anyMatch(chartMode ->
                                chartMode.getChartModeId()
                                        .equals(chartModeDto.getChartModeId()))
                ).map(transfer).collect(Collectors.toList());
        if (newCollect.size() > 0) {
            chartModeDao.saveBatch(newCollect);
        }
        //endregion

        //region 更新列表 库里和本次上送的版本不一样的
        List<ChartMode> updateCollect = chartModeList.stream()
                .filter(chartModeDto ->
                        chartModePreList.stream().anyMatch(preChartMode ->
                                preChartMode.getChartModeId()
                                        .equals(chartModeDto.getChartModeId()))
                ).map(transfer).collect(Collectors.toList());
        if (updateCollect.size() > 0) {
            chartModeDao.updateBatch(updateCollect);
        }
        //endregion

        //region 删除列表 库里有，而本次没有上送的
        List<ChartMode> delCollect = chartModePreList.stream().filter(preChartMode ->
                !chartModeList.stream().anyMatch(chartModeDto ->
                        preChartMode.getChartModeId()
                                .equals(chartModeDto.getChartModeId()))
        ).collect(Collectors.toList());
        if (delCollect.size() > 0) {
            chartModeDao.deleteBatch(delCollect);
            List chartModeIds = new ArrayList();
            for(ChartMode chartMode:delCollect){
                chartModeIds.add(chartMode.getChartModeId());
            }
            chartModeDetailDao.deleteByChartModeId(chartModeIds);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteChartMode(List<Long> chartModeIdList) {
        chartModeDao.batchDelete(chartModeIdList);
        chartModeDetailDao.deleteByChartModeId(chartModeIdList);
        chartModeConditionDao.deleteByChartModeId(chartModeIdList);
        chartUserDao.deleteByChartModeId(chartModeIdList);
    }
}
