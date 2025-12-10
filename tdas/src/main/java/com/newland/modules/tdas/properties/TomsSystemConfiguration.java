package com.newland.modules.tdas.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "toms-system-config")
public class TomsSystemConfiguration {
    // 是否开启电池功能
    private Integer battery = 0;


}
