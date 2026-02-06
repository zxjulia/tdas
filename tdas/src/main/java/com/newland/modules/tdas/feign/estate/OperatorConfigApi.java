package com.newland.modules.tdas.feign.estate;

import com.newland.modules.estatequeryapi.domain.operator.service.OperatorConfigApiService;
import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;


@FeignClient(name = "estate-query", configuration = FeignTransHeaderConfig.class)
public interface OperatorConfigApi extends OperatorConfigApiService {
}
