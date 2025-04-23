package com.newland.modules.tdas.feign.authorization;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "authorization")
public interface RemoteOperatorApiService extends com.newland.modules.authorizationapi.api.OperatorApiService {
}
