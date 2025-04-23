package com.newland.modules.tdas.domain.datacollection.entity.format;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Component;

@Component("PushOnlineStatusFmt")
public class PushOnlineStatusFmt implements DevStatusFormat<String, Byte> {
    @Override
    public Byte format(String in, int maxLength) {
        Byte b = 0;
        if(StringUtils.isNotBlank(in)){
            if(in.equalsIgnoreCase("ONLINE")){
                b = 1;
            }
        }
        return b;
    }
}
