package com.newland.modules.tdas;

import org.fty.web.base.dao.DatabaseTableSplit;

public class GetOidIndex {
    public static void main(String[] args) {
        int index = DatabaseTableSplit.getTableIndex("F1F21E83AF84AB9CFF47623BFB38BD4A66DCD63AAFE2EA85BDA3A4289926F6E2");
        System.out.println(index);
    }
}
