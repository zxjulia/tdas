package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * statistic operator trend day
 *
 * @author ：zengxx
 * @date ：Created in 2021/11/16 16:31
 * @description：statistic operator trend day
 * @modified By：
 * @version: $
 */
@Data
public class OperatorModelTrendVo {

		/**
		 * device model
		 */
		String modelCode;

		/**
		 * summary date if unit is date then mean date,if unit is month then mean month
		 */
		String summaryDate;

		/**
		 * device active count
		 */
		Long deviceActiveCount = 0L;

		/**
		 * device recovery count
		 */
		Long deviceRecoveryCount = 0L;

		/**
		 * device repair count
		 */
		Long deviceRepairCount = 0L;

		/**
		 * device usage count
		 */
		Long deviceUsageCount = 0L;

		/**
		 * device online count
		 */
		Long deviceOnlineCount = 0L;

		/**
		 * device usage rate
		 */
		Long deviceUsageRate = 0L;

		/**
		 * device scrapped count
		 * 设备当天报废数
		 */
		Long deviceScrappedCount = 0L;

		/**
		 * 总流量
		 */
		private Long traffic;

}
