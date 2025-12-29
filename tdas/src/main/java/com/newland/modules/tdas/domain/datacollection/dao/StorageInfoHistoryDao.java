package com.newland.modules.tdas.domain.datacollection.dao;

import com.newland.modules.tdas.domain.datacollection.model.ExceptionInfo;
import com.newland.modules.tdas.domain.datacollection.model.StorageInfoHistory;
import com.newland.modules.tdasapi.dto.ExceptionInfoDto;
import com.newland.modules.tdasapi.entity.ExceptionInfoVo;
import org.fty.web.base.dao.DefaultMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
* 通用 Mapper 代码生成器
*
* @author mapper-generator
*/
@Repository
public interface StorageInfoHistoryDao extends DefaultMapper<StorageInfoHistory> {

    StorageInfoHistory selectByDevSn(String oid, String devSn);
}




