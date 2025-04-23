package com.newland.modules.tdas;

import com.newland.modules.tdas.domain.datacenter.model.StatisticOrganizationHour;
import com.newland.modules.tdas.domain.datacenter.service.DeviceOnlineHourDetailService;
import com.newland.modules.tdas.job.ScheduleClearTableJobs;
import com.newland.modules.tdas.job.ScheduleJobs;
import org.fty.web.base.exception.AppBizException;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@SpringBootTest
@RunWith(SpringRunner.class)
public class ScheduleTest {

    @Autowired
    private ScheduleJobs jobs;
    @Autowired
    private ScheduleClearTableJobs clearTableJobs;
    @Autowired
    private DeviceOnlineHourDetailService deviceOnlineHourDetailService;
    @Test
    public void test() throws AppBizException {
        //jobs.hourStatisticalJob();
        // clearTableJobs.hourStatisticalJob();
        clearTableJobs.dayStatisticalJob();
    }
    @Test
    public void testClearJob() throws AppBizException {

        List<StatisticOrganizationHour> res = deviceOnlineHourDetailService.statDevOnlineCountByHour(14, "2024101314");
        System.out.println(res);
        //clearTableJobs.cleanDeviceOnlineHourDetail();
    }
}
