package com.newland.modules.tdas.common;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.bouncycastle.asn1.x500.style.X500NameTokenizer;

import java.io.ByteArrayInputStream;
import java.time.format.DateTimeFormatter;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class Const {

    public static final String CHAR_SPLIT = ":";

//    public static BiFunction<String, String, String> combineStrFunc = (a,b) -> a+CHAR_SPLIT+b;

    /**
     * 日期中的天是奇数还是偶数
     * 返回： 奇数 "_odd"； 偶数 "_even"
     */
    public static Function<String, String> dayOddOrEvenFunc = (dayStr) -> {
        int day = Integer.parseInt(dayStr.substring(6, 8));
        if((day & 0x01) == 0)
            return DayOddEven.EVEN;
        else
            return DayOddEven.ODD;
    };

    private static final class DayOddEven{
        /**
         * 奇数
         */
        public static final String ODD = "_odd";
        /**
         * 偶数
         */
        public static final String EVEN = "_even";
    }

    public final static String PLAT_CODE = "TOMS";

    public final static class header{
        public static final String oldTime = "X-TDAS-TIME";
        public static final String oldAuth = "X-TDAS-AUTH";
        public static final String oldForm = "X-TDAS-FORM";
        public static final String authalg = "x-authalg";
        //v4
        public static final String clientSubjectDn = "x-client-subject-dn";

        public static final String clientCert= "x-client-cert-fp";
    }

    public static class SignType {
        public final static String AES = "cbc-mac";
    }

    public final static class PreviousCode{
        public static final String SUCC = "00";
        public static final String SIGN_ERROR = "1001";

    }

    public final static class TdasVersion{
        public static final String V1 = "v1";
        public static final String V2 = "v2";
    }

    public final static class DateUnit{

        public static final String HOUR = "Hour";

        public static final String DAY = "Day";

        public static final String MONTH = "Month";
    }

    public final static long DEFAULT_NULL_NUMBER = 999999999999999999L;

    public final static class Module{
        public static final String BATTERY_CHARGE = "BATTERY_CHARGE";
        public static final String CONTACT_CARD = "CONTACT_CARD";
        public static final String SWIPE_CARD = "SWIPE_CARD";
        public static final String PRINT = "PRINT";
        public static final String SCREEN_TOUCH = "SCREEN_TOUCH";
        public static final String USB = "USB";
        public static final String STORAGE = "STORAGE";
    }

    public final static class DataType{

        public static final Integer X_AXIS = 0;

        public static final Integer Y_AXIS = 1;

        public static final Integer LEGEND = 2;
    }


    /**
     * 有效状态
     **/
    public static final int VLDSTATE_VALID = 1; // 有效状态

    /**
     * 无效状态
     **/
    public static final int VLDSTATE_INVALID = 0;


    /**
     * 有效状态
     **/
    public static final String INVLDSTATE_VALID_STR = "0"; // 有效状态

    //Byte转成M
    public final static int STORAGE_UNIT = 1000000;

    //Byte转成M
    public final static int TRAFFIC_UNIT = 1048576;

    public static Function<String, String> readContentFromZip = (zipBase64) -> {
        byte[] zipBytes = Base64.decodeBase64(zipBase64);
        ZipEntry ze  = null;
        StringBuilder content = new StringBuilder();
        try( ByteArrayInputStream bis = new ByteArrayInputStream(zipBytes)) {
            ZipInputStream zis = new ZipInputStream(bis);
            while((ze = zis.getNextEntry()) != null){
                if(ze.isDirectory())
                    continue;
                byte[] buf = new byte[4096];
                int chunk = 0;
                //通过循环一次把数据全部都读到内存中去
                while(  (chunk = zis.read(buf)) != -1 ){
                    content.append(new String(buf, 0, chunk,"UTF-8"));
                }
                break;
            }
        } catch (Exception e) {

        }
        return content.toString();
    };
    /**
     * 拼接sim卡信息格式为 sim1|sim2
     */
    public static String concatSimInfo(String sim1,String sim2){
        String sim = "";
        if(sim1 != null){
            if(StringUtils.isNotBlank(sim1)){
                sim = sim1 + "|";
            }else{
                sim = "-|";
            }
        }
        if(sim2 != null) {
            if (StringUtils.isNotBlank(sim2)) {
                sim += sim2+ "|";
            } else {
                sim += "-|";
            }
        }
        return sim.substring(0,sim.length()> 0?sim.length()-1:0);
    }
    public static final DateTimeFormatter FMT_DAY_SHORT = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * 推送给预警平台的额外字段
     */
    public final static class PreWarnAdditionalField{
        // 旧的 APN 信息
        public static final String OLD_DEFAULT_APN = "OLD_DEFAULT_APN";
        // APN 信息
        public static final String DEFAULT_APN = "DEFAULT_APN";
        // 旧的 sim 卡 序列号
        public static final String NEW_SIM_CARD_SN = "SIM_CARD_SN";
        // 旧的 sim 卡 序列号
        public static final String OLD_SIM_CARD_SN = "OLD_SIM_CARD_SN";

        //电池健康度
        public static final String BATTERY_HEALTH = "BATTERY_HEALTH";

        //电池健康状态
        public static final String BATTERY_QUALITY = "BATTERY_QUALITY";

        //电池健康状态
        public static final String BATTERY_HEALTH_STATUS_YELLOW = "BATTERY_HEALTH_STATUS_YELLOW";

        //电池健康状态
        public static final String BATTERY_HEALTH_STATUS_RED = "BATTERY_HEALTH_STATUS_RED";

        //红色警报弹窗开关
        public static final String RED_WARNING_ON = "RED_WARNING_ON";


        //黄色警报弹窗开关
        public static final String YELLOW_WARNING_ON = "YELLOW_WARNING_ON";

        //异常原因
        public static final String DEAD_REASON = "DEAD_REASON";

        //充电保护是否开启
        public static final String IS_PROTECTION_ENABLED = "IS_PROTECTION_ENABLED";

        //电池SN
        public static final String BATTERY_SN = "BATTERY_SN";

        //电池循环次数
        public static final String CYCLE_COUNT = "CYCLE_COUNT";

        //电池客户开始使用时间
        public static final String START_DATE = "START_DATE";

        //电池安全等级
        public static final String SECURITY_LEVEL = "SECURITY_LEVEL";

        //是否持续充电
        public static final String IS_CONTINUE_ONLINE = "IS_CONTINUE_ONLINE";


    }

    //分布式锁
    public static final String DISTRIBUTED_LOCK_HEAD = "TDAS-TRANS";

    //分布式锁
    public static final String DISTRIBUTED_LOCK_HEAD_XTMS = "TDAS-XTMS-TRANS";

    public static final long DISTRIBUTED_WAIT_TIME = 0;

    public static final long DISTRIBUTED_LOCK_TIME = 3000;

    public static final class BatteryHealth{
        public static final Integer BATTERY_HEALTH_UNKNOWN = 1;
        public static final Integer BATTERY_HEALTH_GOOD = 2;
        public static final Integer BATTERY_HEALTH_OVERHEAT =3;
        public static final Integer BATTERY_HEALTH_DEAD = 4;
        public static final Integer BATTERY_HEALTH_OVER_VOLTAGE = 5;
        public static final Integer BATTERY_HEALTH_UNSPECIFIEDFAILURE = 6;
        public static final Integer BATTERY_HEALTH_COLD = 7;
        public static final Integer POWER_SUPPLY_HEALTH_SAFETY_TIMER_EXPIRE = 9;

    }

    public static final class RED_YELLOW_REASON_RANGE{
        public static final Integer RED_YELLOW_REASON_RANGE_BEGIN = 100000;
        public static final Integer RED_YELLOW_REASON_RANGE_END = 100255;
    }

    public static class ChartType {
        /**
         * line
         */
        public static final String LINE = "line";

        /**
         * bar
         */
        public static final String BAR = "bar";
    }

    public static int NULL_VALUE = 1515870810;

    public static String UNKNOWN = "unknown";

    public static final String DB_NAME = "datacenter-mars";

    // 分区名称前缀
    public static final String PARTITION_NAME_PREFIX = "p";

    public static final String PRE_DATA_COLL = "DATA_COLL_";

    private static final String REPLAY_ATTACK_TAG = "1";
    private static final String CERT_CN_KEY = "CN";
    static final String CHAR_EQUAL = "=";


    public static class LocationType {
        /**
         * API
         */
        public static final String API = "api";

        /**
         * SDK
         */
        public static final String SDK = "sdk";
    }
    public static class LocationProvider {
        /**
         * API
         */
        public static final String QUALCOMM = "qualcomm";

        /**
         * SDK
         */
        public static final String GOOGLE = "google";
    }

    public static class LocationResult {
        /**
         * API
         */
        public static final int SUCCESS = 0;

        /**
         * SDK
         */
        public static final int FAILD = 1;
    }


    public static final Function<String, String> cnInSubjectDNFunc = subjectInfo -> {
        X500NameTokenizer tokenizer = new X500NameTokenizer(subjectInfo);
        String cn = "";
        while (tokenizer.hasMoreTokens()) {
            String[] keyAndValue = tokenizer.nextToken().split(CHAR_EQUAL);
            if (keyAndValue.length == 2 && CERT_CN_KEY.equalsIgnoreCase(keyAndValue[0])) {
                cn = keyAndValue[1];
                break;
            }
        }
        return cn;
    };

    ;
}
