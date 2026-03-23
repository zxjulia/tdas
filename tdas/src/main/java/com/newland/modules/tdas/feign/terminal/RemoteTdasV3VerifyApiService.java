package com.newland.modules.tdas.feign.terminal;

import com.newland.modules.tomspospapi.domain.operator.service.TdasV3VerifyApiService;
import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

//@FeignClient(name = "tomsposp", configuration = FeignTransHeaderConfig.class)
//public interface DeviceVerifyApiService extends com.newland.modules.tomspospapi.domain.operator.service.DeviceVerifyApiService {
//}
//改走proxy-verify-payload服务的实现
@FeignClient(name = "proxy-verify-payload", configuration = FeignTransHeaderConfig.class)
public interface RemoteTdasV3VerifyApiService extends TdasV3VerifyApiService {
}