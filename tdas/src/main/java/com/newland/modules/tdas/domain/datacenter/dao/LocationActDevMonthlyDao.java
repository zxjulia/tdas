package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.LocationActDevMonthly;
import com.newland.modules.tdas.domain.datacenter.model.OperatorActDevMonthly;
import com.newland.modules.tdas.domain.datacenter.vo.OidActiveDevStatVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * LocationActDevMonthlyDao 类描述
 *
 * @author linbin
 * @date 2026/5/12 10:05
 * @since 1.0
 */
@Repository
public interface LocationActDevMonthlyDao {

    int insert(LocationActDevMonthly record);

    Integer selectSdkActiveDevCountByMonth(@Param("month") String month,
                                           @Param("locationProvider") String locationProvider);

    /**
     * 查询某个月所有运营商的活跃终端数统计
     * @param month 统计月份
     * @return 各运营商活跃终端统计
     */
    List<OperatorActDevMonthly> selectAllOidActiveDevStatsByMonth(@Param("month") String month);


    int findPartition(@Param("partition") String partition);

    void dropOldPartition(@Param("partition") String partition);


    void createPartition(@Param("month") String month);


}
