package com.newland.modules.tdas.domain.datacenter.service;



import com.newland.modules.tdasapi.entity.CardTradeVo;
import com.newland.modules.tdasapi.entity.ConvensionsVo;
import com.newland.modules.tdasapi.entity.TrafficTrendVo;
import org.fty.web.base.exception.AppBizException;

import java.util.List;


public interface StatisticDevDailyService {

    /**
     * query traffic trend data
     * @param oid
     * @param orgId
     * @param endDate
     * @param trendDays
     * @return
     */
    public List<TrafficTrendVo> queryTrafficTrend(String oid, Long orgId, String devSn, String endDate, int trendDays, String dateUnit) throws AppBizException;

    /**
     * query every card type trade count
     * @param oid
     * @param orgId
     * @param beginDate
     * @param endDate
     * @return
     */
    //public CardTradeVo queryCardTradeData(String oid, Long orgId, String devSn, String beginDate, String endDate);

    /**
     * query convensions
     * @param oid
     * @param orgId
     * @param endDate
     * @param trendDays
     * @return
     */
    public List<ConvensionsVo> queryConversions(String oid, Long orgId, String devSn, String endDate, int trendDays);

    public List<String> selectAllModelCode(String oid,Long operatorId,Long orgId);

}
