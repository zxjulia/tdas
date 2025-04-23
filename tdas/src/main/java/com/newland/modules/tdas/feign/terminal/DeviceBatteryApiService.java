package com.newland.modules.tdas.feign.terminal;

import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "management", configuration = FeignTransHeaderConfig.class)
public interface DeviceBatteryApiService extends com.newland.modules.managementapi.domain.device.service.DeviceBatteryApiService {
}
