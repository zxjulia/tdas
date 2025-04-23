package com.newland.modules.tdasapi.entity;

import lombok.Data;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/17 9:41
 * @description：
 * @modified By：
 * @version: $
 */
@Data
public class ChartVo {
		/**
		 * x轴
		 */
		List<String> xAxisList;

		/**
		 * y轴
		 */
		List<Long> yAxisList;
}
