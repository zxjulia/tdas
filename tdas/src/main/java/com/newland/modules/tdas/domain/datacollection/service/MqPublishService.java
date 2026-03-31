package com.newland.modules.tdas.domain.datacollection.service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.domain.datacollection.entity.TdasDataEntity;
import com.newland.springcloud.rocketmq.starter.properties.GeoConsumerProperties;
import org.apache.rocketmq.client.apis.producer.SendReceipt;
import org.apache.rocketmq.client.core.RocketMQClientTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.concurrent.CompletableFuture;

/**
 * MqPublishService 类描述
 *
 * @author linbin
 * @date 2026/3/25 19:02
 * @since 1.0
 */
@Service("mqPublishService")
public class MqPublishService {
    private static Logger log = LoggerFactory.getLogger(MqPublishService.class);
    @Autowired(required = false)
    private RocketMQClientTemplate rocketMQClientTemplate;

    @Value("${message-queue.enable:false}")
    private boolean mqEnable;

    @Value("${mq.tdas-producer.topic:TDAS}")
    private String topic;

    /**
     * 发送数据到Flink
     *
     * @param data
     */
    public void sendTdasDataToFlink(String data, String oid,DeviceBindEntity deviceBindEntity){

        TdasDataEntity tdasDataEntity = new TdasDataEntity();
        tdasDataEntity.setContent(data);
        tdasDataEntity.setMerchantId(deviceBindEntity.getMerchantId());
        tdasDataEntity.setDevSn(deviceBindEntity.getDevSn());
        tdasDataEntity.setOrgId(deviceBindEntity.getOrgId());
        tdasDataEntity.setOid(oid);
        tdasDataEntity.setDeviceModel(deviceBindEntity.getModelCode());

        try {
            if(log.isDebugEnabled()) {
                log.debug("send message to flink:" + tdasDataEntity.toString());
            }
            //todo 用MQ来发送数据
            if(Objects.nonNull(rocketMQClientTemplate) && mqEnable){
                rocketMQClientTemplate.asyncSendNormalMessage(
                        topic,
                        tdasDataEntity,
                        new CompletableFuture<SendReceipt>().whenCompleteAsync(
                                (sendReceipt, throwable) -> {
                                    if(Objects.nonNull(throwable)){
                                        log.error("MQ 发送失败", throwable);
                                    }
                                }
                        ));
            }

        } catch (Exception e) {
            log.error(NestedExceptionUtils.buildMessage("Send tdas data failed", e));
        }

    }
}
