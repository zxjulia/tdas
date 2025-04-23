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
public class OperatorOnlineModelVo {

		/**
		 * 月份
		 */
		private String summaryMonth;


		/**
		 * 设备型号
		 */
		private String modelCode;


		/**
		 * active count
		 */
		private Long activeCount;

}
