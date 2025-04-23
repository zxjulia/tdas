package com.newland.modules.tdasapi.dto;

import lombok.Data;

/**
 * @author ：zengxx
 * @date ：Created in 2023/1/4 15:22
 * @description：Device information
 * @modified By：
 * @version: $
 */
@Data
public class DeviceInfoDto {

		private String devSn;

		private Long orgId;

		private Long merchantId;

		private String os;

		private String modelCode;

}
