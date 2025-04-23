package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * traffic trend data
 * @author ：zengxx
 * @date ：Created in 2021/11/16 15:54
 * @description：流量趋势数据
 * @modified By：
 * @version: $
 */
@Data
public class TrafficTrendVo {

		/**
		 * statistic date
		 */
		String summaryDate;

		String appPackageName;

		String appName;
		/**
		 *  wifi traffic
		 */
		Long trafficWifi=0L;

		/**
		 * cellular traffic
		 */
		Long trafficCellular = 0L;

		Long trafficCount = 0L;
}
