package com.newland.modules.tdasapi.dto;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/21 10:24
 * @description：图形模型明细
 * @modified By：
 * @version: $
 */
@Data
public class ChartModeConditionDto {
		/**
		 * 字段名
		 */
		private String code;

		/**
		 * 筛选值
		 */
		private Integer conditionValue;

		/**
		 * 筛选类型
		 */
		private Integer conditionType;
}
