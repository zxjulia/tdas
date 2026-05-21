package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.OperatorLocationStatsMonth;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * OperatorLocationStatsMonthDao 类描述
 *
 * @author Administrator
 * @date 2026/5/12 17:03
 * @since 1.0
 */
@Repository
public interface OperatorLocationStatsMonthDao {

    int batchInsert(@Param("list") List<OperatorLocationStatsMonth> list);
}
