package com.newland.modules.tdas.domain.chart.dao;

import com.newland.modules.tdas.domain.chart.model.ChartMode;
import com.newland.modules.tdas.domain.chart.model.ChartUser;
import com.newland.modules.tdasapi.entity.ChartModeVo;
import feign.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 通用 Mapper 代码生成器
 *
 * @author mapper-generator
 */
@Repository
public interface ChartModeDao extends DefaultMapper<ChartMode> {

    /**
     * 根据菜单查询图形模型列表
     *
     * @param operatorId
     * @param menuCode
     * @return
     */
    List<ChartModeVo> findByMenuCode(Long operatorId, String menuCode);


    /**
     * 查询图形模型列表
     *
     * @param operatorId
     * @return
     */
    List<ChartMode> findByOperatorId(Long operatorId);

    /**
     * 查询用户看板图形模型列表
     *
     * @param operatorId 运营商id
     * @param userId     用户id
     * @return
     */
    List<ChartModeVo> findDashBoardChart(Long operatorId, Long userId);

    /**
     * @param chartModeIdList
     */
    void batchDelete(List<Long> chartModeIdList);

    /**
     * 批量删除数据
     * @param deleteList
     */
    void deleteBatch(List<ChartMode> deleteList);

    /**
     * 批量新增数据
     * @param list
     */
    void saveBatch(List<ChartMode> list);

    /**
     * 批量更新数据
     * @param updateList
     */
    void updateBatch(@Param("updateList") List<ChartMode> updateList);
}




