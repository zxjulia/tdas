package com.newland.modules.tdas.domain.datacenter.dao;


import com.newland.modules.tdas.domain.datacenter.dto.SimSignalDto;
import com.newland.modules.tdas.domain.datacenter.model.StatisticDev;
import com.newland.modules.tdas.domain.datacollection.vo.DeviceSummaryResult;
import com.newland.modules.tdasapi.dto.SimSignalStrengthDto;
import com.newland.modules.tdasapi.entity.OperatorModemVo;
import com.newland.modules.tdasapi.entity.OperatorTrendDayVo;
import com.newland.modules.tdasapi.entity.SimSignalStrengthVo;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface StatisticDevDao extends DefaultMapper<StatisticDev> {
		/**
		 * 查找设备在某天的状态统计数据
		 * @param tableHash
		 * @param devSn
		 * @param collectDate
		 * @return
		 */
		StatisticDev findStatisticDev(@Param("tableHash")int tableHash,
																	@Param("oid")String oid,
																	@Param("devSn")String devSn,
																	@Param("collectDate")String collectDate);

		/**
		 * 查找设备最后一天的状态统计数据
		 * @param tableHash
		 * @param devSn
		 * @return
		 */
		StatisticDev findStatisticDevByDevSn(@Param("tableHash")int tableHash,
																				 @Param("oid")String oid,
																				 @Param("devSn")String devSn,@Param("collectionDateList")List<String> collectionDateList);

		/**
		 * 保存终端状态值统计对象
		 * @param tableHash
		 * @param statisticDev
		 */
		void saveStatisticDev(@Param("tableHash")int tableHash,
													@Param("statisticDev") StatisticDev statisticDev);

		/**
		 * 更新终端状态值统计对象
		 * @param tableHash
		 * @param statisticDev
		 */
		void updateStatisticDev(@Param("tableHash")int tableHash,
														@Param("statisticDev") StatisticDev statisticDev);

		OperatorModemVo summaryTrafficCount(@Param("tableHash")int tableHash, @Param("oid")String oid, @Param("collectDate")String collectDate);

		StatisticDev findByDevAndDate(@Param("tableHash")int tableHash,@Param("oid")String oid,@Param("collectDate")String collectDate,@Param("orgId")Long orgId,@Param("devSn")String devSn);

		List<OperatorTrendDayVo> findMerchantTrendDay(@Param("tableHash")int tableHash, @Param("oid")String oid, @Param("collectionDateList")List<String> collectionDateList,@Param("orgIds") List<Long> orgId, @Param("merchantId")Long merchantId);

		void deleteByDay(@Param("tableHash")int tableHash,
										 @Param("collectionDateList")List<String> collectionDateList);

	/**
	 * 汇总 SIM 卡平均信号强度，按 SN group by
	 * @param tableHash
	 * @param oid
	 * @param snList
	 * @param startDate
	 * @param endDate
	 * @return
	 */
		List<DeviceSummaryResult> getAvgSimSignalBySn(@Param("tableHash")int tableHash,
												@Param("oid") String oid,
												@Param("snList")List<String> snList,
												@Param("startDate")String startDate,
										        @Param("endDate")String endDate);

	/**
	 * 汇总 SIM 卡平均信号强度
	 * @param tableHash
	 * @param oid
	 * @return
	 */
	List<SimSignalDto> getAvgSimSignal(@Param("tableHash")int tableHash,
									   @Param("oid") String oid,
									   @Param("orgIds")List<Long> orgIds,
									   @Param("devSn") String devSn,
									   @Param("groupBySimOperator") int groupBySimOperator,
									   @Param("dateList")List<String> dateList);

	void createPartition(@Param("tableHash")int tableHash,@Param("partitionName") String partitionName, @Param("values") String values);


	void deletePartition(@Param("tableHash")int tableHash,@Param("partitionName") String partitionName);

	List<String> getAllPartition(@Param("tableHash")int tableHash,String dbName);
}




