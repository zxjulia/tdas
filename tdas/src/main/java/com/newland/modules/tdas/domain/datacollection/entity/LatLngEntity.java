package com.newland.modules.tdas.domain.datacollection.entity;

public class LatLngEntity {
    private String lat;
    private String lng;
    private String locationId;

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLng() {
        return lng;
    }

    public void setLng(String lng) {
        this.lng = lng;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    @Override
    public String toString() {
        return "LatLngEntity{" +
                "lat='" + lat + '\'' +
                ", lng='" + lng + '\'' +
                ", locationId='" + locationId + '\'' +
                '}';
    }
}
