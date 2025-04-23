package com.newland.modules.tdasapi.dto;

import lombok.Data;

import java.util.List;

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
		 * Time Unit |day
		 */
		private String dateUnit;

		/**
		 * Time Range|7
		 */
		private Integer dateRange;

		private List<String> models;

		/**
		 * Choose all device model|true
		 */
		private Boolean allModels;


}
