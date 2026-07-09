package com.newland.modules.tdas.domain.datacollection.dao;

import com.newland.modules.tdas.domain.datacollection.model.BatteryInfo;
import com.newland.modules.tdas.domain.datacollection.vo.BatterySummaryHealthVo;
import com.newland.modules.tdas.domain.datacollection.vo.BatterySummaryReasonVo;
import com.newland.modules.tdas.domain.datacollection.vo.BatterySummaryWarnedVo;
import com.newland.modules.tdasapi.dto.BatteryInfoDto;
import com.newland.modules.tdasapi.entity.BatteryInfoVo;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface BatteryInfoDao extends DefaultMapper<BatteryInfo> {

    public BatteryInfo findBatteryInfo(@Param("devSn") String devSn,
                                       @Param("oid") String oid);


    public List<BatteryInfoVo> findBatteryInfoList(@Param("batteryInfoDto") BatteryInfoDto batteryInfoDto);

    BatterySummaryWarnedVo summaryBatteryInfoByWarned(@Param("batteryInfoDto") BatteryInfoDto batteryInfoDto);

    List<BatterySummaryHealthVo> summaryBatteryInfoByHealthStatus(@Param("batteryInfoDto") BatteryInfoDto batteryInfoDto);

    List<BatterySummaryReasonVo> summaryBatteryInfoByReason(@Param("batteryInfoDto") BatteryInfoDto batteryInfoDto);
}




