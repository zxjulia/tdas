package com.newland.modules.tdas.domain.datacenter.service;


import com.newland.modules.tdas.domain.datacollection.vo.DeviceSummaryResult;
import com.newland.modules.tdasapi.dto.DeviceInfoDto;
import com.newland.modules.tdasapi.dto.SimSignalStrengthDto;
import com.newland.modules.tdasapi.dto.StatusDeviceQuery;
import com.newland.modules.tdasapi.entity.OperatorModemVo;
import com.newland.modules.tdasapi.entity.SimSignalStrengthVo;

import java.util.List;

public interface StatisticDevService {

    OperatorModemVo summaryTrafficCount(String oid, String summaryDate);

    /**
     * 同步终端信息
     * @param oid
     * @param deviceInfoDto
     */
    void syncDeviceInfo(String oid,DeviceInfoDto deviceInfoDto);

    List<DeviceSummaryResult> summaryDeviceAvgSimSignalBySn(String oid, StatusDeviceQuery statusDeviceQuery);


    List<SimSignalStrengthVo> summaryDeviceAvgSimSignal(String oid, SimSignalStrengthDto dto);

}
