package com.newland.modules.tdas.domain.datacollection;

import com.newland.modules.tdas.domain.datacollection.service.StatusDeviceService;
import com.newland.modules.tdasapi.dto.FlushGeoLocationDto;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.time.Instant;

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

    @Test
    public void flushStatusDevice(){
        FlushGeoLocationDto flushGeoLocationDto = new FlushGeoLocationDto();
        flushGeoLocationDto.setOid("4AEDA59BB4DDCD15F0A4257259855165A906C159EFD50FA805E9FC17F2244B26");
        flushGeoLocationDto.setDevSn("NA8A00234470");
        flushGeoLocationDto.setLatLng("1333,3344");
        flushGeoLocationDto.setLastValidGpsTime(Instant.now().getEpochSecond());
        flushGeoLocationDto.setGpsStatus(0);
    	statusDeviceService.flushDeviceStatus(flushGeoLocationDto);
    }
}
