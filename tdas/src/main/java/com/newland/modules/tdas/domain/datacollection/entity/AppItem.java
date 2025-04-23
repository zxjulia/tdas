package com.newland.modules.tdas.domain.datacollection.entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.LinkedList;
import java.util.List;

public class AppItem {

    private String pckgName;
    @JsonProperty("statItems")
    List<Item> statItems = new LinkedList<>();

    public String getPckgName() {
        return pckgName;
    }

    public void setPckgName(String pckgName) {
        this.pckgName = pckgName;
    }

    public List<Item> getStatItems() {
        return statItems;
    }

    public void setStatItems(List<Item> statItems) {
        this.statItems = statItems;
    }
}
