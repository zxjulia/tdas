package com.newland.modules.tdas.domain.datacollection.dao;

import com.newland.modules.tdas.domain.datacollection.model.DeviceNetworkStats;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface DeviceNetworkStatsDao extends DefaultMapper<DeviceNetworkStats> {

    DeviceNetworkStats selectByDevSnAndYearWeek(@Param("oid") String oid, @Param("devSn")String devSn, @Param("yearWeek")Integer yearWeek);

}




