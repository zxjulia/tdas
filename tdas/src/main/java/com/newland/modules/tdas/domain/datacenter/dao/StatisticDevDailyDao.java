package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.StatisticDevDaily;
import com.newland.modules.tdasapi.entity.CardTradeVo;
import com.newland.modules.tdasapi.entity.ConvensionsVo;
import com.newland.modules.tdasapi.entity.OperatorTrendDayVo;
import com.newland.modules.tdasapi.entity.TrafficTrendVo;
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
public interface StatisticDevDailyDao extends DefaultMapper<StatisticDevDaily> {

	List<TrafficTrendVo> queryTrafficTrend(@Param("tableHash")int tableHash, @Param("oid")String oid,
										   @Param("orgId")Long orgId, @Param("devSn")String devSn,
										   @Param("summaryDateList") List summaryDateList,
										   @Param("dateUnit") String dateUnit);

	//CardTradeVo queryCardTradeData(@Param("oid")String oid, @Param("orgId")Long orgId, @Param("devSn")String devSn, @Param("beginDate")String beginDate, @Param("endDate")String endDate);

	List<ConvensionsVo> queryConvensions(@Param("oid") String oid, @Param("orgId") Long orgId, @Param("devSn") String devSn, @Param("summaryDateList") List summaryDateList,@Param("tableHash")int tableHash);

	void insertStatisticDevDailyBatch(@Param("collectionDate")String collectionDate,@Param("tableHash")int tableHash);

	//Long summaryStatisticDev(@Param("oid")String oid, @Param("orgId")Long orgId,@Param("devSn")String devSn, @Param("beginDate")String beginDate, @Param("endDate")String endDate);

	//List<OperatorTrendDayVo> findMerchantTrendDay(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("merchantId")Long merchantId, @Param("beginDate")String beginDate, @Param("endDate")String endDate,@Param("tableHash")int tableHash);

	List<String> selectAllModelCode(@Param("oid")String oid,@Param("orgIds")List<Long> orgIds,@Param("tableHash")int tableHash);

	void deleteByDay(@Param("summaryDateList") List<String> summaryDateList,@Param("tableHash")int tableHash);


	void createPartition(@Param("tableHash")int tableHash,@Param("partitionName") String partitionName, @Param("values") String values);


	void deletePartition(@Param("tableHash")int tableHash,@Param("partitionName") String partitionName);
	List<String> getAllPartition(@Param("tableHash")int tableHash,String dbName);
}




