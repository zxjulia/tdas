package com.newland.modules.tdas.api;


import com.github.pagehelper.PageInfo;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dto.DeviceActiveMonthDto;
import com.newland.modules.tdas.domain.datacenter.service.*;
import com.newland.modules.tdas.domain.datacollection.entity.StatusDeviceVo;
import com.newland.modules.tdas.domain.datacollection.service.BatteryInfoService;
import com.newland.modules.tdas.domain.datacollection.service.StatusDeviceService;
import com.newland.modules.tdasapi.dto.*;
import com.newland.modules.tdasapi.entity.*;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.dao.Pageable;
import org.fty.web.base.exception.AppBizException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * data center
 *
 * @author ：zengxx
 * @date ：Created in 2021/11/16 15:06
 * @description：数据中心
 * @modified By：
 * @version: $
 * @ignore
 */
@RestController
@RequestMapping("/api/battery")
public class BatteryApiController {



    @Autowired
    private BatteryInfoService batteryInfoService;


    /**
     * Battery status init to health
     * @param oid
     * @param devSn
     */
    @PostMapping("/oid/{oid}/device/{devSn}/battery/init/health")
    void initHealth(@PathVariable(name = "oid") String oid,
                    @PathVariable(name = "devSn") String devSn){
        batteryInfoService.initHealth(oid,devSn);
    }


    /**
     * Battery status init to health
     * @param oid
     * @param devSn
     */
    @PostMapping("/oid/{oid}/device/{devSn}/battery/sync")
    void syncBattery(@PathVariable(name = "oid") String oid,
                     @PathVariable(name = "devSn") String devSn,
                     @RequestBody BatterySyncDto batterySyncDto){
        batteryInfoService.syncInfo(oid,devSn,batterySyncDto);
    }

}
