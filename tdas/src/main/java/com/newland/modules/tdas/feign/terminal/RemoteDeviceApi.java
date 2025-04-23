package com.newland.modules.tdas.feign.terminal;

import com.newland.modules.managementapi.domain.device.service.DeviceApiService;
import com.newland.modules.managementapi.domain.device.service.EstateDeviceService;
import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

//@FeignClient(name = "management",url = "https://operator.opennl.com/online/management")
@FeignClient(name = "management", configuration = FeignTransHeaderConfig.class)
public interface RemoteDeviceApi extends DeviceApiService {
}
