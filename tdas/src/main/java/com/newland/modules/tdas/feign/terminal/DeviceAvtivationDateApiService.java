package com.newland.modules.tdas.feign.terminal;

import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * DeviceAvtivationDateApiService 类描述
 *
 * @author linbin
 * @date 2026/3/12 15:23
 * @since 1.0
 */
@FeignClient(name = "management-linbin", configuration = FeignTransHeaderConfig.class)
public interface DeviceAvtivationDateApiService extends com.newland.modules.managementapi.domain.device.service.DeviceActivationDateApiService{
}
