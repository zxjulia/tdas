package com.newland.modules.tdas.domain.datacenter.service;

import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.domain.datacenter.model.DeviceOnlineHourDetail;
import com.newland.modules.tdas.domain.datacenter.model.StatisticOrganizationHour;
import com.newland.modules.tdasapi.entity.DeviceOnlineHourDetailEntity;
import org.fty.web.base.exception.AppBizException;

import java.util.List;

public interface DeviceOnlineHourDetailService {
    void saveOnlineHourDetail(DeviceOnlineHourDetail deviceOnlineHourDetail);

    void saveOnlineHourDetail(DeviceBindEntity entity, String oid,Long lastUploadTime);

    /**
     * 按 operatorId，orgId 统计指定某一个小时的终端在线数量
     * @param tableHash
     * @return
     */
    List<StatisticOrganizationHour> statDevOnlineCountByHour(int tableHash, String onlineHour) throws AppBizException;

    StatisticOrganizationHour statDevOnlineCountByOperator(Long operatorId, String oid, String onlineHour, List<Long> orgIds);

    /**
     * 删除在线时间为 onlineHour（不包括 onlineHour） 之前的数据
     */
    void deleteDataBeforeOnlineHour(int tableHash, String onlineHour);

    /**
     * 查询某一个运营商某一小时的在线终端明细
     * @param operatorId
     * @param onlineHour
     * @param orgIds
     * @return
     */
    List<DeviceOnlineHourDetailEntity> getByOnlineHour(Long operatorId, String oid, String onlineHour, List<Long> orgIds);
}
