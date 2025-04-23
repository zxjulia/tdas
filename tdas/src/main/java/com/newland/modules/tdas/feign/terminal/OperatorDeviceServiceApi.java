package com.newland.modules.tdas.feign.terminal;

import com.newland.modules.managementapi.domain.operator.service.OperatorDeviceApiService;
import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "management", configuration = FeignTransHeaderConfig.class)
public interface OperatorDeviceServiceApi extends OperatorDeviceApiService {
}
