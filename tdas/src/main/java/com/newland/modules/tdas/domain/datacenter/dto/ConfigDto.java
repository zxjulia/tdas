package com.newland.modules.tdas.domain.datacenter.dto;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2022/1/18 14:06
 * @description：
 * @modified By：
 * @version: $
 */
@Data
public class ConfigDto {
		/**
		 * date unit
		 */
		private String dateUnit;

		/**
		 * 时间范围
		 */
		private int dateRange;
}
