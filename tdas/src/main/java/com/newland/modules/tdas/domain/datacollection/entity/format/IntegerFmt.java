package com.newland.modules.tdas.domain.datacollection.entity.format;

import org.springframework.stereotype.Component;

@Component("IntegerFmt")
public class IntegerFmt implements DevStatusFormat<String,Integer> {
    @Override
    public Integer format(String in, int maxLength) {
        try{
            return Integer.valueOf(in);
        }catch (Exception e){

        }
        return 0;
    }
}
