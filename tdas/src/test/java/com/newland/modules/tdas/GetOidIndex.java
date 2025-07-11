package com.newland.modules.tdas;

import org.fty.web.base.dao.DatabaseTableSplit;

public class GetOidIndex {
    public static void main(String[] args) {
        int index = DatabaseTableSplit.getTableIndex("4AEDA59BB4DDCD15F0A4257259855165A906C159EFD50FA805E9FC17F2244B26");
        System.out.println(index);
    }
}
