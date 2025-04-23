package com.newland.modules.tdas.feign.statistic;

import com.newland.modules.alarmapi.api.alarm.StatisticsReportApiService;
import com.newland.springcloud.feign.starter.FeignTransHeaderConfig;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author ：zengxx
 * @date ：Created in 2021/12/6 11:36
 * @description：
 * @modified By：
 * @version: $
 */
@FeignClient(name = "alarm", configuration = FeignTransHeaderConfig.class)
public interface RemoteStatisticsReportApi extends StatisticsReportApiService {
}
