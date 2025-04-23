package com.newland.modules.tdas.utils;

import org.apache.commons.lang3.StringUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * 获取当前IMSI号是哪个运营商的
 */
public class IMSICodeUtils {

    /**
     * 获取SIM卡运营商名称
     *
     * @return
     */
    public static String getImOperator(String imsi) {
        if (StringUtils.isEmpty(imsi) || imsi.length() < 5) {
            return "-";
        }
        String operator = opertorMap.get(imsi.substring(0, 5));
        if (StringUtils.isEmpty(operator) && imsi.length() >= 6) {
            operator = opertorMap.get(imsi.substring(0, 6));
        }
        return StringUtils.isEmpty(operator) ? imsi : operator;
    }

    /**
     * 基础数据
     */
    private static Map<String, String> opertorMap = new HashMap<String, String>() {
        private static final long serialVersionUID = 1L;

        {
            //  巴西
            put("72402", "Telecom Italia Mobile");
            put("72403", "Telecom Italia Mobile");
            put("72404", "Telecom Italia Mobile");
            put("72405", "Claro");
            put("72406", "Vivo S.A.");
            put("72407", "Sercomtel Celular");
            put("72408", "Vivo S.A.");
            put("72411", "Vivo S.A.");
            put("72415", "CTBC Telecom");
            put("72416", "Brasil Telecom Celular SA");
            put("72423", "Vivo S.A.");
            put("72424", "Amazônia Celular S.A.");
            put("72431", "TNL PCS");
            put("72432", "CTBC Celular S.A.");
            put("72433", "CTBC Celular S.A.");
            put("72434", "CTBC Celular S.A.");
            put("72437", "Unicel do Brasil");
            put("72400", "NII Holdings, Inc.");
            put("72439", "NII Holdings, Inc.");

            // 印度
            put("40401", "Vodafone IN");
            put("40402", "AirTel");
            put("40403", "AirTel");
            put("40404", "IDEA");
            put("40405", "Vodafone IN");
            put("40407", "IDEA");
            put("40409", "Reliance");
            put("40410", "AirTel");
            put("40411", "Vodafone IN");
            put("40412", "IDEA");
            put("40413", "Vodafone IN");
            put("40414", "IDEA");
            put("40415", "Vodafone IN");
            put("40417", "AIRCEL");
            put("40419", "IDEA");
            put("40420", "Vodafone IN");
            put("40421", "Loop Mobile");
            put("40422", "IDEA");
            put("40424", "IDEA");
            put("40425", "AIRCEL");
            put("40427", "Vodafone IN");
            put("40428", "AIRCEL");
            put("40429", "AIRCEL");
            put("40430", "Vodafone IN");
            put("40431", "AirTel");
            put("40434", "CellOne");
            put("40436", "Reliance");
            put("40437", "Aircel");
            put("40438", "CellOne");
            put("40441", "Aircel");
            put("40442", "Roshan");
            put("40444", "IDEA");
            put("40445", "Airtel");
            put("40448", "Dishnet Wireless");
            put("40449", "Airtel");
            put("40451", "CellOne");
            put("40452", "Reliance");
            put("40453", "CellOne");
            put("40454", "CellOne");
            put("40455", "CellOne");
            put("40471", "CellOne");
            put("40456", "IDEA");
            put("40457", "CellOne");
            put("40458", "CellOne");
            put("40459", "CellOne");
            put("40460", "Vodafone IN");
            put("40462", "CellOne");
            put("40464", "CellOne");
            put("40466", "CellOne");
            put("40467", "Reliance GSM");
            put("40468", "DOLPHIN");
            put("40469", "DOLPHIN");
            put("40472", "CellOne");
            put("40474", "CellOne");
            put("40476", "CellOne");
            put("40478", "Idea Cellular Ltd");
            put("40480", "BSNL MOBILE");
            put("40481", "CellOne");
            put("40482", "Idea");
            put("40483", "Reliance Smart GSM");
            put("40484", "Vodafone IN");
            put("40485", "Reliance");
            put("40486", "Vodafone IN");
            put("40487", "Idea");
            put("40488", "Vodafone IN");
            put("40489", "Idea");
            put("40490", "AirTel");
            put("40491", "AIRCEL");
            put("40492", "AirTel");
            put("40493", "AirTel");
            put("40496", "AirTel");
            put("40501", "Reliance");
            put("40503", "Reliance");
            put("40504", "Reliance");
            put("40505", "Reliance");
            put("40510", "Reliance");
            put("40513", "Reliance");
            put("405025", "TATA Teleservice");
            put("405026", "TATA Teleservice");
            put("405027", "TATA Teleservice");
            put("405029", "TATA Teleservice");
            put("405030", "TATA Teleservice");
            put("405031", "TATA Teleservice");
            put("405032", "TATA Teleservice");
            put("405033", "TATA Teleservice");
            put("405034", "TATA Teleservice");
            put("405035", "TATA Teleservice");
            put("405036", "TATA Teleservice");
            put("405037", "TATA Teleservice");
            put("405038", "TATA Teleservice");
            put("405039", "TATA Teleservice");
            put("405030", "TATA Teleservice");
            put("405031", "TATA Teleservice");
            put("405032", "TATA Teleservice");
            put("405033", "TATA Teleservice");
            put("405034", "TATA Teleservice");
            put("405035", "TATA Teleservice");
            put("405036", "TATA Teleservice");
            put("405037", "TATA Teleservice");
            put("405038", "TATA Teleservice");
            put("405039", "TATA Teleservice");
            put("405030", "TATA Teleservice");
            put("405031", "TATA Teleservice");
            put("405032", "TATA Teleservice");
            put("405033", "TATA Teleservice");
            put("405034", "TATA Teleservice");
            put("405035", "TATA Teleservice");
            put("405036", "TATA Teleservice");
            put("405037", "TATA Teleservice");
            put("405038", "TATA Teleservice");
            put("405039", "TATA Teleservice");
            put("405041", "TATA Teleservice");
            put("405042", "TATA Teleservice");
            put("405043", "TATA Teleservice");
            put("405044", "TATA Teleservice");
            put("405045", "TATA Teleservice");
            put("405046", "TATA Teleservice");
            put("405047", "TATA Teleservice");
            put("40551", "AirTel");
            put("40552", "AirTel");
            put("40554", "AirTel");
            put("40556", "AirTel");
            put("40566", "Vodafone IN");
            put("40570", "IDEA");
            put("405750", "Vodafone IN");
            put("405751", "Vodafone IN");
            put("405752", "Vodafone IN");
            put("405753", "Vodafone IN");
            put("405754", "Vodafone IN");
            put("405755", "Vodafone IN");
            put("405756", "Vodafone IN");
            put("405799", "IDEA");
            put("405800", "AIRCEL");
            put("405801", "AIRCEL");
            put("405802", "AIRCEL");
            put("405803", "AIRCEL");
            put("405804", "AIRCEL");
            put("405805", "AIRCEL");
            put("405806", "AIRCEL");
            put("405807", "AIRCEL");
            put("405808", "AIRCEL");
            put("405809", "AIRCEL");
            put("405810", "AIRCEL");
            put("405811", "AIRCEL");
            put("405812", "AIRCEL");
            put("405810", "AIRCEL");
            put("405811", "AIRCEL");
            put("405812", "AIRCEL");
            put("405819", "Uninor");
            put("405818", "Uninor");
            put("405820", "Uninor");
            put("405821", "Uninor");
            put("405822", "Uninor");
            put("405824", "Videocon Datacom");
            put("405827", "Videocon Datacom");
            put("405834", "Videocon Datacom");
            put("405844", "Uninor");
            put("405845", "IDEA");
            put("405848", "IDEA");
            put("405850", "IDEA");
            put("405855", "Loop Mobile");
            put("405864", "Loop Mobile");
            put("405865", "Loop Mobile");
            put("405875", "Uninor");
            put("405880", "Uninor");
            put("405881", "Uninor");
            put("405912", "Etisalat DB(cheers) ");
            put("405913", "Etisalat DB(cheers) ");
            put("405914", "Etisalat DB(cheers) ");
            put("405917", "Etisalat DB(cheers) ");
            put("405927", "Uninor");
            put("405929", "Uninor");


            // 中国
            put("46000", "中国移动");
            put("46002", "中国移动");
            put("46004", "中国移动");
            put("46007", "中国移动");
            put("46008", "中国移动");
            put("46010", "中国移动");
            put("46003", "中国电信");
            put("46005", "中国电信");
            put("46011", "中国电信");
            put("46020", "中国铁通");
            put("46001", "中国联通");
            put("46006", "中国联通");
            put("46009", "中国联通");

            // 南非
            put("65530", "South Africa Bokamoso Consortium");
            put("65521", "South Africa Cape Town Metropolitan Council");
            put("65507", "South Africa Cell C");
            put("65532", "South Africa Ilizwi Telecommunications");
            put("65531", "South Africa Karabo Telecoms (Pty) Ltd.");
            put("65510", "South Africa MTN");
            put("65513", "South Africa Neotel");
            put("65511", "South Africa SAPS Gauteng");
            put("65506", "South Africa Sentech");
            put("65502", "South Africa Telkom Mobile / 8.ta");
            put("65533", "South Africa Thinta Thinta Telecommunications");
            put("65501", "South Africa Vodacom");
        }

    };
}
