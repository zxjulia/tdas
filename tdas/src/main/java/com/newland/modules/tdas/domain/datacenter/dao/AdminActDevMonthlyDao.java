package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.AdminActDevMonthly;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * AdminActDevMonthlyDao 类描述
 *
 * @author linbin
 * @date 2026/5/12 14:52
 * @since 1.0
 */
@Repository
public interface AdminActDevMonthlyDao {

    /**
     * 插入单条数据
     */
    int insert(AdminActDevMonthly record);

    /**
     * 批量插入数据
     */
    int batchInsert(@Param("list") List<AdminActDevMonthly> list);
}
