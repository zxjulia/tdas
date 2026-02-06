package com.newland.modules.tdasapi.api;

import com.github.pagehelper.PageInfo;
import com.newland.modules.tdasapi.dto.DeviceLocationModifyDto;
import com.newland.modules.tdasapi.dto.DeviceRuntimeDto;
import com.newland.modules.tdasapi.dto.OperatorModelTrendDto;
import com.newland.modules.tdasapi.entity.*;
import org.fty.web.base.dao.Pageable;
import org.fty.web.base.exception.AppBizException;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * device analysis
 *
 * @author ：zengxx
 * @date ：Created in 2021/11/16 15:06
 * @modified By：
 * @version: $
 */
public interface DeviceAnalyzeApi {

    String prefix = "/api/device";


    /**
     * 从 xtms-posp 服务接收终端的大数据上送
     *
     * @param oid
     * @param sn
     * @param content
     * @throws AppBizException
     */
    @PostMapping(value = prefix + "/posp/data/oid/{oid}/device/{sn}/recoder")
    void recodeDataUploadFromPosp(@PathVariable("oid") String oid,
                                  @PathVariable("sn") String sn,
                                  @RequestParam(name = "content") String content) throws AppBizException;

    /**
     * 修改终端地理位置信息
     *
     * @param deviceLocationModifyDto
     */
    @PostMapping(value = prefix + "/location/modify")
    void modifyDevLocation(@RequestBody DeviceLocationModifyDto deviceLocationModifyDto);

    /**
     * 同步运行时数据
     * @param deviceRuntimeDto
     * @throws AppBizException
     */
    @PostMapping(value =  prefix+"/sync/runtime")
    public void syncRuntime(@RequestBody DeviceRuntimeDto deviceRuntimeDto) throws AppBizException;

}
