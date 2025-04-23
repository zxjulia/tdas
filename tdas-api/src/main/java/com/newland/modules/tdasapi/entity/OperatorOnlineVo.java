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
public class OperatorOnlineVo {

		/**
		 * 月份
		 */
		private String summaryMonth;


		/**
		 * active count
		 */
		private Long activeCount;

}
