package com.newland.modules.tdas.domain.datacenter.dao;


import com.newland.modules.tdas.domain.datacenter.model.StatisticOperatorDaily;
import com.newland.modules.tdasapi.dto.OperatorModelTrendDto;
import com.newland.modules.tdasapi.entity.*;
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
public interface StatisticOperatorDailyDao extends DefaultMapper<StatisticOperatorDaily> {

		List<OperatorOsTrendMonthVo> findByOperatorOsTrendMonth(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList);

		OperatorPayVo findByOperatorPay(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList,int tableHash);

		//List<ConvensionsVo> queryConvensions(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds,@Param("beginDate")String beginDate,@Param("endDate")String endDate,int tableHash);

		void batchInsert(@Param("collectionDate")String collectionDate,int tableHash);

		List<StatisticOperatorDaily> findBySummaryDate(@Param("summaryDate")String summaryDate);

		List<StatisticOperatorDaily> findByCondition(@Param("summaryDate")String summaryDate,@Param("oid")String oid,@Param("orgId")Long orgId,@Param("resellerId")Long resellerId);

		List<StatisticOperatorVo> findByOid(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDate")String summaryDate);

		List<OperatorModelTrendVo> findByTrendDay(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList, @Param("operatorModelTrendDto")
						OperatorModelTrendDto operatorModelTrendDto);
		List<OperatorModelInventoryTrendVo> findInventoryByTrendDay(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList, @Param("operatorModelTrendDto")
						OperatorModelTrendDto operatorModelTrendDto);
		List<OperatorTrendDayVo> findByOperatorTrendDay(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList, @Param("operatorModelTrendDto")
						OperatorModelTrendDto operatorModelTrendDto);

		List<OperatorOsThirtyVo> findByOperatorOsThirty(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList, @Param("resellerId")Long resellerId);

		void deleteBySummaryDate(@Param("summaryDateList") List summaryDateList);
}




