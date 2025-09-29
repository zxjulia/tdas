package com.newland.modules.tdas;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.fasterxml.jackson.core.type.TypeReference;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;
import com.newland.modules.tdas.domain.datacollection.entity.DataObjUtil;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdas.domain.datacollection.entity.annotation.DevStatusAnnotation;
import com.newland.modules.tdas.domain.datacollection.entity.format.DevStatusFormatFactory;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.utils.DateUtils;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.util.JacksonUtil;
import org.springframework.core.NestedExceptionUtils;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Optional;

public class TestCode {
    public static void main(String[] args) throws UnsupportedEncodingException {
        //String text = Const.concatSimInfo("","");
        //System.out.println(text);
        //String text2 = Const.concatSimInfo(null,"");
        //System.out.println(text2);
        //String text3 = Const.concatSimInfo("",null);
        //System.out.println(text3);
        //String text4 = Const.concatSimInfo("123333",null);
        //System.out.println(text4);
        //String text5 = Const.concatSimInfo(null,"34455");
        //System.out.println(text5);
        //String text6 = Const.concatSimInfo("","34455");
        //System.out.println(text6);
        //String text7 = Const.concatSimInfo("4444","");
        //System.out.println(text7);
        //String text8 = Const.concatSimInfo(null,null);
        //System.out.println(text8);
        //Long first = 136731155L;
        //Long last = 138381949L;
        //Long newlast = 140509356L;
        //Long val;
        //if (last > newlast) {
        //    val= first - last;
        //} else {
        //    val= first;
        //}
        //System.out.println(val);
        //Integer val = 1;
        //if(1 == val){
        //    System.out.println("test");
        //}
//        String hour = DateUtils.format(DateUtils.DEFAULT_FMT_HOUR);
//        System.out.println(hour);
        Optional<Integer> optional = null;
        if(optional.isPresent()){
            System.out.println("99"+optional.get());
        }
    }
}
