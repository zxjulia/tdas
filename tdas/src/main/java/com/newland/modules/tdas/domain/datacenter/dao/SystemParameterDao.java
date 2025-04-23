package com.newland.modules.tdas.domain.datacenter.dao;

import com.newland.modules.tdas.domain.datacenter.model.SystemParameter;
import org.apache.ibatis.annotations.Param;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SystemParameterDao extends DefaultMapper<SystemParameter> {
    List<SystemParameter> queryList(@Param("tableHash") int tableHash, @Param("devSn") String devSn, @Param("oid") String oid);

    void updateSystemParameter(@Param("tableHash") int tableHash, @Param("dbSystemParameter") SystemParameter dbSystemParameter);

    void saveSystemParameter(@Param("tableHash") int tableHash, @Param("systemParameter") SystemParameter systemParameter);

    void deleteSystemParameter(@Param("tableHash") int tableHash, @Param("systemParameterId") Long systemParameterId);
}
