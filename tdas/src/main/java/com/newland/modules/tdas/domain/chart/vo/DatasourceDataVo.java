package com.newland.modules.tdas.domain.chart.vo;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/17 9:21
 * @description：
 * @modified By：
 * @version: $
 */
@Data
public class DatasourceDataVo {
		/**
		 * 数据来源名称
		 */
		private String name;

		/**
		 * 数据来源code
		 */
		private String code;

		/**
		 * 数据类型
		 */
		private Integer dataType;
}
