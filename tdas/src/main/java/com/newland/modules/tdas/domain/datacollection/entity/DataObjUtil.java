package com.newland.modules.tdas.domain.datacollection.entity;

import com.newland.modules.estatequeryapi.domain.operator.vo.DeviceOnlineCfgVo;
import com.newland.modules.tdas.common.CollectItemEnum;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.common.tlv.SimpleTLVPackage;
import com.newland.modules.tdas.common.tlv.TLVPackage;
import org.fty.web.base.util.ISOUtils;

import java.util.List;
import java.util.stream.Collectors;

public class DataObjUtil {

    public static Item fetchDeviceItem(final DataObj dataObj, String itemName){
        return dataObj.getDevices().stream()
                .filter(item -> item.getItemkey().equalsIgnoreCase(itemName))
                .findFirst().orElse(null);
    }


    /**
     * 按照配置过滤掉数据
     * @param dataObj
     * @param itemName
     * @param deviceOnlineCfgVo
     * @return
     */
    public static Item fetchDeviceItem(final DataObj dataObj, String itemName, DeviceOnlineCfgVo deviceOnlineCfgVo){
        if(getEnabled(deviceOnlineCfgVo,Const.PRE_DATA_COLL+itemName.toUpperCase())) {
            return dataObj.getDevices().stream()
                .filter(item -> item.getItemkey().equalsIgnoreCase(itemName))
                .findFirst().orElse(null);
        }
        return null;
    }

    public static boolean  getEnabled(DeviceOnlineCfgVo deviceOnlineCfgVo,String key){
        if(deviceOnlineCfgVo != null){
            String dataCollect = deviceOnlineCfgVo.getDataCollect();
            TLVPackage tlvPackage = new SimpleTLVPackage();
            tlvPackage.unpack(ISOUtils.hex2byte(dataCollect));
            CollectItemEnum collectItemEnum = CollectItemEnum.getEnumByDesc(key);
            if(collectItemEnum != null) {
                byte[] tlvValue = tlvPackage.getValue(collectItemEnum.getTag());
                if (tlvValue != null) {
                    String enable = new String(tlvValue);
                    //如果运营商配置关闭，则不管安装模板的配置，直接使用运营配置
                    if (Const.INVLDSTATE_VALID_STR.equals(enable)) {
                        return false;
                    }
                }
            }
        }
        return true;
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
