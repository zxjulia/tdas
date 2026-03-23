package com.newland.modules.tdas.feign.reverse;

import com.newland.modules.reversegeoapi.api.ReverseGeoApi;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "reverse-geo")
public interface RemoteReverseGeoApi extends ReverseGeoApi {
}
