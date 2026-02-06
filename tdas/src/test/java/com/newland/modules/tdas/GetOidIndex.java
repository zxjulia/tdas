package com.newland.modules.tdas;

import org.fty.web.base.dao.DatabaseTableSplit;

public class GetOidIndex {
    public static void main(String[] args) {
        int index = DatabaseTableSplit.getTableIndex("DE781ACBB05924B026900CED8FC3D4F16CE061646AC77C0318FA1752EF8B4B56");
        System.out.println(index);
    }
}
