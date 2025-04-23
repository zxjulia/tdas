package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/16 16:45
 * @description：
 * @modified By：
 * @version: $
 */
@Data
public class ConvensionsVo {

		/**
		 * data summary date
		 */
		String summaryDate;

		/**
		 * device usage time
		 */
		Long deviceUsageCount;

		/**
		 * device up time
		 */
		Long deviceUpTime;

}
