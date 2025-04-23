package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2021/12/1 16:54
 * @description：app rank by usage count
 * @modified By：
 * @version: $
 */
@Data
public class DeviceActiveMonthVo {

		/**
		 * 月份
		 */
		String summaryMonth;

		/**
		 * 型号
		 */
		String modelCode;

		/**
		 * 设备sn
		 */
		String devSn;
}
