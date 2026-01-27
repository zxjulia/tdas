package com.newland.modules.tdas.domain.datacollection.dao;

import com.newland.modules.tdas.domain.datacollection.model.DeviceNetworkStatsEvent;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface DeviceNetworkStatsEventDao extends DefaultMapper<DeviceNetworkStatsEvent> {

    void saveBatch(List<DeviceNetworkStatsEvent> list);

}




