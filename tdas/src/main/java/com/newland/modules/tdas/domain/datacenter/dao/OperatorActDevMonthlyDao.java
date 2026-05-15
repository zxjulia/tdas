package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.OperatorActDevMonthly;
import com.newland.modules.tdas.domain.datacenter.vo.MonthlyOperatorActiveDevVO;
import com.newland.modules.tdas.domain.datacenter.vo.OperatorModelActiveDevVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * OperatorActDevMonthly 类描述
 *
 * @author Administrator
 * @date 2026/5/12 11:39
 * @since 1.0
 */
@Repository
public interface OperatorActDevMonthlyDao {
    /**
     * 插入数据
     */
    int insert(OperatorActDevMonthly record);

    /**
     * 批量插入
     */
    int batchInsert(List<OperatorActDevMonthly> records);

    /**
     * 按月查询某个运营商的活跃终端数
     * @param statisticMonth 统计月份
     * @param oid 运营商
     * @return 活跃终端总数
     */
    Long selectTotalDevicesCountByMonthAndOid(@Param("statisticMonth") Long statisticMonth,
                                              @Param("oid") String oid);

    /**
     * 按月查询指定运营商的各设备型号活跃终端数
     * @param statisticMonth 统计月份
     * @param oid 运营商
     * @return 该运营商各型号的活跃终端统计
     */
    List<OperatorModelActiveDevVO> selectOperatorModelStatsByMonthAndOid(@Param("statisticMonth") Long statisticMonth,
                                                                         @Param("oid") String oid);


    /**
     * 查询某一年、某个运营商的每个月的活跃终端数（折线图数据）
     * @param oid 运营商
     * @param startMonth 开始月份，格式：202501
     * @param endMonth 结束月份，格式：202512
     * @return 每月活跃终端数列表
     */
    List<MonthlyOperatorActiveDevVO> selectMonthlyActiveDevsByOidAndYear(
            @Param("oid") String oid,
            @Param("startMonth") Long startMonth,
            @Param("endMonth") Long endMonth);
}
