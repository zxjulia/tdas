package com.newland.modules.tdas;

import org.fty.web.base.dao.DatabaseTableSplit;

import java.io.*;

public class GenerateStatisticDevDailySql {
    public static void main(String[] args) {
        String csvFile = "C:\\Users\\Administrator\\Downloads\\运营汇总记录.csv";
        String sqlFilePath = "C:\\Users\\Administrator\\Downloads\\all_to_sub_statistic_dev_daily.sql";

        String line;
        String csvSplitBy = ",";
        int i = 1;
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            BufferedWriter writer = new BufferedWriter(new FileWriter(sqlFilePath));
            line = br.readLine();
            while ((line = br.readLine()) != null) {
                String[] data = line.split(csvSplitBy);
                String oid = data[0];
                if(oid.length() > 64){
                    oid = oid.substring(1,65);
                }
                // 在这里处理每一行的数据
                //System.out.println(oid);
                int index = DatabaseTableSplit.getTableIndex(oid);
                String sql = "INSERT INTO `datacenter-mars`.t_statistic_dev_daily" + index +
                        "(statistic_dev_daily_id ,oid, org_id, reseller_id, merchant_id, summary_date, os, model_code, dev_sn, device_usage_count, swip_count, contact_count, contactless_count, print_count, print_meters_count, traffic_2g, traffic_3g, traffic_4g, traffic_5g, traffic_wifi, traffic_lan, device_up_time, device_up_time_history)\n" +
                        "select * from t_statistic_dev_daily tsdd where oid = '"+oid+"';\n\nselect '========Task "+ i++ +"=============';\n\n";
                writer.write(sql);
            }
            writer.close();
            System.out.println("SQL query written to file successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
