package com.newland.modules.tdas.domain.datacollection.entity.format;


import com.fasterxml.jackson.core.type.TypeReference;
import com.newland.modules.tdas.domain.datacollection.entity.LatLngEntity;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.util.JacksonUtil;
import org.springframework.stereotype.Component;

@Component("LatLngFmt")
public class LatLngFmt implements DevStatusFormat<String, String> {

    //输入 {lat:12.123124, lng: 122.32423}
    //输出 12.123124,122.32423
    @Override
    public String format(String in, int maxLength) {
        if(StringUtils.isBlank(in)){
            return "";
        }
        LatLngEntity latLngEntity = JacksonUtil.str2Obj(in, new TypeReference<LatLngEntity>() {});
        if(latLngEntity == null || StringUtils.isBlank(latLngEntity.getLat())
                || StringUtils.isBlank(latLngEntity.getLng())){
            return "";
        }
        String lat = latLngEntity.getLat().length() > 12 ? latLngEntity.getLat().substring(0,12) : latLngEntity.getLat();
        String lng = latLngEntity.getLng().length() > 12 ? latLngEntity.getLng().substring(0,12) : latLngEntity.getLng();
        return lat+","+lng;
    }

    public String format(String lat, String lng) {
        // 如果经纬度有一个为空的，那么就不是一个合法的地理位置，直接返回空字符串
        if(StringUtils.isAnyBlank(lat, lng)) {
            return "";
        }
        lat = lat.length() > 12 ? lat.substring(0,12) : lat;
        lng = lng.length() > 12 ? lng.substring(0,12) : lng;
        return lat+","+lng;
    }

}
