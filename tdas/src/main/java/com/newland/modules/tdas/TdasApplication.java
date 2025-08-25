package com.newland.modules.tdas;

//import com.newland.modules.tdas.config.rocketmq.AlarmConsumerProperties;
//import com.newland.modules.tdas.config.rocketmq.GeoConsumerProperties;
//import com.newland.modules.tdas.config.rocketmq.TOMSPOSPConsumerProperties;

import com.newland.modules.terminal.verify.CertVerifyFailDefaultHandler;
import com.newland.modules.terminal.verify.ISercurity;
import com.newland.modules.terminal.verify.TOMSTerminalSecurityImpl;
import com.newland.modules.terminal.verify.TerminalServiceAuthInterceptor;
import com.newland.modules.tomspospapi.domain.operator.service.DeviceVerifyApiService;
import com.newland.springcloud.rocketmq.starter.properties.AlarmConsumerProperties;
import com.newland.springcloud.rocketmq.starter.properties.GeoConsumerProperties;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;

import javax.annotation.Resource;


@SpringBootApplication
@tk.mybatis.spring.annotation.MapperScan(
        "com.newland.modules.tdas.domain.**.dao"
)
@EnableScheduling
@EnableFeignClients(basePackages = {
        "com.newland.modules.tdas.feign"
})
@EnableConfigurationProperties({
        GeoConsumerProperties.class, AlarmConsumerProperties.class
})
public class TdasApplication {

    @Value("${spring.application.name}")
    private String applicationName;

    public static void main(String[] args) {
        SpringApplication.run(TdasApplication.class, args);
    }

    @Bean
    @Resource
    public TerminalServiceAuthInterceptor terminalServiceAuthInterceptor(RedisTemplate redisTemplate, ISercurity security) {
        return new TerminalServiceAuthInterceptor(redisTemplate, new CertVerifyFailDefaultHandler(),security,applicationName);
    }

    @Bean
    @Resource
    public ISercurity sercurity(DeviceVerifyApiService deviceVerifyApiService) {
        return new TOMSTerminalSecurityImpl(deviceVerifyApiService);
    }

    @Bean
    @Resource
    public DistributedLockHandler distributedLockHandler(RedisTemplate redisTemplate) {
        return new DistributedLockHandler(redisTemplate);
    }
}

