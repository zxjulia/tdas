package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.github.pagehelper.PageInfo;
import com.google.gson.Gson;
import com.newland.modules.managementapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.domain.datacenter.service.StatisticAppService;
import com.newland.modules.tdas.domain.datacenter.service.SystemParameterService;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdasapi.entity.SystemParameterVo;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
class StatisticAppServiceImplTest {

    @Autowired
    private StatisticAppService statisticAppService;
    @Test
    void saveSystemParameter() {
        statisticAppService.selectAppTrafficTrend("1BD291A39C39517B1E970C2CD0A98FBE1B61D899876881B1A1BEA5B3F6D0F33B",168L,"N6NL00000013",null,"20240704",10);
    }

}