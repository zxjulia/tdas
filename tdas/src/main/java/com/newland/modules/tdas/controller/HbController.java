package com.newland.modules.tdas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.newland.modules.tdas.domain.datacenter.dao.StatisticAppMonthDao;

// @RestController
public class HbController {

    private final StatisticAppMonthDao statisticAppMonthDao;

    public HbController(StatisticAppMonthDao statisticAppMonthDao) {
        this.statisticAppMonthDao = statisticAppMonthDao;
    }

    // @GetMapping("/xbb/{day}/{action}/{tableHash}")
    public void hb(@PathVariable("day") String day, @PathVariable("action") String action, 
        @PathVariable("tableHash") int tableHash) {
         if ("insert".equals(action)) {
            statisticAppMonthDao.batchInsert(day, day.substring(0,6), tableHash);
        }
        else if ("update".equals(action)) {
            statisticAppMonthDao.batchUpdate(day, day.substring(0,6), tableHash);
        }
    }
}
