package com.newland.modules.tdasapi.entity;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2021/12/12 21:36
 * @description：modem traffic
 * @modified By：
 * @version: $
 */
@Data
public class OperatorModemVo {
		private Long device2gCount;
		private Long device3gCount;
		private Long device4gCount;
		private Long device5gCount;
		private Long deviceWifiCount;
}
