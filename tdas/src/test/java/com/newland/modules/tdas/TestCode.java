package com.newland.modules.tdas;



import com.newland.modules.tdas.domain.datacollection.model.BatteryInfo;
import com.newland.modules.tdas.utils.FieldTrimmer;
import com.newland.modules.tdas.utils.SimpleButCompleteSanitizer;
import org.apache.commons.lang3.RegExUtils;
import org.apache.commons.lang3.StringUtils;


import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Optional;
import java.util.regex.Pattern;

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
//        Optional<Integer> optional = null;
//        if(optional.isPresent()){
//            System.out.println("99"+optional.get());
//        }
        BatteryInfo batteryInfo = new BatteryInfo();
        batteryInfo.setHealthEnable("����������������������������������������������������������������");
        batteryInfo = FieldTrimmer.trimFields(batteryInfo);
        System.out.println(batteryInfo.getHealthEnable());
        String str = "OTT.IOT.ATTMEX.MX\uE6D4\uDB0C\uDC45R_LOGIN=89664";
        String charset = "UTF-8";
        int maxBytes = 64;
        try {
            Pattern FOUR_BYTE_UTF8_PATTERN =
                Pattern.compile("[\\x{10000}-\\x{10FFFF}]");
//            String pattern = "[\uE000-\uF8FF]|[\uDB80-\uDBBF][\uDC00-\uDFFF]|[\uDBC0-\uDBFF][\uDC00-\uDFFF]";
//            str = str.replaceAll("[\uE000-\uF8FF]", "") // 基本PUA
//                .replaceAll("[\uDB80-\uDBFF][\uDC00-\uDFFF]", "") // 所有补充字符
//                .replaceAll("[\uF0000-\uFFFFD]", "") // 补充PUA-A
//                .replaceAll("[\u100000-\u10FFFD]", "") // 补充PUA-B
//                .replaceAll("[\uFFF0-\uFFFF]", ""); // 特殊用途
//            str =  FOUR_BYTE_UTF8_PATTERN.matcher(str).replaceAll("");
//
//            // 4. 确保字符串是有效的 UTF-8
//            str = StringUtils.normalizeSpace(str);
//            byte[] bytes = str.getBytes(charset);
//            if (bytes.length <= maxBytes) {
//                System.out.println("str:"+str);
//            }
//
//            // 按字节截取，然后逐步回退直到是有效字符
//            while (maxBytes > 0) {
//                String truncated = new String(bytes, 0, maxBytes, charset);
//                if (!truncated.isEmpty()) {
//                    System.out.println( "truncated:"+truncated);
//                }
//                maxBytes--;
//            }
            String safe2 = SimpleButCompleteSanitizer.bruteForceSanitize(str);
            System.out.println(safe2);

        } catch (Exception e) {

        }
    }

}
