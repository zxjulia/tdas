package com.newland.modules.tdas.feign.statistic;

import com.newland.modules.estatequeryapi.domain.device.service.EstateDeviceStatisticsService;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/29 15:16
 * @description：
 * @modified By：
 * @version: $
 */
@FeignClient(name = "estate-query")
public interface RemoteEstateDeviceStatisticApi extends EstateDeviceStatisticsService {
}
