package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.ApiLocationStatsDaily;
import com.newland.modules.tdas.domain.datacenter.vo.ApiLocationStatsMonthlyVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * ApiLocationStatsDailyDao 类描述
 *
 * @author linbin
 * @date 2026/5/12 16:18
 * @since 1.0
 */
@Repository
public interface ApiLocationStatsDailyDao {

    /**
     * 插入单条数据
     *
     * @param record 数据记录
     * @return 影响行数
     */
    int insert(ApiLocationStatsDaily record);

    /**
     * 导出指定月份的统计数据（含成功率）
     *
     * @param statisticMonth 统计月份，格式：202501
     * @return 导出数据列表
     */
    List<ApiLocationStatsMonthlyVO> exportByMonth(@Param("statisticMonth") String statisticMonth);
}
