package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.StatisticOrganizationHour;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface StatisticOrganizationHourDao extends DefaultMapper<StatisticOrganizationHour> {

    void batchInsert(@Param("deviceOnlineHourList") List<StatisticOrganizationHour> statisticOrganizationHourList);

    List<StatisticOrganizationHour> countByHourRange(@Param("operatorId") Long operatorId,
                          @Param("orgIds") List<Long> orgIds,
                          @Param("startSummaryHour") String startSummaryHour,
                          @Param("endSummaryHour") String endSummaryHour);


    void deleteBeforeSummaryHour(@Param("summaryHour") String summaryHour);

}
