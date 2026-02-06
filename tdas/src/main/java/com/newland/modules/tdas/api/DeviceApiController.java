package com.newland.modules.tdas.api;

import com.github.pagehelper.PageInfo;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.model.DeviceOnlineHourDetail;
import com.newland.modules.tdas.domain.datacenter.service.StatisticDevMonthService;
import com.newland.modules.tdas.domain.datacenter.service.StatisticDevService;
import com.newland.modules.tdas.domain.datacenter.service.StatisticOperatorDailyService;
import com.newland.modules.tdas.domain.datacollection.PreviousResult;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBService;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBV3Service;
import com.newland.modules.tdas.domain.datacollection.service.StatusDeviceService;
import com.newland.modules.tdasapi.dto.DeviceLocationModifyDto;
import com.newland.modules.tdasapi.dto.DeviceRuntimeDto;
import com.newland.modules.tdasapi.dto.OperatorModelTrendDto;
import com.newland.modules.tdasapi.dto.SimSignalStrengthDto;
import com.newland.modules.tdasapi.entity.*;
import org.fty.web.base.dao.Pageable;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.springframework.beans.BeanUtils;
import lombok.extern.slf4j.Slf4j;
import org.fty.web.base.exception.AppBizException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


/**
 * device analysis
 *
 * @author ：zengxx
 * @date ：Created in 2021/11/16 15:06
 * @description：
 * @modified By：
 * @version: $
 * @ignore
 */
@Slf4j
@RestController
@RequestMapping("/api/device")
public class DeviceApiController {

    @Autowired
    private StatisticOperatorDailyService statisticOperatorDailyService;

    @Autowired
    private StatisticDevMonthService statisticDevMonthService;
    @Autowired
    private LocalDBV3Service localDBSV3Service;
    @Autowired
    private StatusDeviceService statusDeviceService;
    @Autowired
    private StatisticDevService statisticDevService;


    @Autowired
    private DistributedLockHandler distributedLockHandler;




    @PostMapping(value =  "/posp/data/oid/{oid}/device/{sn}/recoder")
    public void recodeDataUploadFromPosp(@PathVariable("oid") String oid,
                                         @PathVariable("sn") String sn,
                                         @RequestParam(name = "content")String content) throws AppBizException {
        log.info("Receive data upload from posp");
        log.info("content: " + content);
        Boolean lock = distributedLockHandler.tryLock(Const.DISTRIBUTED_LOCK_HEAD_XTMS + oid+sn, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
        if(!lock){
            log.info("Operator[{}] device[{}] has sync data.",oid,sn);
            return;
        }
        try {
            localDBSV3Service.saveRecord(oid, sn, content, Const.TdasVersion.V2);
        }finally {
            distributedLockHandler.freeLock(Const.DISTRIBUTED_LOCK_HEAD_XTMS + oid+sn);
        }

    }

    /**
     * 修改地理位置信息
     * @param deviceLocationModifyDto
     * @throws AppBizException
     */
    @PostMapping(value =  "/location/modify")
    public void modifyDevLocation(@RequestBody DeviceLocationModifyDto deviceLocationModifyDto) throws AppBizException {
        statusDeviceService.modifyDevLocation(deviceLocationModifyDto);
    }


    /**
     * 同步运行时数据
     * @param deviceRuntimeDto
     * @throws AppBizException
     */
    @PostMapping(value =  "/sync/runtime")
    public void syncRuntime(@RequestBody DeviceRuntimeDto deviceRuntimeDto) throws AppBizException {
        statusDeviceService.syncRuntimeInfo(deviceRuntimeDto);
    }

}
