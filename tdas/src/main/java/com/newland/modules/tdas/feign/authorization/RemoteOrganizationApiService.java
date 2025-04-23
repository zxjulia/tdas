package com.newland.modules.tdas.feign.authorization;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "authorization")
public interface RemoteOrganizationApiService extends com.newland.modules.authorizationapi.api.OrganizationApiService {
}
