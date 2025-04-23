package com.newland.modules.tdas.domain.datacollection.entity.format;


import org.fty.web.base.util.DateUtils;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Component("EpochSecondFmt")
public class EpochSecondFmt implements DevStatusFormat<String, Long> {

    private final static String FMT_OTA_HIGH = "yyyy-MM-dd-HH:mm";

    @Override
    public Long format(String in, int maxLength) {
        Long ret = 0L;
        if(in.length()<10) {
            return ret;
        }
        //尝试当作是时间戳
        if(in.length() == 10){
            return Long.valueOf(in);
        }
        //尝试当作时间文本来处理
        try{
            LocalDateTime localDateTime = DateUtils.converToLocalDateTime(in, DateUtils.DEFAULT_FMT_SHORT);
            if(localDateTime != null){
                ret = localDateTime.toEpochSecond(OffsetDateTime.now().getOffset());
            }
        }catch (Exception e){
            try {
                LocalDateTime localDateTime = DateUtils.converToLocalDateTime(in, DateUtils.DEFAULT_FMT);
                if (localDateTime != null) {
                    ret = localDateTime.toEpochSecond(OffsetDateTime.now().getOffset());
                }
            }catch (Exception e1){
                try {
                    LocalDateTime localDateTime = DateUtils.converToLocalDateTime(in, FMT_OTA_HIGH);
                    if (localDateTime != null) {
                        ret = localDateTime.toEpochSecond(OffsetDateTime.now().getOffset());
                    }
                }catch (Exception e2){

                }
            }
        }

        return ret;
    }
}
