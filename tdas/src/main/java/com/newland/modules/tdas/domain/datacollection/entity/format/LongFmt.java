package com.newland.modules.tdas.domain.datacollection.entity.format;

import org.springframework.stereotype.Component;

@Component("LongFmt")
public class LongFmt implements DevStatusFormat<String,Long> {
    @Override
    public Long format(String in, int maxLength) {
        try{
            return Long.valueOf(in);
        }catch (Exception e){

        }
        return 0L;
    }
}
