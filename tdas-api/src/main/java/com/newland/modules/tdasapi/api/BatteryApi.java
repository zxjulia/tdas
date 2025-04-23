package com.newland.modules.tdasapi.api;

import com.github.pagehelper.PageInfo;
import com.newland.modules.tdasapi.dto.BatteryInfoDto;
import com.newland.modules.tdasapi.dto.BatterySyncDto;
import com.newland.modules.tdasapi.entity.BatteryExceptionVo;
import com.newland.modules.tdasapi.entity.BatteryInfoVo;
import com.newland.modules.tdasapi.entity.PieDataVo;
import com.newland.modules.tdasapi.entity.TypicalDataVo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2024/06/26 19:36
 * @description：电池api
 */
public interface BatteryApi {
    
    String prefix = "/api/battery";


    /**
     * Battery status init to health
     * @param oid
     * @param devSn
     */
    @PostMapping(value=prefix +"/oid/{oid}/device/{devSn}/battery/init/health")
    void initHealth(@PathVariable(name = "oid") String oid,
                    @PathVariable(name = "devSn") String devSn);

    /**
     * Battery status init to health
     * @param oid
     * @param devSn
     */
    @PostMapping(value=prefix +"/oid/{oid}/device/{devSn}/battery/sync")
    void syncBattery(@PathVariable(name = "oid") String oid,
                     @PathVariable(name = "devSn") String devSn,
                     @RequestBody BatterySyncDto batterySyncDto);
}
