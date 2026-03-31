package com.newland.modules.tdas.domain.datacollection.service;

import com.newland.modules.estatequeryapi.domain.operator.vo.DeviceOnlineCfgVo;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;

public interface DeviceNetworkStatsService {

	void save(DataObj dataObj, String oid, DeviceOnlineCfgVo deviceOnlineCfgVo);


}
