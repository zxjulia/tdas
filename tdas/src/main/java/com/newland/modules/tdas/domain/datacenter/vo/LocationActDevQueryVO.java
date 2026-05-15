package com.newland.modules.tdas.domain.datacenter.vo;

/**
 * LocationActDevQueryVO 类描述
 *
 * @author linbin
 * @date 2026/5/12 10:04
 * @since 1.0
 */
public class LocationActDevQueryVO {

    /**
     * 统计月份，格式：202605
     */
    private String month;

    private String locationType;

    private Integer sdkActiveDevCount;

    /**
     * 厂商
     */
    private String locationProvider;
}
