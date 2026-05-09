package com.newland.modules.tdas.domain.datacollection.service;

import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;

public interface MapSdkUsageStatsService {
	public void saveMapSdkUsage(DataObj dataObj, String sn, String oid, DeviceBindEntity deviceBindInfo);
}
