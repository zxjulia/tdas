package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * operator traffic trend data by operatoing system type
 * @author ：zengxx
 * @date ：Created in 2021/11/16 15:54
 * @description：流量趋势数据
 * @modified By：
 * @version: $
 */
@Data
public class OpertatorTrafficOsTrendDayVo {

		/**
		 * statistic date
		 */
		String summaryDate;

		/**
		 * device operating system
		 */
		String os;

		/**
		 * traffic count
		 */
		Long trafficCount;
}
