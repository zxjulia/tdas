package com.newland.modules.tdas.domain.datacenter.service;

import com.newland.modules.tdas.domain.datacenter.model.LocationActDevMonthly;

/**
 * LocationActDevMonthlyService 类描述
 *
 * @author Administrator
 * @date 2026/5/12 10:21
 * @since 1.0
 */
public interface LocationActDevMonthlyService {

    /**
     * 插入设备定位记录
     */
    int insert(LocationActDevMonthly record);
}
