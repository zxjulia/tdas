package com.newland.modules.tdas.feign.geo;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "geo")
public interface RemoteGeoApi extends com.newland.modules.geoapi.api.GeoApiService{
}
