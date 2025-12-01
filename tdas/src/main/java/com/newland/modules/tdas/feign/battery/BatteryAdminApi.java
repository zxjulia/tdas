package com.newland.modules.tdas.feign.battery;

import com.newland.modules.batteryadminapi.api.BatteryAdminApiService;
import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "battery-admin", configuration = FeignTransHeaderConfig.class)
public interface BatteryAdminApi extends BatteryAdminApiService{
}
