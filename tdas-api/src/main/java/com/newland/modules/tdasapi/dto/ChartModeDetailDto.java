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
public class ChartModeDetailDto {

		private String name;

		private String code;

		/**
		 * 数据类型
		 */
		private Integer dataType;
}
