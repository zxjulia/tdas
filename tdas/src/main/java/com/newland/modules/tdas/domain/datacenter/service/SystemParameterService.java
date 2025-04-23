package com.newland.modules.tdas.domain.datacenter.service;

import com.github.pagehelper.PageInfo;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdasapi.entity.SystemParameterVo;

import java.util.List;

public interface SystemParameterService {
    void saveSystemParameter(Item systemParameter, String sn, String oid, DeviceBindEntity deviceBindInfo);

    PageInfo<SystemParameterVo> querySystemParameter(String oid, String devSn, Integer pageNo, Integer pageSize);
}
