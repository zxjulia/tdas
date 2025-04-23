package com.newland.modules.tdas.interceptor;

import com.newland.modules.terminal.verify.TerminalServiceAuthInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;

import javax.annotation.Resource;


/**
 * @author Tymon.Lin
 */
@Configuration
@Slf4j
public class InterceptorConfig implements WebMvcConfigurer {


    @Value("${spring.application.name}")
    private String applicationName;
    @Autowired
    private LocaleChangeInterceptor localeChangeInterceptor;

    @Resource
    @Lazy
    private TerminalServiceAuthInterceptor terminalServiceAuthInterceptor;

//    @Autowired(required = false)
//    private RocketMQTemplate rocketMQTemplate;
    @Autowired
    private RedisTemplate redisTemplate;

    //@Resource
    //private ISercurity sercurity;



    @Override
    public void addInterceptors(InterceptorRegistry registry) {
//        log.info("Loading interceptors");
        registry.addInterceptor(localeChangeInterceptor);

        registry.addInterceptor(terminalServiceAuthInterceptor)
                .addPathPatterns("/v4/**");

//        if(rocketMQTemplate != null) {
//            registry.addInterceptor(new RestApiInterceptor(rocketMQTemplate,redisTemplate, applicationName));
//        }
    }
}
