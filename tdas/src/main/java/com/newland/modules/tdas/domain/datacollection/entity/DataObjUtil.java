package com.newland.modules.tdas.domain.datacollection.entity;

import java.util.List;
import java.util.stream.Collectors;

public class DataObjUtil {

    public static Item fetchDeviceItem(final DataObj dataObj, String itemName){
        return dataObj.getDevices().stream()
                .filter(item -> item.getItemkey().equalsIgnoreCase(itemName))
                .findFirst().orElse(null);
    }

    /**
     * 提取app中关心的指标，其他指标丢弃，如果一个apk中不含任何需要的指标，整个apk节点丢弃
     * @param fatDataObj
     * @param items
     * @return
     */
    public static List<AppItem> fetchAppItems(final DataObj fatDataObj, List<String> items){

        return fatDataObj.getApps()
                .stream()
                //丢弃没有包含任何关心指标的apk节点
                .filter(appItem -> appItem.getStatItems().stream()
                        .filter(item -> items.contains(item.getItemkey())).count()> 0)
                .collect(Collectors.toList())
                .stream()
                //第二轮，把筛选后的apk中的不关心的指标剔除
                .map(appItem ->  {
                    appItem.setStatItems(
                            appItem.getStatItems().stream().filter(item -> items.contains(item.getItemkey()))
                                    .collect(Collectors.toList()));
                    return appItem;
                })
                .collect(Collectors.toList());

    }
}
