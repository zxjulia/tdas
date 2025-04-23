package com.newland.modules.tdasapi.entity;


import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2022/1/28 16:38
 * @description：module info
 * @modified By：
 * @version: $
 */
@Data
public class HardwareModuleDataVo {

		/**
		 * module code
		 */
		private String moduleCode;

		/**
		 * module name
		 */
		private String moduleName;

		/**
		 * 使用寿命
		 */
		private Integer moduleDurability = 0;

		/**
		 * 已使用数量
		 */
		private Integer usageCount = 0;

}
