package com.newland.modules.tdas;

import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.domain.datacollection.service.MqPublishService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

/**
 * MqMessageTest 类描述
 *
 * @author linbin
 * @date 2026/3/26 9:41
 * @since 1.0
 */
@SpringBootTest
@RunWith(SpringRunner.class)
public class MqMessageTest {

    @Autowired
    private MqPublishService mqPublishService;
    @Test
    public void sendTdasDataToFlink(){

        DeviceBindEntity deviceBindEntity = new DeviceBindEntity();
        deviceBindEntity.setDevSn("1111");
        deviceBindEntity.setMerchantId(222222l);
        deviceBindEntity.setOrgId(3333l);
        mqPublishService.sendTdasDataToFlink("data","oid",deviceBindEntity);
    }

}
