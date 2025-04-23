package com.newland.modules.tdas.feign.terminal;

import com.newland.modules.estatequeryapi.domain.device.service.EstateDeviceService;
import org.springframework.cloud.openfeign.FeignClient;

//@FeignClient(name = "management",url = "https://operator.opennl.com/online/management")
@FeignClient(name = "estate-query")
public interface RemoteEstateDeviceApi extends EstateDeviceService {
}
