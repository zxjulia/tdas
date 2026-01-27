package com.newland.modules.tdas;

import com.fasterxml.jackson.core.type.TypeReference;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.model.StatisticApp;
import com.newland.modules.tdas.domain.datacollection.entity.AppItem;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;
import com.newland.modules.tdas.domain.datacollection.entity.DataObjUtil;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.util.JacksonUtil;

import java.io.*;
import java.net.URLDecoder;
import java.util.List;
import java.util.Optional;

public class BatchTranslateData {
    public static void main(String[] args) throws UnsupportedEncodingException {
        String csvFile = "C:\\Users\\Administrator\\Downloads\\N7B305542173.txt";
        String sqlFilePath = "C:\\Users\\Administrator\\Desktop\\N7B305542173.txt";

        String line;
        String csvSplitBy = ",";
        int i = 1;
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            BufferedWriter writer = new BufferedWriter(new FileWriter(sqlFilePath));
            line = br.readLine();
            String data = "";

            while ((line = br.readLine()) != null) {
                if(line.indexOf("BEGIN:")>=0){
                    System.out.println(line);
                }
                if(line.indexOf("data=")>= 0){
                    data = line.substring(line.indexOf("data=")+5);
                    data = URLDecoder.decode(data, "utf-8");
                    String content = Const.readContentFromZip.apply(data);
                    writer.write(content);
                    DataObj dataObj = JacksonUtil.str2Obj(content, new TypeReference<DataObj>() {
                    });
                    Long deviceUpTimeHistory = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "DEVICE_UP_TIME_HISTORY"))
                            .map(Item::getValue).map(Long::new).orElse(0L);
                    Long deviceToday = Optional.ofNullable(DataObjUtil.fetchDeviceItem(dataObj, "DEVICE_UP_TIME_TODAY"))
                            .map(Item::getValue).map(Long::new).orElse(0L);


                    List<AppItem> appItemList = dataObj.getApps();
                    Long appUsageCount = 0L;
                    String appVersion ="" ;
                    String appWifiTraffic="";
                    for (AppItem appItem : appItemList) {
                       if(appItem.getPckgName().equals("com.newland.pospp.detection")){
                           appVersion = appItem.getStatItems().stream()
                                   .filter(item -> item.getItemkey().equalsIgnoreCase("APP_TRAFFIC"))
                                   .findFirst()
                                   .map(Item::getValue).orElse("0");
                           appWifiTraffic = appItem.getStatItems().stream()
                                   .filter(item -> item.getItemkey().equalsIgnoreCase("APP_WIFI_TRAFFIC"))
                                   .findFirst()
                                   .map(Item::getValue).orElse("0");
                           //appUsageCount = Long.valueOf(StringUtils.isNotBlank(appItem.getStatItems().get(0).getValue()) ? appItem.getStatItems().get(0).getValue() : "0");
                       }
                    }
                    System.out.println(dataObj.getUploadTime()+",deviceUpTimeHistory="+deviceUpTimeHistory+",deviceToday="+deviceToday+",appUsageCount="+appWifiTraffic+",version="+appVersion);

                }
            }
            writer.close();
            System.out.println("SQL query written to file successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }



    }
}
