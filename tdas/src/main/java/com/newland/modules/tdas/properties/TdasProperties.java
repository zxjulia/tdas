package com.newland.modules.tdas.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "tdas-properties")
public class TdasProperties {
    /**
     * 当遇到一下硬件识别码时，存储单位换算规则为 1M = 1000KB
     */
    private List<String> specTreatUnitDevFlg = new ArrayList<String>(){{
        add("A10");
        add("A12");
    }};
    // 终端在线小时的 SN 明细数据保留小时数
    private Integer onlineHourDetailRetainHour = 13;

    private boolean enablePrecisionEnhancement = true;
    /**
     * 查询属性配置
     */
    private QueryProperties queryProperties = new QueryProperties();
    private DataRetentionTime dataRetentionTime =
            new DataRetentionTime(10, 10, 200, 7);

    private Integer dateRange = 3;

    private Integer batterySyncSwitch = 1;

    private List<ExceptionWarn> exceptionWarnList;


    private List<ExceptionType> exceptionList = new ArrayList<ExceptionType>(){
        {}
    };



}
