package com.newland.modules.tdas.domain.datacollection.dto;

import lombok.Data;

/**
 * @author zengxx
 * @create 2025/10/27
 * @description
 */
@Data
public class CellularInfoDto {
    private BasicDeviceSimNetworkInfoDto basicDeviceSimNetworkInfo;

    private RegisteredNetworkTechRatioDto registeredNetworkTechRatio;

    private OosEventDto oosEvent;

    private DataStallEventDto dataStallEvent;

    private ModemAssertEventItemDto modemAssertEventItem;

    private EventDto event;
}
