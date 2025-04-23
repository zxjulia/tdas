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
public class OperatorModelInventoryTrendVo {

		/**
		 * device model
		 */
		String modelCode;

		/**
		 * summary date if unit is date then mean date,if unit is month then mean month
		 */
		String summaryDate;

		/**
		 * 设备库存数量
		 * device inventory count
		 */
		Long deviceInventoryCount = 0L;



}
