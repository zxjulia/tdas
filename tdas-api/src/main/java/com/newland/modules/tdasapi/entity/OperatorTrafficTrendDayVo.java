package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * operator traffic trend data
 * @author ：zengxx
 * @date ：Created in 2021/11/16 15:54
 * @description：流量趋势数据
 * @modified By：
 * @version: $
 */
@Data
public class OperatorTrafficTrendDayVo {

		/**
		 * statistic date
		 */
		String summaryDate;
		/**
		 * 2G流量
		 */
		private Long traffic2g;

		/**
		 * 3G流量
		 */
		private Long traffic3g;

		/**
		 * 4G流量
		 */
		private Long traffic4g;

		/**
		 * 5G流量
		 */
		private Long traffic5g;

		/**
		 * 蜂窝流量
		 */
		private Long trafficCellular;

		/**
		 * wifi流量
		 */
		private Long trafficWifi;
}
