package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.StatisticDevMonth;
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
public interface StatisticDevMonthDao extends DefaultMapper<StatisticDevMonth> {

	void batchInsert(@Param("summaryDate")String summaryDate,@Param("summaryMonth")String summaryMonth,@Param("tableHash") int tableHash);

	void batchUpdate(@Param("summaryDate")String summaryDate,@Param("summaryMonth")String summaryMonth,@Param("tableHash") int tableHash);

	CardTradeVo queryCardTradeData(@Param("oid")String oid, @Param("orgId")Long orgId, @Param("devSn")String devSn, @Param("summaryMonthList")List<String> summaryMonthList);

	List<TrafficTrendVo> queryTrafficTrend(@Param("oid")String oid, @Param("devSn")String devSn,
										   @Param("summaryMonthList")List<String> summaryMonthList);
		/**
		 * 查询设备当月统计数据
		 * @param oid
		 * @param orgId
		 * @param devSn
		 * @param summaryMonth
		 * @return
		 */
		Long summaryStatisticDev(@Param("oid")String oid, @Param("orgId")Long orgId,@Param("devSn")String devSn,  @Param("summaryMonth")String summaryMonth);


		/**
		 * 获取活跃设备数量
		 *
		 * @param oid
		 * @param summaryMonth 开始月份
		 * @param onlineDay
		 * @return
		 */
		OperatorOnlineVo summaryOnlineDevice(@Param("oid")String oid, @Param("summaryMonth")String summaryMonth, @Param("onlineDay") Integer onlineDay);

		/**
		 * 获取活跃设备数量
		 *
		 * @param oid
		 * @param summaryMonth 开始月份
		 * @param onlineDay
		 * @return
		 */
		List<OperatorOnlineModelVo> summaryOnlineDeviceByModel(@Param("oid")String oid, @Param("summaryMonth")String summaryMonth, @Param("onlineDay") Integer onlineDay);

		List<OperatorMonthActivityDeviceVo> summaryOperatorActivityDevice(@Param("oids")List<String> oids, @Param("summaryMonth")String summaryMonth, @Param("onlineDay") Integer onlineDay);

		List<DeviceActiveMonthVo> findByCondition(@Param("oid")String oid,@Param("summaryMonth")String summaryMonth,@Param("onlineDay") Integer onlineDay, @Param("summaryMonthList")List<String> summaryMonthList);

		void deleteByMonth(@Param("summaryMonth")String summaryMonth);
}




