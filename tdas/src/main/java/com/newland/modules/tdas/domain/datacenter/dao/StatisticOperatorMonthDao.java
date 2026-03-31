package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.StatisticOperatorMonth;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author linbin
 * @since 2026-03-04
 */
@Repository
public interface StatisticOperatorMonthDao extends DefaultMapper<StatisticOperatorMonth> {

    void aggregateMonthlyDataToOperatorTable(@Param("summaryMonth")String summaryMonth);
}
