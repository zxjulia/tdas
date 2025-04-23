package com.newland.modules.tdas.consumer;

import com.google.gson.reflect.TypeToken;
import com.newland.modules.tdas.domain.datacenter.service.StatisticDevService;
import com.newland.modules.tdas.utils.JsonParse;
import com.newland.modules.tdasapi.dto.DeviceInfoDtoMQWrapper;
import com.newland.springcloud.rocketmq.starter.TopicTags;
import org.apache.rocketmq.client.annotation.RocketMQMessageListener;
import org.apache.rocketmq.client.apis.consumer.ConsumeResult;
import org.apache.rocketmq.client.apis.message.MessageView;
import org.apache.rocketmq.client.core.RocketMQListener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.nio.ByteBuffer;

@Service
@ConditionalOnProperty(prefix = "rocketmq", value = {"producer.endpoints"})
@RocketMQMessageListener(
        endpoints = "${mq.tdas-consumer.endpoint}",
        topic = "${mq.tdas-consumer.topic}",
        consumerGroup = "${mq.tdas-consumer.consumer-group}",
        tag = TopicTags.TAG_DEVICE_INFO

)
public class DeviceInfoConsumer implements RocketMQListener {

    private static Logger log = LoggerFactory.getLogger(DeviceInfoConsumer.class);

    @Autowired
    private StatisticDevService statisticDevService;

    @Override
    public ConsumeResult consume(MessageView messageView) {

        ByteBuffer body = null;
        byte[] bodyBytes = null;
        String bodyStr = null;
        try {
            body = messageView.getBody();
            if(body.hasRemaining()){
                String messageId = messageView.getMessageId().toString();
                if (log.isDebugEnabled()) {
                    log.debug("Consume [{}]: {}", messageView.getTag(), messageId);
                }
                bodyBytes = new byte[body.remaining()];
                body.get(bodyBytes);

                bodyStr = new String(bodyBytes);
                DeviceInfoDtoMQWrapper deviceInfoDtoMQWrapper = JsonParse.parse(bodyStr, new TypeToken<DeviceInfoDtoMQWrapper>() {
                }.getType());

                statisticDevService.syncDeviceInfo(deviceInfoDtoMQWrapper.getOid(), deviceInfoDtoMQWrapper.getDeviceInfoDto());
                if (log.isDebugEnabled()) {
                    log.debug("Finish [{}] consume: {}", bodyBytes.length, messageId);
                }
            }

        } catch (Exception e) {
            log.error("MQ 消费异常",e);
            return ConsumeResult.SUCCESS;
        } finally {
            body = null;
            bodyBytes = null;
        }

        return ConsumeResult.SUCCESS;
    }

}