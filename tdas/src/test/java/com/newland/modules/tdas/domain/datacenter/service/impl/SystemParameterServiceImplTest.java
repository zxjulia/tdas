package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.github.pagehelper.PageInfo;
import com.google.gson.Gson;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.domain.datacenter.service.SystemParameterService;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdasapi.entity.SystemParameterVo;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
class SystemParameterServiceImplTest {

    @Autowired
    private SystemParameterService systemParameterService;
    @Test
    void saveSystemParameter() {
//        {"itemkey":"SYSTEM_PARAMETER","value":"{\"persist.sys.epay.emv\":\"1.0\"}","timestamp":"20230511160158"}
        Item item = new Item();
        item.setItemkey("SYSTEM_PARAMETER");
        item.setValue("{\"persist.sys.epay.emv\":\"1.0\", \"persist.sys.epay:&@!csd><>?emv\":\"2.0\"}");
        DeviceBindEntity deviceBindEntity = new DeviceBindEntity();
        deviceBindEntity.setOrgId(168L);
        deviceBindEntity.setOperatorId(5L);
        systemParameterService.saveSystemParameter(item, "X1NL00000081", "1BD291A39C39517B1E970C2CD0A98FBE1B61D899876881B1A1BEA5B3F6D0F33B",
                deviceBindEntity);
    }

    @Test
    void querySystemParameter() {
        PageInfo<SystemParameterVo> pageInfo = systemParameterService.querySystemParameter("1BD291A39C39517B1E970C2CD0A98FBE1B61D899876881B1A1BEA5B3F6D0F33B", "X1NL00000081", 1, 10);
        log.info("pageInfo: {}", new Gson().toJson(pageInfo));
    }
}