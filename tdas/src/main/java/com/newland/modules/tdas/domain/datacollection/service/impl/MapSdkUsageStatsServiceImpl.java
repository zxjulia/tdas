package com.newland.modules.tdas.domain.datacollection.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.newland.modules.domain.geo.dto.MapSdkUsageDailyDto;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacenter.model.LocationActDevMonthly;
import com.newland.modules.tdas.domain.datacenter.service.LocationActDevMonthlyService;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;
import com.newland.modules.tdas.domain.datacollection.entity.DataObjUtil;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdas.domain.datacollection.service.MapSdkUsageStatsService;
import com.newland.modules.tdas.feign.statistic.RemoteGeoLocationApi;
import com.newland.modules.tdas.utils.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.fty.web.base.util.JacksonUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/30 19:10
 * @description：device status service
 * @modified By：
 * @version: $
 */
@Service
@Slf4j
public class MapSdkUsageStatsServiceImpl implements MapSdkUsageStatsService {


    @Autowired
    private RemoteGeoLocationApi remoteGeoLocationApi;

    @Autowired
    private LocationActDevMonthlyService locationActDevMonthlyService;
    @Override
    public void saveMapSdkUsage(DataObj dataObj, String sn, String oid, DeviceBindEntity deviceBindInfo) {

        Item locationParameter = DataObjUtil.fetchDeviceItem(dataObj, "LOCATION_COUNTS");
        if(Objects.isNull(locationParameter)) {
            log.info("locationParameter is null" );
            return;
        }


        String parameterJson = locationParameter.getValue();
        log.debug("parameterJson:{}", parameterJson);
        Map<String, Object> paramsMap = parseJsonToNestedMap(parameterJson);

        List<MapSdkUsageDailyDto> dailyList = new ArrayList<>();

        if (paramsMap.containsKey("dailyStats")) {
            Object dailyStatsObj = paramsMap.get("dailyStats");
            List<Map<String, Object>> dailyStatsData = new ArrayList<>();
            dailyStatsData = (List<Map<String, Object>>) dailyStatsObj;
            for (Map<String, Object> dayItem : dailyStatsData) {
                String dateStr = (String) dayItem.get("date");

                Long statDay = parseDateToLong(dateStr);

                if (dayItem.containsKey("stats")) {
                    List<Map<String, Object>> details = (List<Map<String, Object>>) dayItem.get("stats");
                    for (Map<String, Object> detail : details) {

                        MapSdkUsageDailyDto mapSdkUsageDailyDto = new MapSdkUsageDailyDto();
                        mapSdkUsageDailyDto.setDevSn(sn);
                        mapSdkUsageDailyDto.setOrgId(deviceBindInfo.getOrgId());
                        mapSdkUsageDailyDto.setMerchantId(deviceBindInfo.getMerchantId() != null ? deviceBindInfo.getMerchantId() : -1L);
                        mapSdkUsageDailyDto.setModelCode(deviceBindInfo.getModelCode());
                        mapSdkUsageDailyDto.setOid(oid);
                        String sdkType = (String) detail.get("sdk");
                        mapSdkUsageDailyDto.setSdkType(sdkType);

                        mapSdkUsageDailyDto.setSuccessCount(getLongValue(detail, "successCount"));
                        mapSdkUsageDailyDto.setFailCount(getLongValue(detail, "failCount"));

                        mapSdkUsageDailyDto.setStatisticDay(statDay);


                        dailyList.add(mapSdkUsageDailyDto);
                        log.info(mapSdkUsageDailyDto.toString());
                    }
                }



                remoteGeoLocationApi.save(dailyList);

                //记录sdk定位的月活跃
                LocationActDevMonthly locationActDevMonthly = new LocationActDevMonthly();
                locationActDevMonthly.setLocationType(Const.LocationType.SDK);
                locationActDevMonthly.setLocationProvider(Const.LocationProvider.QUALCOMM);
                locationActDevMonthly.setDevSn(sn);
                locationActDevMonthly.setModelCode(deviceBindInfo.getModelCode());
                locationActDevMonthly.setMonth(DateUtils.getCurrentYearMonth());
                locationActDevMonthly.setOrgId(deviceBindInfo.getOrgId());
                locationActDevMonthly.setOid(oid);
                locationActDevMonthly.setMerchantId(deviceBindInfo.getMerchantId() != null ? deviceBindInfo.getMerchantId() : -1L);
                locationActDevMonthlyService.insert(locationActDevMonthly);
            }

        }


    }
    private static Long parseDateToLong(String dateStr) {
        if (dateStr == null || dateStr.length() != 8) return null;
        try {
            return Long.parseLong(dateStr);
        } catch (NumberFormatException e) {
            return null;
        }
    }
    private static Long getLongValue(Map<String, Object> map, String key) {
        Object val = map.get(key);
        if (val == null) return null;
        if (val instanceof Number) {
            return ((Number) val).longValue();
        }
        try {
            return Long.parseLong(val.toString());
        } catch (Exception e) {
            return null;
        }
    }

    private Map<String, Object> parseJsonToMap(String parameter) {
        Map<String, Object> resultMap = new HashMap<>();
        JsonNode rootNode = JacksonUtil.str2JsonNode(parameter);

        Iterator<Map.Entry<String, JsonNode>> fields = rootNode.fields();
        while (fields.hasNext()) {
            Map.Entry<String, JsonNode> entry = fields.next();
            String key = entry.getKey();
            JsonNode valueNode = entry.getValue();

            // 处理数组
            if (valueNode.isArray()) {
                List<Object> list = new ArrayList<>();
                for (JsonNode node : valueNode) {
                    list.add(parseNodeToObject(node));
                }
                resultMap.put(key, list);
            }
            // 处理对象
            else if (valueNode.isObject()) {
                resultMap.put(key, parseNodeToObject(valueNode));
            }
            // 处理基本类型
            else {
                resultMap.put(key, valueNode.asText());
            }
        }
        return resultMap;
    }

    /**
     * 把 JsonNode 转换成 Map 或基本类型（核心方法，无任何依赖）
     */
    private Object parseNodeToObject(JsonNode node) {
        if (node.isObject()) {
            Map<String, Object> map = new HashMap<>();
            Iterator<Map.Entry<String, JsonNode>> iterator = node.fields();
            while (iterator.hasNext()) {
                Map.Entry<String, JsonNode> entry = iterator.next();
                map.put(entry.getKey(), entry.getValue().asText());
            }
            return map;
        }
        return node.asText();
    }
    private Map<String, Object> parseJsonToNestedMap(String parameter) {
        Map<String, Object> resultMap = new HashMap<>();
        JsonNode rootNode = JacksonUtil.str2JsonNode(parameter);
        Iterator<Map.Entry<String, JsonNode>> fields = rootNode.fields();

        while (fields.hasNext()) {
            Map.Entry<String, JsonNode> entry = fields.next();
            String key = entry.getKey();
            JsonNode valueNode = entry.getValue();

            if (valueNode.isArray()) {
                // 数组 → 解析为 List<Map<String, Object>>
                List<Map<String, Object>> list = new ArrayList<>();
                for (JsonNode node : valueNode) {
                    list.add(parseJsonNodeToMap(node));
                }
                resultMap.put(key, list);
            } else if (valueNode.isObject()) {
                // 对象 → 解析为 Map<String, Object>
                resultMap.put(key, parseJsonNodeToMap(valueNode));
            } else {
                // 普通值
                resultMap.put(key, valueNode.asText());
            }
        }
        return resultMap;
    }

    /**
     * 把单个 JsonNode 对象转成 Map（支持嵌套，不会变成 String）
     */
    private Map<String, Object> parseJsonNodeToMap(JsonNode node) {
        Map<String, Object> map = new HashMap<>();
        if (!node.isObject()) return map;

        Iterator<Map.Entry<String, JsonNode>> it = node.fields();
        while (it.hasNext()) {
            Map.Entry<String, JsonNode> entry = it.next();
            String k = entry.getKey();
            JsonNode v = entry.getValue();

            if (v.isArray()) {
                // 关键：嵌套数组（details）也解析成 List
                List<Map<String, Object>> subList = new ArrayList<>();
                for (JsonNode subNode : v) {
                    subList.add(parseJsonNodeToMap(subNode));
                }
                map.put(k, subList);
            } else if (v.isObject()) {
                map.put(k, parseJsonNodeToMap(v));
            } else {
                map.put(k, v.asText());
            }
        }
        return map;
    }
}


