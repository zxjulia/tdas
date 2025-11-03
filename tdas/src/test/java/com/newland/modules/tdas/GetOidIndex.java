package com.newland.modules.tdas;

import org.fty.web.base.dao.DatabaseTableSplit;

public class GetOidIndex {
    public static void main(String[] args) {
        int index = DatabaseTableSplit.getTableIndex("BDFA78C6C9430931990856D4F8A915EB675C128565BA91EA9B1D65BA2FABD900");
        System.out.println(index);
    }
}
