package com.newland.modules.tdas.feign.statistic;

import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * RemoteGeoLocationApi 类描述
 *
 * @author linbin
 * @date 2026/4/27 13:56
 * @since 1.0
 */
@FeignClient(name = "ch-statistic", configuration = FeignTransHeaderConfig.class)
public interface RemoteGeoLocationApi extends com.newland.modules.api.GeoLocationApi{
}
