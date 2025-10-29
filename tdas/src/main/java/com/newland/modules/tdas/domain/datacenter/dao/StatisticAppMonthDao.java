package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.StatisticAppMonth;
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
public interface StatisticAppMonthDao extends DefaultMapper<StatisticAppMonth> {
    void batchInsert(@Param("summaryDate")String summaryDate, @Param("summaryMonth")String summaryMonth, @Param("tableHash") int tableHash);

    void batchUpdate(@Param("summaryDate")String summaryDate,@Param("summaryMonth")String summaryMonth,@Param("tableHash") int tableHash);

    void deleteByMonth(@Param("summaryMonth")String summaryMonth);

    void createPartition(@Param("partitionName") String partitionName, @Param("values") Long values);


    void deletePartition(@Param("partitionName") String partitionName);
    List<String> getAllPartition(@Param("dbName") String dbName);

}




