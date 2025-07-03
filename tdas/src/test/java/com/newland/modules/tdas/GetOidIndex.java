package com.newland.modules.tdas;

import org.fty.web.base.dao.DatabaseTableSplit;

public class GetOidIndex {
    public static void main(String[] args) {
        int index = DatabaseTableSplit.getTableIndex("6A55F11F0A7B98A463724F17C8C74BF773774A1578376B72FFE60ECBAB57F7C3");
        System.out.println(index);
    }
}
