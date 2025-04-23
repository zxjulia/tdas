package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevDao;
import com.newland.modules.tdas.domain.datacenter.dao.StatisticDevMonthDao;
import com.newland.modules.tdas.domain.datacenter.dto.DeviceActiveMonthDto;
import com.newland.modules.tdas.domain.datacenter.model.StatisticDev;
import com.newland.modules.tdas.domain.datacenter.service.StatisticDevMonthService;
import com.newland.modules.tdas.feign.authorization.RemoteOrganizationApiService;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.entity.*;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/16 18:21
 * @description：设备月统计数据
 * @modified By：
 * @version: $
 */
@Service
public class StatisticDevMonthServiceImpl implements StatisticDevMonthService {

    private static final String DATE_FORMAT = "yyyyMMdd";

    @Autowired
    private StatisticDevMonthDao statisticDevMonthDao;

    @Autowired
    private StatisticAppDao statisticAppDao;

    @Autowired
    private StatisticDevDao statisticDevDao;

    @Autowired
    private RemoteOrganizationApiService organizationApiService;


    @Override
    public CardTradeVo queryCardTradeData(String oid, Long orgId, String devSn, String beginDate, String endDate) {
        List<String> summaryMonthList = DateUtils.getMonthList(beginDate, endDate);
        CardTradeVo cardTradeVo = statisticDevMonthDao.queryCardTradeData(oid, orgId, devSn, summaryMonthList);
        String today = DateUtils.zeroZoneDate();
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        //如果结束日期为当天则补上当天数据
        if (endDate.equals(today)) {
            StatisticDev statisticDev = statisticDevDao.findByDevAndDate(tableHash, oid, endDate, orgId, devSn);
            Long traffic = statisticAppDao.summaryStatisticAppTraffic(tableHash, oid, devSn, endDate);
            traffic = traffic == null ? 0L : traffic;
            if (statisticDev != null) {
                Long contactCount = statisticDev.getContactCountLast() >= statisticDev.getContactCountFirst() ? statisticDev.getContactCountLast() - statisticDev.getContactCountFirst() : statisticDev.getContactCountLast();
                Long contactLessCount = statisticDev.getContactlessCountLast() >= statisticDev.getContactlessCountFirst() ? statisticDev.getContactlessCountLast() - statisticDev.getContactlessCountFirst() : statisticDev.getContactlessCountLast();
                Long swipCount = statisticDev.getSwipCountLast() >= statisticDev.getSwipCountFirst() ? statisticDev.getSwipCountLast() - statisticDev.getSwipCountFirst() : statisticDev.getSwipCountLast();
                cardTradeVo.setContactCount(cardTradeVo.getContactCount() + contactCount);
                cardTradeVo.setContactLessCount(cardTradeVo.getContactLessCount() + contactLessCount);
                cardTradeVo.setSwipCount(cardTradeVo.getSwipCount() + swipCount);
                cardTradeVo.setTraffic(cardTradeVo.getTraffic() + traffic);
            }
        }
        return cardTradeVo;
    }

    @Override
    public ChartDataVo summaryOnlineDevice(int dateRange, String oid, Integer onlineDay) {
        LocalDate beginDateTime = DateUtils.monthDelta(LocalDate.now(), 1 - dateRange);
        String beginDate = DateUtils.format(beginDateTime);
        String endDate = DateUtils.format();
        List<String> summaryMonthList = DateUtils.getMonthList(beginDate, endDate);
        Collections.sort(summaryMonthList);
        List<OperatorOnlineVo> operatorOnlineVoList = new ArrayList<>();
        for(String month : summaryMonthList) {
            OperatorOnlineVo singleMonthData = statisticDevMonthDao.summaryOnlineDevice(oid, month, onlineDay);
            if(singleMonthData == null || StringUtils.isBlank(singleMonthData.getSummaryMonth())) {
                singleMonthData = new OperatorOnlineVo();
                singleMonthData.setSummaryMonth(month);
                if(singleMonthData.getActiveCount() == null) {
                    singleMonthData.setActiveCount(0L);
                }
            }
            operatorOnlineVoList.add(singleMonthData);
        }
        List<String> xAxisData = new ArrayList<>();
        List<Long> yAxisData = new ArrayList<>();
        operatorOnlineVoList.forEach(operatorOnlineVo -> {
            xAxisData.add(operatorOnlineVo.getSummaryMonth());
            yAxisData.add(operatorOnlineVo.getActiveCount());
        });
        ChartDataVo chartDataVo = new ChartDataVo();
        chartDataVo.setXAxisData(xAxisData);
        chartDataVo.setYAxisData(yAxisData);
        return chartDataVo;
    }

    @Override
    public StatisticDimensionVo summaryOnlineDeviceModel(int dateRange, String oid, Integer onlineDay) {
        LocalDate beginDateTime = DateUtils.monthDelta(LocalDate.now(), 1 - dateRange);
        String beginDate = DateUtils.format(beginDateTime);
        String endDate = DateUtils.format();
        List<String> summaryMonthList = DateUtils.getMonthList(beginDate, endDate);
        Collections.sort(summaryMonthList);
        List<OperatorOnlineVo> operatorOnlineVoList = new ArrayList<>();
        List<OperatorOnlineModelVo> operatorOnlineModelVoList = new ArrayList<>();
        for(String month : summaryMonthList) {
            OperatorOnlineVo  vo = statisticDevMonthDao.summaryOnlineDevice(oid, month, onlineDay);
            List<OperatorOnlineModelVo> modelVos = statisticDevMonthDao.summaryOnlineDeviceByModel(oid, month, onlineDay);
            if(vo != null) {
                operatorOnlineVoList.add(vo);
            }
            if(modelVos != null) {
                operatorOnlineModelVoList.addAll(modelVos);
            }
        }
        List<String> xAxisData = new ArrayList<>();
        List<GroupData> groupDataList = new ArrayList<>();
        Map map = new HashMap();
        //填充横轴数据
        for (int i = 0; i < dateRange; i++) {
            String summaryDate = beginDateTime.format(Const.FMT_DAY_SHORT);
            summaryDate = summaryDate.substring(0, 6);
            beginDateTime = beginDateTime.plusMonths(1);
            xAxisData.add(summaryDate);
            GroupData groupData = new GroupData();
            groupData.setGroupId(summaryDate);
            groupData.setValue(0L);
            groupDataList.add(groupData);
            Map dataMap = new HashMap();
            dataMap.put("value", 0L);
            dataMap.put("dataList", new ArrayList<>());
            map.put(summaryDate, dataMap);
        }

        List<DrillDownData> drillDownDataList = new ArrayList<>();
        operatorOnlineVoList.forEach(operatorOnlineVo -> {
            for (GroupData groupData : groupDataList) {
                if (groupData.getGroupId().equals(operatorOnlineVo.getSummaryMonth())) {
                    groupData.setValue(operatorOnlineVo.getActiveCount());
                    break;
                }
            }
        });
        operatorOnlineModelVoList.forEach(operatorOnlineModelVo -> {
            String summaryMonth = operatorOnlineModelVo.getSummaryMonth();
            Map dataMap = (Map) map.get(summaryMonth);
            if (dataMap != null) {
                List<List> dataList = (List) dataMap.get("dataList");
                List data = new ArrayList();
                data.add(operatorOnlineModelVo.getModelCode());
                data.add(operatorOnlineModelVo.getActiveCount());
                dataList.add(data);
            }
        });
        xAxisData.forEach(xAxis -> {
            Map dataMap = (Map) map.get(xAxis);
            DrillDownData drillDownData = new DrillDownData();
            drillDownData.setDataGroupId(xAxis);
            drillDownData.setData((List) dataMap.get("dataList"));
            drillDownDataList.add(drillDownData);
        });
        StatisticDimensionVo statisticDimensionVo = new StatisticDimensionVo();
        statisticDimensionVo.setXAxisData(xAxisData);
        statisticDimensionVo.setGroupData(groupDataList);
        statisticDimensionVo.setDrillDownData(drillDownDataList);
        return statisticDimensionVo;
    }

    @Override
    public PageInfo<DeviceActiveMonthVo> findByCondition(DeviceActiveMonthDto deviceActiveMonthDto, String oid, String summaryMonth, Integer onlineDay, Integer dateRange) {
        LocalDate beginDateTime = DateUtils.monthDelta(LocalDate.now(), 1 - dateRange);
        String beginDate = DateUtils.format(beginDateTime);
        String endDate = DateUtils.format();
        List<String> summaryMonthList = DateUtils.getMonthList(beginDate, endDate);
        PageInfo<DeviceActiveMonthVo> pageInfo = PageHelper.startPage(deviceActiveMonthDto.getPageNo(), deviceActiveMonthDto.getPageSize()).doSelectPageInfo(
                () -> statisticDevMonthDao.findByCondition(oid, summaryMonth, onlineDay, summaryMonthList)
        );
        return pageInfo;
    }

    @Override
    public List<OperatorMonthActivityDeviceVo> summaryOperatorActivityDevice(List<String> oids, String summaryMonth, Integer onlineDay) {
        return statisticDevMonthDao.summaryOperatorActivityDevice(oids,summaryMonth,onlineDay);
    }
}
