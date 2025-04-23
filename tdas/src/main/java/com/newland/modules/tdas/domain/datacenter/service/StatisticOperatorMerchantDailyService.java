package com.newland.modules.tdas.domain.datacenter.service;


import com.newland.modules.tdasapi.dto.OperatorModelTrendDto;
import com.newland.modules.tdasapi.entity.OperatorMerchantTrendDayVo;
import com.newland.modules.tdasapi.entity.OperatorMerchantVo;

import java.util.List;


public interface StatisticOperatorMerchantDailyService {

    /**
     * 根据机构或者代理商查询商户活跃数，新增商户数按天趋势数据
     */
    List<OperatorMerchantTrendDayVo> findByOperatorMerchantTrendDay(Long operatorId, String oid, Long orgId, String endDate, OperatorModelTrendDto operatorModelTrendDto);

    /**
     * 汇总各个运营商的活跃商户数
     * @param oids
     * @param summaryDate
     * @return
     */
    List<OperatorMerchantVo> summaryMerchantByOids(List<String> oids,String summaryDate);
}
