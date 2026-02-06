package com.newland.modules.tdas.domain.datacollection.entity.format;

import com.newland.modules.tdas.utils.SimpleButCompleteSanitizer;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

@Component("SimpleStringFmt")
public class SimpleStringFmt implements DevStatusFormat<String,String> {

    @Override
    public String format(String in, int maxLength) {
        if(StringUtils.isBlank( in)){
            return in;
        }
        in = SimpleButCompleteSanitizer.bruteForceSanitize(in);
        if(maxLength >= in.length())
            return in;
        String out = in.substring(0, maxLength-2);
        out += "..";
        return out;
    }
}
