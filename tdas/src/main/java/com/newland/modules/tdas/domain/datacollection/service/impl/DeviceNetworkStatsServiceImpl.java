package com.newland.modules.tdas.domain.datacollection.service.impl;

import com.google.gson.Gson;
import com.newland.modules.estatequeryapi.domain.operator.vo.DeviceOnlineCfgVo;
import com.newland.modules.tdas.common.CollectItemEnum;
import com.newland.modules.tdas.domain.datacollection.dao.DeviceNetworkStatsDao;
import com.newland.modules.tdas.domain.datacollection.dao.DeviceNetworkStatsEventDao;
import com.newland.modules.tdas.domain.datacollection.dto.DeviceNetworkStatsDto;
import com.newland.modules.tdas.domain.datacollection.dto.EventItemDto;
import com.newland.modules.tdas.domain.datacollection.dto.ModemAssertEventDto;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;
import com.newland.modules.tdas.domain.datacollection.entity.DataObjUtil;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdas.domain.datacollection.model.DeviceNetworkStats;
import com.newland.modules.tdas.domain.datacollection.model.DeviceNetworkStatsEvent;
import com.newland.modules.tdas.domain.datacollection.service.DeviceNetworkStatsService;
import lombok.extern.slf4j.Slf4j;
import org.fty.web.base.util.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/30 19:10
 * @description：device status service
 * @modified By：
 * @version: $
 */
@Service
@Slf4j
public class DeviceNetworkStatsServiceImpl implements DeviceNetworkStatsService {
    @Autowired
    private DeviceNetworkStatsDao deviceNetworkStatsDao;

    @Autowired
    private DeviceNetworkStatsEventDao deviceNetworkStatsEventDao;

    @Override
    public void save(DataObj dataObj, String oid, DeviceOnlineCfgVo deviceOnlineCfgVo) {
        Item item = DataObjUtil.fetchDeviceItem(dataObj, "CELLULAR_STATISTICS",deviceOnlineCfgVo);
        if(item == null || StringUtils.isBlank(item.getValue())){
            return;
        }
        log.info("save device network stats data");
        DeviceNetworkStatsDto deviceNetworkStatsDto = new Gson().fromJson(item.getValue(), DeviceNetworkStatsDto.class);
        if(deviceNetworkStatsDto != null && StringUtils.isNotBlank(deviceNetworkStatsDto.getSn())) {
            DeviceNetworkStats deviceNetworkStats = new DeviceNetworkStats(deviceNetworkStatsDto);
            deviceNetworkStats.setOid(oid);
            DeviceNetworkStats deviceNetworkStats1 = deviceNetworkStatsDao.selectByDevSnAndYearWeek(oid, deviceNetworkStats.getDevSn(), deviceNetworkStats.getYearWeek());
            //存在则不保存
            if (deviceNetworkStats1 != null) {
                return;
            }
            deviceNetworkStats.setCreTime(Instant.now().getEpochSecond());
            deviceNetworkStatsDao.insert(deviceNetworkStats);
            List<DeviceNetworkStatsEvent> deviceNetworkStatsEvents = new ArrayList<>();
            if (deviceNetworkStatsDto.getCellularInfoArrays() != null && deviceNetworkStatsDto.getCellularInfoArrays().getEvent() != null && !CollectionUtils.isEmpty(deviceNetworkStatsDto.getCellularInfoArrays().getEvent().getItems())) {
                for (EventItemDto eventDto : deviceNetworkStatsDto.getCellularInfoArrays().getEvent().getItems()) {
                    DeviceNetworkStatsEvent event = new DeviceNetworkStatsEvent();
                    BeanUtils.copyProperties(deviceNetworkStats, event);
                    BeanUtils.copyProperties(eventDto, event);
                    event.setOid(oid);
                    deviceNetworkStatsEvents.add(event);
                }
            }
            ModemAssertEventDto modemAssertEventDto = deviceNetworkStatsDto.getCellularInfoArrays().getModemAssertEvent();
            if (modemAssertEventDto != null) {
                if (!CollectionUtils.isEmpty(modemAssertEventDto.getItems())) {
                    for (EventItemDto eventDto : modemAssertEventDto.getItems()) {
                        DeviceNetworkStatsEvent event = new DeviceNetworkStatsEvent();
                        BeanUtils.copyProperties(deviceNetworkStats, event);
                        BeanUtils.copyProperties(eventDto, event);
                        event.setOid(oid);
                        deviceNetworkStatsEvents.add(event);
                    }
                }
            }
            if (!CollectionUtils.isEmpty(deviceNetworkStatsEvents)) {
                deviceNetworkStatsEventDao.saveBatch(deviceNetworkStatsEvents);
            }
        }
    }
}
