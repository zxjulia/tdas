package com.newland.modules.tdas.domain.datacenter.vo;

import lombok.Data;

/**
 * OidActiveDevStatVO 类描述
 *
 * @author linbin
 * @date 2026/5/12 10:17
 * @since 1.0
 */
@Data
public class OidActiveDevStatVO {

    /**
     * 运营商
     */
    private String oid;

    /**
     * 统计月份
     */
    private String month;

    /**
     * 活跃终端数（设备SN去重）
     */
    private Long devicesCount;

    /**
     * 型号代码
     */
    private String modelCode;
}
