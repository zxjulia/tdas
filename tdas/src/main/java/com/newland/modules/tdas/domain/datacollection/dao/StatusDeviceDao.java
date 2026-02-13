package com.newland.modules.tdas.domain.datacollection.dao;

import com.newland.modules.tdas.domain.datacollection.entity.StatusDeviceVo;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdasapi.dto.StatusDeviceDto;
import com.newland.modules.tdasapi.entity.DeviceAPNSummaryVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatusDeviceDao extends org.fty.web.base.dao.DefaultMapper<StatusDevice>{

    StatusDevice findDeviceStatus(@Param("sn")String sn,
                                  @Param("oid")String oid);

    /**
     * 查询设备列表状态信息
     * @param oid
     * @return
     */
    List<StatusDeviceVo> findDeviceStatusList(@Param("oid")String oid, @Param("summaryMonth")String summaryMonth, @Param("statusDeviceDto")StatusDeviceDto statusDeviceDto);

    Long summaryDeviceOnlineCount(@Param("oid")String oid,@Param("beginTime") Long beginTime,@Param("endTime")Long endTime);

    /**
     * 汇总APN设置情况
     * @param oid
     * @return
     */
    List<DeviceAPNSummaryVo> summaryAPN(@Param("oid")String oid);


    /**
     * 查询设备列表GEO信息
     * @param devSnList
     * @param oid
     * @return
     */
    List<StatusDeviceVo> findDeviceGeo(@Param("devSnList")List<String> devSnList,
                                              @Param("oid")String oid);

    void updateLatlng(@Param("devSn")String devSn,@Param("oid")String oid,@Param("latLng")String latLng,@Param("lastValidGpsTime") Long lastValidGpsTime,@Param("gpsStatus")Integer gpsStatus);

    void updateUpdEpochsecond(@Param("updEpochsecond")Long updEpochsecond,@Param("devSn")String devSn,@Param("oid")String oid);
}
