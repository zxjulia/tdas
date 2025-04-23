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
public class OperatorMerchantTrendDayVo {

		/**
		 * summary date
		 */
		private String summaryDate;


		/**
		 * merchant active count
		 */
		private Long merchantActiveCount;

		/**
		 * new merchant count
		 */
		private Long newMerchantCount;

}
