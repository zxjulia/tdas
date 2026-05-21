package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.tdas.domain.datacenter.dao.LocationActDevMonthlyDao;
import com.newland.modules.tdas.domain.datacenter.model.LocationActDevMonthly;
import com.newland.modules.tdas.domain.datacenter.service.LocationActDevMonthlyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

/**
 * LocationActDevMonthlyServiceImpl 类描述
 *
 * @author linbin
 * @date 2026/5/12 10:22
 * @since 1.0
 */
@Service
public class LocationActDevMonthlyServiceImpl implements LocationActDevMonthlyService {

    @Autowired
    private LocationActDevMonthlyDao locationActDevMonthlyDao;
    @Override
    public int insert(LocationActDevMonthly record) {
        if (record.getCreTime() == null) {
            record.setCreTime(Instant.now().getEpochSecond());
        }
        return locationActDevMonthlyDao.insert(record);
    }
}
