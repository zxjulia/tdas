package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.newland.modules.tdas.domain.datacenter.service.StatisticAppService;
import com.newland.modules.tdas.domain.datacenter.service.StatisticDevService;
import com.newland.modules.tdasapi.dto.DeviceInfoDto;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
class StatisticDevServiceImplTest {

    @Autowired
    private StatisticDevService statisticDevService;
    @Test
    void syncDeviceInfo() {
        String oid = "4AEDA59BB4DDCD15F0A4257259855165A906C159EFD50FA805E9FC17F2244B26";
        DeviceInfoDto deviceInfoDto = new DeviceInfoDto();
        deviceInfoDto.setDevSn("NC9700001149");
        deviceInfoDto.setModelCode("");
        statisticDevService.syncDeviceInfo(oid,deviceInfoDto);
    }

}