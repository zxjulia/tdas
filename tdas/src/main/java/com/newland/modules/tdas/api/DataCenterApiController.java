package com.newland.modules.tdas.api;


import com.github.pagehelper.PageInfo;
import com.mysql.cj.exceptions.ClosedOnExpiredPasswordException;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.dto.DeviceActiveMonthDto;
import com.newland.modules.tdas.domain.datacenter.service.*;
import com.newland.modules.tdas.domain.datacollection.PreviousResult;
import com.newland.modules.tdas.domain.datacollection.entity.StatusDeviceVo;
import com.newland.modules.tdas.domain.datacollection.service.BatteryInfoService;
import com.newland.modules.tdas.domain.datacollection.service.StatusDeviceService;
import com.newland.modules.tdasapi.dto.*;
import com.newland.modules.tdasapi.entity.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.dao.Pageable;
import org.fty.web.base.distributed.DistributedLockHandler;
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
@Slf4j
@RequestMapping("/api/datacenter")
public class DataCenterApiController {


    @Autowired
    private StatisticDevService statisticDevService;


    @Autowired
    private DistributedLockHandler distributedLockHandler;

    @Autowired
    private StatusDeviceService statusDeviceService;

    //分布式锁
    public static final String DISTRIBUTED_LOCK_HEAD_SYNC = "TDAS-TRANS-SYNC";



    /**
     * Synchronize device information
     *
     * @param oid       OID of an operator
     * @param devSn     Device sn
     * @param deviceInfoDto Device information|X1NL00000081
     * @return
     */
    @PostMapping(value = "/sync/oid/{oid}/device/{devSn}")
    public void syncDeviceInfo(@PathVariable(name = "oid") String oid,
                               @PathVariable(name = "devSn") String devSn,
                               @RequestBody DeviceInfoDto deviceInfoDto) {
        Boolean lock = distributedLockHandler.tryLock(DISTRIBUTED_LOCK_HEAD_SYNC+ oid+devSn, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
        if(!lock){
            log.debug("Operator[{}] device[{}] has sync data.",oid,devSn);
            return;
        }
        statisticDevService.syncDeviceInfo(oid,deviceInfoDto);
    }

    /**
     * 提供给geo服务刷掉越界经纬度数据
     */
    @PostMapping("/flushGeoLocation")
    public void flushGeoLocation(@RequestBody FlushGeoLocationDto flushGeoLocationDto) {
        statusDeviceService.flushDeviceStatus(flushGeoLocationDto);
    }

}
