package com.newland.modules.tdas.domain;

import com.fasterxml.jackson.core.type.TypeReference;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;
import com.newland.modules.tdas.domain.datacollection.entity.DataObjUtil;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdas.domain.datacollection.entity.annotation.DevStatusAnnotation;
import com.newland.modules.tdas.domain.datacollection.entity.format.DevStatusFormatFactory;
import com.newland.modules.tdas.domain.datacollection.model.StatusDevice;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBService;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBV3Service;
import com.newland.modules.tdas.utils.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.util.JacksonUtil;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Optional;

/**
 * 大数据上送测试类
 */
@SpringBootTest
@RunWith(SpringRunner.class)
public class TdasDataUpload {

    @Autowired
    @Qualifier("localDBV3Service")
    private LocalDBV3Service localDBV3Service;

    @Autowired
    @Qualifier("localDBService")
    private LocalDBService localDBService;

    /**
     * V3
     */
    @Test
    public void V3Upload() throws IOException{

        String oid = "4AEDA59BB4DDCD15F0A4257259855165A906C159EFD50FA805E9FC17F2244B26";
        String sn = "NA8A00234470";

        String content = "{\n" +
            "\t\"oid\": \"4AEDA59BB4DDCD15F0A4257259855165A906C159EFD50FA805E9FC17F2244B26\",\n" +
            "\t\"sn\": \"N7NL01414434\",\n" +
            "\t\"uploadTime\": \"20240130121431\",\n" +
            "\t\"org.device\": [\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"STORAGE_AVAILABLE\",\n" +
            "\t\t\t\"value\": \"28229632\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"IMEI\",\n" +
            "\t\t\t\"value\": \"359368091373090\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
//            "\t\t{\n" +
//            "\t\t\t\"itemkey\": \"SSID\",\n" +
//            "\t\t\t\"value\": \"ssid\",\n" +
//            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
//            "\t\t\t\"message\": null\n" +
//            "\t\t},\n" +
            "{\n" +
            "\t\t\t\"itemkey\": \"LAT_LNG\",\n" +
            "\t\t\t\"value\": \"{\\\"lat\\\":\\\"26.0235\\\",\\\"lng\\\":\\\"119.416783\\\"}\",\n" +
            "\t\t\t\"timestamp\": \"20251031134506\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t}," +
            "\t{\n" +
            "\t\t\t\"itemkey\": \"SIM_CARD\",\n" +
            "\t\t\t\"value\": \"[{\\\"imei\\\":\\\"861534076881537\\\",\\\"slotStatus\\\":\\\"0\\\"}]\",\n" +
            "\t\t\t\"timestamp\": \"20251031134505\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},"+
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"DEVICE_MANUFACTURER\",\n" +
            "\t\t\t\"value\": \"C1C3\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"BATTERY_STATUS\",\n" +
            "\t\t\t\"value\": \"3\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"BATTERY_AVAILABLE\",\n" +
            "\t\t\t\"value\": \"207048\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"NETWORK_TYPE\",\n" +
            "\t\t\t\"value\": \"0\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"SIGNAL_STRENGTH\",\n" +
            "\t\t\t\"value\": \"31\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"DEVICE_UP_TIME_HISTORY\",\n" +
            "\t\t\t\"value\": \"700\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "{\n" +
            "\t\t\t\"itemkey\": \"NETWORK_IPV4\",\n" +
            "\t\t\t\"value\": \"192.168.31.55\",\n" +
            "\t\t\t\"timestamp\": \"20251031134506\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},"+
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"PRINTER_STATUS\",\n" +
            "\t\t\t\"value\": 4,\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"ICCARD_STATUS\",\n" +
            "\t\t\t\"value\": \"NORMAL\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"RFCARD_STATUS\",\n" +
            "\t\t\t\"value\": \"NORMAL\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"MAGNETICCARD_STATUS\",\n" +
            "\t\t\t\"value\": \"NORMAL\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"battery_api_sys|class|nl_bhd|white_list\",\n" +
            "\t\t\t\"value\": \"0,1,2,3,4,5,6,7,8,9,10,11,12\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"battery_api_sys|class|nl_bhd|age_err|enable\",\n" +
            "\t\t\t\"value\": \"0\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"battery_api_sys|class|nl_bhd|resistance_err|enable\",\n" +
            "\t\t\t\"value\": \"0\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"battery_api_health_enable\",\n" +
            "\t\t\t\"value\": \"1\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"battery_api_sys|class|nl_bhd|bat_attenuation|enable\",\n" +
            "\t\t\t\"value\": \"0\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"battery_api_sys|class|nl_bhd|volt_diff_err|enable\",\n" +
            "\t\t\t\"value\": \"0\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +

            "{\"itemkey\":\"STORAGE_MODULE_INFO\",\"value\":\"{\\\"fwVersion\\\":\\\"0x0900000000000004\\\",\\\"lifeTime\\\":\\\"0x01 0x01\\\",\\\"manuId\\\":\\\"0x000015\\\",\\\"manuName\\\":\\\"FN62BB\\\"}\",\"timestamp\":\"20250812163529\",\"message\":null}," +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"NETWORK_STATUS\",\n" +
            "\t\t\t\"value\": \"NORMAL\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"DEVICE_MODEL\",\n" +
            "\t\t\t\"value\": \"ME51\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"WIFI_CONNECTED\",\n" +
            "\t\t\t\"value\": \"{\\\"ip\\\"\\\"192.168.31.18\\\",\\\"mac\\\":\\\"00:9b:08:d3:79:18\\\",\\\"ssid\\\":\\\"Redmi_F3E7\\\"}\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
//            "{\n" +
//            "\t\t\t\"itemkey\": \"LAT_LNG\",\n" +
//            "\t\t\t\"value\": \"{\\\"lat\\\":\\\"26.0235\\\",\\\"lng\\\":\\\"119.416783\\\"}\",\n" +
//            "\t\t\t\"timestamp\": \"20251031134506\",\n" +
//            "\t\t\t\"message\": null\n" +
//            "\t\t}," +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"SIM_CARD_SN\",\n" +
            "\t\t\t\"value\": \"ddd\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"DEVICE_LOCK_STATUS\",\n" +
            "\t\t\t\"value\": \"OFF\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"OTA_VERSION_V1\",\n" +
            "\t\t\t\"value\": \"{\\\"dt\\\":\\\"ME51_SA2\\\",\\\"v\\\":\\\"2.3.0.1_20210826\\\"}\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +

            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"LOCATION\",\n" +
            "\t\t\t\"value\": \"\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"itemkey\": \"BATTERY_INFO\",\n" +
            "\t\t\t\"value\": \"{\\\"batteryAvailable\\\":\\\"100\\\",\\\"batteryChargingTimeLimit\\\":72,\\\"batteryOperationCounts\\\":\\\"23\\\",\\\"batteryQuality\\\":\\\"0\\\",\\\"batteryStatus\\\":\\\"3\\\",\\\"batteryVerifiedState\\\":\\\"0\\\",\\\"healthStatus\\\":2,\\\"fullBatteryLifeTime\\\":1000,\\\"internalResistance\\\":1515870810,\\\"isCharging\\\":1,\\\"isContinueOnline\\\":0,\\\"isNeverSleep\\\":0,\\\"neverSleepScreenDimConfig\\\":300,\\\"oneKeyReplaceNum\\\":0,\\\"overVoltageLimit\\\":8700,\\\"printerCoolDown\\\":15,\\\"printerDetectDelay\\\":60,\\\"rechargingLevel\\\":3,\\\"rechargingLevelParam\\\":\\\"88,100,950,98,110,950,108,120,1600,88,100,950,98,110,950,108,120,1600\\\",\\\"redCycleCount\\\":1000,\\\"redWarningOn\\\":0,\\\"redYellowReason\\\":100000,\\\"replaceMode\\\":2,\\\"screenPowerSaveEnabled\\\":1,\\\"securityLevel\\\":1,\\\"status\\\":5,\\\"temperature\\\":30,\\\"overCurrLimit\\\":1111,\\\"useDays\\\":0,\\\"voltage\\\":8332,\\\"warningChargingTimeParam\\\":\\\"0,15,7620,8040,28,20,25,80,7420,7800,35,25,0,15,7700,8120,28,20,25,80,7600,8000,35,25\\\",\\\"warningInternalResistanceParam\\\":\\\"0,15,850,950,25,80,600,700,0,15,850,950,25,80,600,700\\\",\\\"yellowCycleCount\\\":700,\\\"yellowWarningOn\\\":0,\\\"adapterDetectState\\\":\\\"detecting\\\",\\\"adapterDetectTimestamp\\\":\\\"1750929240\\\",\\\"adapterDetectChargeTime\\\":\\\"-1\\\"}\",\n" +
            "\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\"message\": null\n" +
            "\t\t}\n" +
            "\t],\n" +

            "\t\"org.app\": [\n" +
            "\t\t{\n" +
            "\t\t\t\"pckgName\": \"MAINCTL\",\n" +
            "\t\t\t\"statItems\": [\n" +
            "\t\t\t\t{\n" +
            "\t\t\t\t\t\"itemkey\": \"APP_USAGE_COUNTS\",\n" +
            "\t\t\t\t\t\"value\": \"9580\",\n" +
            "\t\t\t\t\t\"timestamp\": \"20250919095801\",\n" +
            "\t\t\t\t\t\"message\": null\n" +
            "\t\t\t\t},\n" +
            "\t\t\t\t{\n" +
            "\t\t\t\t\t\"itemkey\": \"APP_VERSION_NAME\",\n" +
            "\t\t\t\t\t\"value\": \"1.1.5\",\n" +
            "\t\t\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\t\t\"message\": null\n" +
            "\t\t\t\t}\n" +
            "\t\t\t]\n" +
            "\t\t},\n" +
            "\t\t{\n" +
            "\t\t\t\"pckgName\": \"UOBEKYC\",\n" +
            "\t\t\t\"statItems\": [\n" +
            "\t\t\t\t{\n" +
            "\t\t\t\t\t\"itemkey\": \"APP_VERSION_NAME\",\n" +
            "\t\t\t\t\t\"value\": \"10205\",\n" +
            "\t\t\t\t\t\"timestamp\": \"20240130121431\",\n" +
            "\t\t\t\t\t\"message\": null\n" +
            "\t\t\t\t},\n" +
            "\t\t\t\t{\n" +
            "\t\t\t\t\t\"itemkey\": \"APP_USAGE_COUNTS\",\n" +
            "\t\t\t\t\t\"value\": \"9978\",\n" +
            "\t\t\t\t\t\"timestamp\": \"20250919095801\",\n" +
            "\t\t\t\t\t\"message\": null\n" +
            "\t\t\t\t},\n" +
            "\t\t\t\t{\n" +
            "\t\t\t\t\t\"itemkey\": \"APP_WIFI_TRAFFIC\",\n" +
            "\t\t\t\t\t\"value\": \"450060\",\n" +
            "\t\t\t\t\t\"timestamp\": \"20250919095800\",\n" +
            "\t\t\t\t\t\"message\": \"\"\n" +
            "\t\t\t\t}\n" +
            "\t\t\t]\n" +
            "\t\t}\n" +
            "\t],\n" +
            "\t\"org.custom\": []\n" +
            "}";
        content = FileUtils.getJsonString("src/test/java/com/newland/modules/tdas/domain/package.json");
        localDBV3Service.saveRecord(oid, sn, content, "V2");

    }


    @Test
    public void V1Upload() throws UnsupportedEncodingException {
        String data = "UEsDBBQAAAAIANFhPlgJRHyU8AEAALEHAAANABwAdG1wL3RkYXMtZGF0YVVUCQADKei4ZSnouGV1eAsAAQToAwAABOgDAAC1ldtu4jAQht%2FF1yjyIcfeTRyHzTYH5Bh20aaKIkAIFQraBKQV4t3XpbCyttzQtLcz9veP%2F5lkjmi7mqMHFDCfMhbFEcY%2Bx%2BCGTNgecWPmAXFi16WO7duCO0EciJC5HhbUpeDQiMYstoGjAWpfNOe743sYk8DHPtax%2FW69beZqtVnoHMXUxoRhQonNiM5ufy%2Bt%2BeKwmunsryNadYvN8%2BKPPlmqQsJQ1DCBJIUwFfrwoVnvzxSf0sBlVIc6zW27ZrO7BdeptlnqGy%2F79fo0MPFJJhKDyJyAuT4OCPMYDnAPcFkmkQFuW%2B3tx2mRmCRc1Bnk4xi4GkshDTgnnPWAh6CUkNO6VKDGpenGJ0Bv9g172PZ7wHOhfhTysVbTkcnt1a9kmEOqPZAiH6pvpgukB3Ykk1z78N5b8ZOLkUqKvM%2Fwcg4yes%2FOC5lB2gMs4y8CZzDUvfuyuq9z8fnk6wdYRCI1uJlw%2BkzHhZoW%2FEbNRRz3QBcK6omQpZ6wekIM7LFC865CD9W5%2BLoEWqFBhQ7nELWYhS1SayWCfepW6NSjBv0uuIz4Vf0%2B2tPbYmh2u%2FNW2M2el3lzXiAZJDlXr63QqC7Rku1%2FiwNGo38G5JCZ%2FwliEcu5s5LXlxn64yIUj1P%2BQX1M8d36Fy9m%2B7bbbrTW0%2BkvUEsBAh4DFAAAAAgA0WE%2BWAlEfJTwAQAAsQcAAA0AGAAAAAAAAQAAAKSBAAAAAHRtcC90ZGFzLWRhdGFVVAUAAynouGV1eAsAAQToAwAABOgDAABQSwUGAAAAAAEAAQBTAAAANwIAAAAA";
        data = URLDecoder.decode(data, "utf-8");

        String content = Const.readContentFromZip.apply(data);
        DataObj dataObj = JacksonUtil.str2Obj(content, new TypeReference<DataObj>() {
        });
        DataObj localObj = new DataObj();
        localObj.setOid(dataObj.getOid());
        localObj.setSn(dataObj.getSn());
        localObj.setUploadTime(dataObj.getUploadTime());
        //copy 终端状态属性
        localObj.setDevices(dataObj.getDevices());

        //应用(列出要的，没列的都丢弃)
        localObj.getApps().addAll(DataObjUtil.fetchAppItems(dataObj, Arrays.asList(
                "APP_WIFI_TRAFFIC", "APP_TRAFFIC", "TRAFFIC_LAN", "CELLULAR_TYPE",
                "APP_EVENT_INSTALL", "APP_EVENT_UPDATE", "APP_USAGE_COUNTS",
                "APP_VERSION_NAME", "APP_NAME", "APP_VERSION_CODE")));
        StatusDevice target = new StatusDevice();
        for (Field field : StatusDevice.class.getDeclaredFields()) {
            DevStatusAnnotation annotation = field.getAnnotation(DevStatusAnnotation.class);
            if (annotation != null) {
                Item item = DataObjUtil.fetchDeviceItem(localObj, annotation.uploadItem());
                if (item != null) {
                    //对值做格式化处理，并设置到对应的属性中
                    Object val = Optional.ofNullable(DevStatusFormatFactory.getFormat(annotation.formatter()))
                            .map(format -> format.format(item.getValue(), annotation.maxLen()))
                            .orElse(item.getValue());
                    field.setAccessible(true);
                    try {
                        field.set(target, val);
                    } catch (IllegalAccessException e) {
                        System.out.println(NestedExceptionUtils.buildMessage("Error when reflect setting", e));
                    }
                }
            }
        }

        //兼容旧版本
        if (StringUtils.isNotBlank(target.getPrinterStatus())) {
            if("normal".equalsIgnoreCase(target.getPrinterStatus())) {
                target.setPrinterStatus("0");
            }else if("out_of_paper".equalsIgnoreCase(target.getPrinterStatus())){
                target.setPrinterStatus("2");
            }else if("exception".equalsIgnoreCase(target.getPrinterStatus())){
                target.setPrinterStatus("-1");
            }else if(target.getPrinterStatus().length() > 8){
                target.setPrinterStatus("-1");
            }
        }
        System.out.println(target.getPrinterStatus());
    }

}
