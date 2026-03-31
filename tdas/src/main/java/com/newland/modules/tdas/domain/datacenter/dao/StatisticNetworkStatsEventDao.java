package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.StatisticNetworkStatsEvent;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface StatisticNetworkStatsEventDao extends DefaultMapper<StatisticNetworkStatsEvent> {

    void batchInsert(@Param("startTime")Long startTime, @Param("endTime")Long endTime, @Param("creTime") Long creTime);

    void batchUpdate(@Param("startTime")Long startTime, @Param("endTime")Long endTime, @Param("creTime") Long creTime);

}




