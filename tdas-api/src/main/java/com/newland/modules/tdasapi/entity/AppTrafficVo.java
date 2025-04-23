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
public class AppTrafficVo {

		/**
		 * app package name
		 */
		String appPackageName;

		/**
		 * app name
		 * 若应用名称为空，则填包名
		 */
		String appName;

		/**
		 *
		 */

		/**
		 * app traffic
		 */
		Long traffic;
}
