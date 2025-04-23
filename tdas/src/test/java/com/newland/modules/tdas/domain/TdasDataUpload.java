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
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.util.JacksonUtil;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.test.context.junit4.SpringRunner;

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
    public void V3Upload(){

        String oid = "4AEDA59BB4DDCD15F0A4257259855165A906C159EFD50FA805E9FC17F2244B26";
        String sn = "N7NL01414434";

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
                "\t\t{\n" +
                "\t\t\t\"itemkey\": \"SSID\",\n" +
                "\t\t\t\"value\": \"ssid\",\n" +
                "\t\t\t\"timestamp\": \"20240130121431\",\n" +
                "\t\t\t\"message\": null\n" +
                "\t\t},\n" +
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
                "\t\t\t\"itemkey\": \"NETWORK_STATUS\",\n" +
                "\t\t\t\"value\": \"NORMAL\",\n" +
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
                "\t\t\t\"value\": \"{\\\"status\\\": 1,\\\"isCharging\\\": 1,\\\"batteryQuality\\\": 1,\\\"voltage\\\": 128,\\\"batterySn\\\": \\\"12344477\\\",\\\"isContinueOnline\\\": 0,\\\"isNeverSleep\\\": 0,\\\"cycleCount\\\": 1,\\\"startDate\\\": \\\"20231202\\\",\\\"useDays\\\": 100,\\\"temperature\\\": 18,\\\"internalResistance\\\": 1515870810,\\\"rechargingLevel\\\": 1,\\\"healthStatus\\\": 6,\\\"redYellowReason\\\": 100001,\\\"rechargingLevelParam\\\": \\\"90,100,xxx,100,110, xxx,110,120,xxx,90,100,xxx,100,110,xxx,110,120,xxx\\\",\\\"warningInternalResistanceParam\\\": \\\"0,18,900,18,80,500\\\",\\\"warningChargingTimeParam\\\": \\\"0,10,7620,7840,20,15,20,80,7420,7620,20,15\\\",\\\"yellowCycleCount\\\": 700,\\\"redCycleCount\\\": 1000,\\\"overVoltageLimit\\\": 10,\\\"securityLevel\\\": 0,\\\"printerDetectDelay\\\": 60,\\\"printerCoolDown\\\": 15,\\\"batteryChargingTimeLimit\\\": 72,\\\"yellowWarningOn\\\": 0,\\\"redWarningOn\\\": 0,\\\"protectionUpperLimit\\\": 50,\\\"protectionLowerLimit\\\": 1,\\\"isProtectionEnabled\\\": 1,\\\"replaceMode\\\": 0}\",\n" +
                "\t\t\t\"timestamp\": \"20240130121431\",\n" +
                "\t\t\t\"message\": null\n" +
                "\t\t}\n" +
                "\t],\n" +
                "\t\"org.app\": [\n" +
                "\t\t{\n" +
                "\t\t\t\"pckgName\": \"MAINCTL\",\n" +
                "\t\t\t\"statItems\": [\n" +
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
                "\t\t\t\t}\n" +
                "\t\t\t]\n" +
                "\t\t}\n" +
                "\t],\n" +
                "\t\"org.custom\": []\n" +
                "}";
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
