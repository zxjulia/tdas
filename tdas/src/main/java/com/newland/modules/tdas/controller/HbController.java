//package com.newland.modules.tdas.controller;
//
//import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppDao;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppMonthDao;
//
//import java.util.List;
//
//@RestController
//public class HbController {
//
//
//    private final StatisticAppDao statisticAppDao;
//
//    public HbController(StatisticAppDao statisticAppDao) {
//        this.statisticAppDao = statisticAppDao;
//    }
//
//    @GetMapping("/xbb/{day}/{tableHash}")
//    public void hb(@PathVariable("day") String day,
//        @PathVariable("tableHash") int tableHash) {
//        List<String> summaryDateList = com.newland.modules.tdas.utils.DateUtils.dayslist(day,1);
//        statisticAppDao.deleteByDay(tableHash,summaryDateList);
//    }
//}
