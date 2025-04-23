package com.newland.modules.tdas.domain.datacollection.service;

import com.github.pagehelper.PageInfo;
import com.newland.modules.tdas.domain.datacollection.model.ExceptionInfo;
import com.newland.modules.tdasapi.dto.BatteryInfoDto;
import com.newland.modules.tdasapi.dto.ExceptionInfoDto;
import com.newland.modules.tdasapi.entity.BatteryInfoVo;
import com.newland.modules.tdasapi.entity.ExceptionInfoVo;
import org.fty.web.base.dao.Pageable;

public interface ExceptionInfoService {

	/**
	 * query devices exception information
	 * 查询异常列表信息
	 * @return
	 */
	PageInfo<ExceptionInfoVo> findExceptionInfoList(Pageable pageable, ExceptionInfoDto exceptionInfoDto);

}
