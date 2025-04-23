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
public class OperatorMonthActivityDeviceVo {

		/**
		 * 运营商
		 */
		private String oid;

		/**
		 * 设备活跃数量
		 */
		private Long activityCount;

}