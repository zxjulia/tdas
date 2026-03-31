package com.newland.modules.tdas.domain.datacollection.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.newland.modules.tdas.domain.datacollection.dto.DeviceNetworkStatsDto;

import java.util.LinkedList;
import java.util.List;

public class DataObj {

    private String oid;
    private String sn;
    private String uploadTime;
    //数据采集(上送)时间, 是0时区 yyyyMMdd
    private String collectionDate;
    @JsonProperty("org.device")
    private List<Item> devices = new LinkedList<>();
    @JsonProperty("org.app")
    private List<AppItem> apps = new LinkedList<>();

    @JsonProperty("org.statistics")
    private DeviceNetworkStatsDto statistics = new DeviceNetworkStatsDto();

    @JsonProperty("org.custom")
    private List customs= new LinkedList<>();

    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public String getUploadTime() {
        return uploadTime;
    }

    public void setUploadTime(String uploadTime) {
        this.uploadTime = uploadTime;
    }

    public List<Item> getDevices() {
        return devices;
    }

    public void setDevices(List<Item> devices) {
        this.devices = devices;
    }

    public List<AppItem> getApps() {
        return apps;
    }

    public void setApps(List<AppItem> apps) {
        this.apps = apps;
    }

    public List getCustoms() {
        return customs;
    }

    public void setCustoms(List customs) {
        this.customs = customs;
    }

    public String getCollectionDate() {
        return collectionDate;
    }

    public void setCollectionDate(String collectionDate) {
        this.collectionDate = collectionDate;
    }


    public DeviceNetworkStatsDto getStatistics() {
        return statistics;
    }
    public void setStatistics(DeviceNetworkStatsDto statistics) {
        this.statistics = statistics;
    }
}
