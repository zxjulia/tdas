package com.newland.modules.tdasapi.api;

import com.github.pagehelper.PageInfo;
import com.newland.modules.tdasapi.dto.*;
import com.newland.modules.tdasapi.entity.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/16 19:36
 * @description：数据中心api
 * @modified By：
 * @version: $
 */
public interface DataCenterApi {
    
    String prefix = "/api/datacenter";

    /**
     * Synchronize device information
     *
     * @param oid           OID of an operator
     * @param devSn         Device sn
     * @param deviceInfoDto Device information|X1NL00000081
     * @return
     */
    @PostMapping(value =prefix + "/sync/oid/{oid}/device/{devSn}")
    public void syncDeviceInfo(@PathVariable(name = "oid") String oid,
                               @PathVariable(name = "devSn") String devSn,
                               @RequestBody DeviceInfoDto deviceInfoDto);

    /**
     * 提供给geo服务刷掉越界经纬度数据
     */
    @PostMapping(value=prefix + "/flushGeoLocation")
    public void flushGeoLocation(@RequestBody FlushGeoLocationDto flushGeoLocationDto);
}
