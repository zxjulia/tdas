package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * statistic operator device count
 * @author ：zengxx
 * @date ：Created in 2021/11/16 16:31
 * @description：statistic operator device count
 * @modified By：
 * @version: $
 */
@Data
public class StatisticOperatorVo {

		/**
		 * device operating system
		 */
		String os;

		/**
		 * device count
		 */
		Long deviceCount;

}
