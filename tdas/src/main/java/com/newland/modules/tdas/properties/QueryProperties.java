package com.newland.modules.tdas.properties;

import lombok.Data;

@Data
public class QueryProperties {
    /**
     * 是否跨库联表查询
     */
    private int crossDatabaseJointQueryTid = 0;

    private String tomsDatabaseName = "toms-mars";

}
