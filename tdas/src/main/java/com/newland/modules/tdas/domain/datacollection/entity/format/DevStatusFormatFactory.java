package com.newland.modules.tdas.domain.datacollection.entity.format;

import com.newland.modules.tdas.utils.ContextAware;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;

@Component
public class DevStatusFormatFactory {


    public static final DevStatusFormat getFormat(Class clz){
        if(clz == null){
            return null;
        }
        return ContextAware.getBean(clz);
    }

    public static final DevStatusFormat getFormat(String name){
        DevStatusFormat format = null;
        if(StringUtils.isBlank(name))
            return format;
        format = (DevStatusFormat) ContextAware.getBean(name);
        /*switch (name){
            case "EpochSecondFmt":
                format = ContextAware.getBean(name);
                break;
            case "SimpleStringFmt":
                format = new SimpleStringFmt();
                break;
            case "LatLngFmt":
                format = new LatLngFmt();
                break;
            case "IntegerFmt":
                format = new IntegerFmt();
                break;
            case "LongFmt":
                format = new LongFmt();
                break;
        }*/
        return format;
    }
}
