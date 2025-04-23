package com.newland.modules.tdasapi.entity;

import lombok.Data;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2022/6/21 10:23
 * @description：图形模型
 * @modified By：
 * @version: $
 */
@Data
public class ChartModeVo {

		private Long chartModeId;

		private String label;
		/**
		 * 模型名称
		 */
		private String modeName;

		/**
		 * 模型code
		 */
		private String modeCode;

		/**
		 * 归属菜单
		 */
		private String menuCode;

		/**
		 * 图形排列顺序
		 */
		private Integer chartOrder;

		/**
		 * 图形类型
		 */
		private String chartType;

		/**
		 * 数据源
		 */
		private String datasourceCode;

		/**
		 * 表名
		 */
		private String tableName;

		private List<ChartModeDetailVo> chartModeDetailList;

}
