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
public class DeviceAppDataVo {

		/**
		 * wifi traffic
		 */
		Long trafficWifi=0L;

		/**
		 * cellular traffic
		 */
		Long trafficCellular =0L;

		/**
		 * app usage count
		 */
		Long appUsageCount =0L;
}
