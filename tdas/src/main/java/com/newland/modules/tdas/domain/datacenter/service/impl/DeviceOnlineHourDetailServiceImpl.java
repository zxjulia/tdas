package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.authorizationapi.api.OperatorApiService;
import com.newland.modules.authorizationapi.entity.OperatorEntity;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.domain.datacenter.dao.DeviceOnlineHourDetailDao;
import com.newland.modules.tdas.domain.datacenter.model.DeviceOnlineHourDetail;
import com.newland.modules.tdas.domain.datacenter.model.StatisticOrganizationHour;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;

import com.newland.modules.tdas.properties.TdasProperties;
import com.newland.modules.tdas.utils.DateUtils;
import com.newland.modules.tdasapi.entity.DeviceOnlineHourDetailEntity;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.common.AppExCode;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.exception.AppBizException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DeviceOnlineHourDetailServiceImpl implements DeviceOnlineHourDetailService {
    @Autowired
    private DeviceOnlineHourDetailDao deviceOnlineHourDetailDao;
    @Autowired
    private TdasProperties tdasProperties;
    @Autowired
    private OperatorApiService operatorApiService;

    /**
     * 保存设备的小时在线信息
     *  如果这个设备在这个小时内没有在线信息，则添加一条记录
     *  如果这个设备在这个小时内有在线信息，且这个设备的operatorId 或者 orgId 变化了，则需要更新这两个字段的信息， 否则不做任何操作
     * @param deviceOnlineHourDetail
     */
    @Override
    public void saveOnlineHourDetail(DeviceOnlineHourDetail deviceOnlineHourDetail) {

        int tableHash = DatabaseTableSplit.getTableIndex(deviceOnlineHourDetail.getOid());
        DeviceOnlineHourDetail existsRecord = deviceOnlineHourDetailDao.getByOnlineHourAndSn(tableHash, deviceOnlineHourDetail.getDevSn(), deviceOnlineHourDetail.getOnlineHour());
        if(existsRecord != null) {
            boolean needUpdate = false;
            if(!existsRecord.getOperatorId().equals(deviceOnlineHourDetail.getOperatorId())) {
                existsRecord.setOperatorId(deviceOnlineHourDetail.getOperatorId());
                needUpdate = true;
            }
            if(!existsRecord.getOrgId().equals(deviceOnlineHourDetail.getOrgId())) {
                existsRecord.setOrgId(deviceOnlineHourDetail.getOrgId());
                needUpdate = true;
            }
            if(needUpdate) {
                deviceOnlineHourDetailDao.updateByPrimaryKey(existsRecord);
            }
        } else {
            deviceOnlineHourDetailDao.addRecord(tableHash, deviceOnlineHourDetail);
        }
    }

    @Override
    public void saveOnlineHourDetail(DeviceBindEntity entity, String oid){
        DeviceOnlineHourDetail detail = new DeviceOnlineHourDetail();
        detail.setCreTime(Instant.now().getEpochSecond());
        detail.setDevSn(entity.getDevSn());
        detail.setOid(oid);
        detail.setOperatorId(entity.getOperatorId());
        detail.setOrgId(entity.getOrgId());
        detail.setOnlineHour(DateUtils.formatDateTime(LocalDateTime.now(), DateUtils.DEFAULT_FMT_HOUR));
        this.saveOnlineHourDetail(detail);
    }

    @Override
    public List<StatisticOrganizationHour> statDevOnlineCountByHour(int tableHash, String onlineHour) throws AppBizException {
        if(StringUtils.isBlank(onlineHour) || onlineHour.length() != 10) {
            throw new AppBizException(AppExCode.ILLEGA_DATA, "Illegal data, online hour: " + onlineHour);
        }
        List<StatisticOrganizationHour> res = deviceOnlineHourDetailDao.countOnlineDevByHour(tableHash, onlineHour);
        long creTime = Instant.now().getEpochSecond();
        Map<Long, String> operatorMap = new HashMap<>();
        // 补充 oid 和 creTime 信息
        for(StatisticOrganizationHour item : res) {
            item.setCreTime(creTime);
            if(item.getOperatorId() != null) {
                String oid = operatorMap.get(item.getOperatorId());
                if(StringUtils.isBlank(oid)) {
                    OperatorEntity entity = operatorApiService.findById(item.getOperatorId());
                    if(entity != null) {
                        oid = entity.getOid();
                        operatorMap.put(item.getOperatorId(), oid);
                    }
                }
                item.setOid(oid);
            }
        }
        return res;
    }

    @Override
    public StatisticOrganizationHour statDevOnlineCountByOperator(Long operatorId, String oid, String onlineHour, List<Long> orgIds) {
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        return deviceOnlineHourDetailDao.countDevByHourOperator(tableHash, onlineHour, operatorId, orgIds);
    }

    @Override
    public void deleteDataBeforeOnlineHour(int tableHash, String onlineHour) {
        deviceOnlineHourDetailDao.deleteDataBeforeOnlineHour(tableHash, onlineHour);
    }

    @Override
    public List<DeviceOnlineHourDetailEntity> getByOnlineHour(Long operatorId, String oid, String onlineHour, List<Long> orgIds) {
        int tableHash = DatabaseTableSplit.getTableIndex(oid);
        return deviceOnlineHourDetailDao.getDetailByOnlineHour(tableHash, onlineHour, operatorId, orgIds, tdasProperties.getQueryProperties());
    }


}
