package com.newland.modules.tdas.utils;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;
import com.newland.modules.tdas.domain.datacollection.entity.DataObjUtil;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdas.domain.datacollection.model.BatteryInfo;
import org.apache.commons.lang3.StringUtils;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * @author zengxx
 * @create 2025/09/20
 * @description
 */
public class BatterySetUtils {
  private static final Optional<Integer> getIntegerValueFromDeviceItem(DataObj dataObj, String key) {
    Item item = DataObjUtil.fetchDeviceItem(dataObj, key);
    if (item == null || item.getValue() == null) {
      return Optional.empty();
    }
    if(Const.UNKNOWN.equals(item.getValue())|| StringUtils.isBlank(item.getValue())){
      return Optional.ofNullable(null);
    }
    try {
      return Optional.of(Integer.valueOf(item.getValue()));
    } catch (NumberFormatException e) {
      return Optional.empty();
    }
  }

  public static void setValuesIfPresent(DataObj dataObj, BatteryInfo target,BatteryInfo oldData) {
    if(oldData != null) {
      target.setHealthWhiteList(oldData.getHealthWhiteList());
      target.setAgeErrEnable(oldData.getAgeErrEnable());
      target.setResistanceErrEnable(oldData.getResistanceErrEnable());
      target.setBatAttenuationEnable(oldData.getBatAttenuationEnable());
      target.setVoltDiffErrEnable(oldData.getVoltDiffErrEnable());
    }
    // 只处理存在的字段
    setIfStringPresent(dataObj, target,"battery_api_sys|class|nl_bhd|white_list",target::setHealthWhiteList);

    setIfStringPresent(dataObj, target, "battery_api_sys|class|nl_bhd|age_err|enable", target::setAgeErrEnable);
    setIfStringPresent(dataObj, target, "battery_api_sys|class|nl_bhd|resistance_err|enable", target::setResistanceErrEnable);
    setIfStringPresent(dataObj, target, "battery_api_sys|class|nl_bhd|bat_attenuation|enable", target::setBatAttenuationEnable);
    setIfStringPresent(dataObj, target, "battery_api_sys|class|nl_bhd|volt_diff_err|enable", target::setVoltDiffErrEnable);
    setIfStringPresent(dataObj, target, "battery_api_health_enable", target::setHealthEnable);
  }

  private static final void setIfPresent(DataObj dataObj, BatteryInfo target, String key, Consumer<Integer> setter) {
    Optional<Integer> optionalValue = getIntegerValueFromDeviceItem(dataObj, key);
// 方法一：使用 isPresent() 检查
    if (optionalValue.isPresent()) {
      // 注意：get() 可能得到 null！
      setter.accept(optionalValue.get());
    }
  }

  private static final void setIfStringPresent(DataObj dataObj, BatteryInfo target, String key, Consumer<String> setter) {
    getStringValueFromDeviceItem(dataObj, key).ifPresent(setter);
  }

  private static final Optional<String> getStringValueFromDeviceItem(DataObj dataObj, String key) {
    Item item = DataObjUtil.fetchDeviceItem(dataObj, key);
    if (item == null || item.getValue() == null) {
      return Optional.empty();
    }
    try {
      return Optional.of(String.valueOf(item.getValue()));
    } catch (NumberFormatException e) {
      return Optional.empty();
    }
  }
}
