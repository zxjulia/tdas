package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2021/12/1 16:04
 * @description：statistic merchant
 * @modified By：
 * @version: $
 */
@Data
public class OperatorTrendDayVo {

		/**
		 * summary date
		 */
		private String summaryDate;


		/**
		 * print count
		 */
		private Long printCount = 0L;

		/**
		 * print meters count
		 */
		private Long printMetersCount = 0L;

		/**
		 * device online count
		 */
		private Long deviceOnlineCount = 0L;


		/**
		 * 2G流量
		 */
		private Long traffic2g = 0L;

		/**
		 * 3G流量
		 */
		private Long traffic3g =0L;

		/**
		 * 4G流量
		 */
		private Long traffic4g =0L;

		/**
		 * 5G流量
		 */
		private Long traffic5g = 0L;

		/**
		 * wifi流量
		 */
		private Long trafficWifi = 0L;

		/**
		 * 蜂窝流量
		 */
		private Long trafficCellular=0L;
}
