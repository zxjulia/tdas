package com.newland.modules.tdas.domain.datacollection;

import com.newland.modules.tdas.domain.datacollection.service.StatusDeviceService;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
public class StatusDeviceServiceTest {

    @Autowired
    private StatusDeviceService statusDeviceService;
    @Test
    public void findModuleByDevice(){
        statusDeviceService.findModuleByDevice(201L, "4AEDA59BB4DDCD15F0A4257259855165A906C159EFD50FA805E9FC17F2244B26",
                193L,"NCA500063617");
    }

    @Test
    public void findStatusDevice(){
        statusDeviceService.findStatusDevice("4AEDA59BB4DDCD15F0A4257259855165A906C159EFD50FA805E9FC17F2244B26", "NCA500063617");
    }
}
