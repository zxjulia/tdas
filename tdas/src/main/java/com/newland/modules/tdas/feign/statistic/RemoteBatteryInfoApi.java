package com.newland.modules.tdas.feign.statistic;

import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/29 15:16
 * @description：
 * @modified By：
 * @version: $
 */
@FeignClient(name = "ch-statistic", configuration = FeignTransHeaderConfig.class)
public interface RemoteBatteryInfoApi extends com.newland.modules.api.BatteryInfoApi {
}
