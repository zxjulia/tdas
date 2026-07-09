package com.newland.modules.tdas.domain.datacenter.dao;


import com.newland.modules.tdas.domain.datacenter.model.StatisticApp;
import com.newland.modules.tdasapi.entity.DeviceAppDataVo;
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
public interface StatisticAppDao extends DefaultMapper<StatisticApp> {
	/**
	 * 查找设备在某天的状态统计数据
	 * @param tableHash
	 * @param devSn
	 * @param appPackageName 包名
	 * @param collectDate
	 * @return
	 */
	StatisticApp findStatisticApp(@Param("tableHash")int tableHash,
																@Param("oid")String oid,
																@Param("devSn")String devSn,
																@Param("appPackageName")String appPackageName,
																@Param("appVersion") String appVersion,
																@Param("collectDate")String collectDate);

	/**
	 * 查找设备应用信息
	 * @param tableHash
	 * @param devSn
	 * @return
	 */
	List<StatisticApp> findAllStatisticApp(@Param("tableHash")int tableHash,
											   @Param("oid")String oid,
											   @Param("devSn")String devSn,
										   @Param("collectDate")String collectDate);

	/**
	 * 查找设备应用最后一天的状态统计数据
	 * @param tableHash
	 * @param devSn
	 * @param appPackageName 包名
	 * @return
	 */
	StatisticApp findStatisticAppByPackageName(@Param("tableHash")int tableHash,
																@Param("oid")String oid,
																@Param("devSn")String devSn,
																@Param("appPackageName")String appPackageName);

	/**
	 * 保存终端状态值统计对象
	 * @param tableHash
	 * @param statisticApp
	 */
	void saveStatisticApp(@Param("tableHash")int tableHash,
												@Param("statisticApp") StatisticApp statisticApp);

	void batchInsertStatisticApp(@Param("tableHash") int tableHash,
								 @Param("list") List<StatisticApp> list);

	void batchUpdateStatisticApp(@Param("tableHash") int tableHash,
								 @Param("list") List<StatisticApp> list);

	/**
	 * 更新终端状态值统计对象
	 * @param tableHash
	 * @param statisticApp
	 */
	void updateStatisticApp(@Param("tableHash")int tableHash,
													@Param("statisticApp") StatisticApp statisticApp);


	/**
	 * 提供给预警使用，查询设备蜂窝流量
	 * @param tableHash
	 * @param oid
	 * @param devSn
	 * @param collectDate
	 * @return
	 */
	Long summaryStatisticApp(@Param("tableHash")int tableHash,
													 @Param("oid")String oid,
													 @Param("devSn")String devSn,
													 @Param("collectDate")String collectDate);

	/**
	 * 查询设备流量带上wifi
	 * @param tableHash
	 * @param oid
	 * @param devSn
	 * @param collectDate
	 * @return
	 */
	Long summaryStatisticAppTraffic(@Param("tableHash")int tableHash,
													 @Param("oid")String oid,
													 @Param("devSn")String devSn,
													 @Param("collectDate")String collectDate);

	List<TrafficTrendVo> selectAppTrafficTrend(@Param("tableHash")int tableHash,
																						 @Param("oid")String oid,
																						 @Param("orgId")Long orgId,
																						 @Param("devSn")String devSn,
																						 @Param("appPackageNames")List<String> appPackageNames,
																						 @Param("beginDate")String beginDate,
																						 @Param("endDate")String endDate);

	List<TrafficTrendVo> summaryTrafficTrend(@Param("tableHash")int tableHash,
																						 @Param("oid")String oid,
																						 @Param("orgId")Long orgId,
																						 @Param("devSn")String devSn,
																						 @Param("beginDate")String beginDate,
																						 @Param("endDate")String endDate);

	DeviceAppDataVo queryTrafficTrend(@Param("tableHash")int tableHash,
																		@Param("oid")String oid,
																		@Param("orgId")Long orgId,
																		@Param("devSn")String devSn,
																		@Param("endDate")String endDate);

	void deleteByDay(@Param("tableHash")int tableHash,
									 @Param("collectionDateList")List<String> collectionDateList);

	void createPartition(@Param("tableHash")int tableHash,@Param("partitionName") String partitionName, @Param("values") String values);


	void deletePartition(@Param("tableHash")int tableHash,@Param("partitionName") String partitionName);

	List<String> getAllPartition(@Param("tableHash")int tableHash,String dbName);

}




