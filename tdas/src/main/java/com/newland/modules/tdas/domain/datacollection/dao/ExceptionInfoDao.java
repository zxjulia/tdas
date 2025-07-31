package com.newland.modules.tdas.domain.datacollection.dao;

import com.newland.modules.tdas.domain.datacollection.model.ExceptionInfo;
import com.newland.modules.tdas.properties.ExceptionWarn;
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
public interface ExceptionInfoDao extends DefaultMapper<ExceptionInfo> {

    ExceptionInfo selectByDevSn(String oid,String devSn,String moduleCode,Long collectMonth);

    List<ExceptionInfoVo> findExceptionList(ExceptionInfoDto exceptionInfoDto);
}




