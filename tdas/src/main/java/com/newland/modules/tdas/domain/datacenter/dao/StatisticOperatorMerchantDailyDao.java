package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.StatisticOperatorMerchantDaily;
import com.newland.modules.tdasapi.dto.OperatorModelTrendDto;
import com.newland.modules.tdasapi.entity.OperatorMerchantTrendDayVo;
import com.newland.modules.tdasapi.entity.OperatorMerchantVo;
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
public interface StatisticOperatorMerchantDailyDao extends DefaultMapper<StatisticOperatorMerchantDaily> {

		/**
		 * 按统计日期批量插入运营商商户统计信息
		 * @param summaryDate
		 */
		void batchInsert(@Param("summaryDate")String summaryDate,@Param("tableHash") int tableHash);

		/**
		 * 根据日期查询所有数据
		 * @param summaryDate
		 * @return
		 */
		List<StatisticOperatorMerchantDaily> findBySummaryDate(@Param("summaryDate")String summaryDate);

		/**
		 * 根据日期查询所有数据
		 * @param summaryDate
		 * @return
		 */
		StatisticOperatorMerchantDaily findByCondition(@Param("summaryDate")String summaryDate,@Param("oid")String oid,@Param("orgId")Long orgId,@Param("resellerId")Long resellerId);

		/**
		 * 根据机构查询商户信息
		 * @param oid
		 * @param summaryDateList
		 * @return
		 */
		List<OperatorMerchantTrendDayVo> findByOperatorMerchantTrendDay(@Param("oid")String oid, @Param("orgIds")List<Long> orgIds, @Param("summaryDateList") List summaryDateList, @Param("operatorModelTrendDto") OperatorModelTrendDto operatorModelTrendDto);

		List<OperatorMerchantVo> summaryMerchantByOids(@Param("oids")List<String> oids,@Param("summaryDate")String summaryDate);
}




