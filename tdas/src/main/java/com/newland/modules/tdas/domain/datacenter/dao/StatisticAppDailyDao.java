package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.StatisticAppDaily;
import com.newland.modules.tdasapi.entity.AppInstallVo;
import com.newland.modules.tdasapi.entity.AppSummaryVo;
import com.newland.modules.tdasapi.entity.AppTrafficVo;
import com.newland.modules.tdasapi.entity.AppUsageVo;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface StatisticAppDailyDao extends DefaultMapper<StatisticAppDaily> {

		void batchInsert(@Param("collectionDate")String collectionDate,@Param("tableHash")int tableHash);


		List<AppUsageVo> rankByAppUsage(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList);


		List<AppInstallVo> rankByAppInstall(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList);


		List<AppTrafficVo> rankByAppTraffic(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList);

		AppSummaryVo summaryApp(@Param("oid")String oid,@Param("orgIds")List<Long> orgIds);

}




