package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2021/12/3 15:11
 * @description：按月按操作系统类型汇总数据
 * @modified By：
 * @version: $
 */
@Data
public class OperatorOsTrendMonthVo {
		/**
		 * summary month
		 * 统计月份
		 */
		private String summaryMonth;

		/**
		 * operating system
		 * 操作系统
		 */
		private String os;

		/**
		 * device repair count
		 * 设备返修数
		 */
		private Long deviceRepairCount;

		/**
		 * device repair rate
		 * 设备返修率
		 */
		private Long deviceRepairRate;
}
