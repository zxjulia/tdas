package com.newland.modules.tdas.domain.datacollection.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.newland.modules.tdas.domain.datacollection.dao.BatteryInfoDao;
import com.newland.modules.tdas.domain.datacollection.dao.ExceptionInfoDao;
import com.newland.modules.tdas.domain.datacollection.model.BatteryInfo;
import com.newland.modules.tdas.domain.datacollection.model.ExceptionInfo;
import com.newland.modules.tdas.domain.datacollection.service.BatteryInfoService;
import com.newland.modules.tdas.domain.datacollection.service.ExceptionInfoService;
import com.newland.modules.tdasapi.dto.BatteryInfoDto;
import com.newland.modules.tdasapi.dto.ExceptionInfoDto;
import com.newland.modules.tdasapi.entity.BatteryInfoVo;
import com.newland.modules.tdasapi.entity.ExceptionInfoVo;
import lombok.extern.slf4j.Slf4j;
import org.fty.web.base.dao.Pageable;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author ：zengxx
 * @date ：Created in 2021/11/30 19:10
 * @description：device status service
 * @modified By：
 * @version: $
 */
@Service
@Slf4j
public class ExceptionInfoServiceImpl implements ExceptionInfoService {
    @Autowired
    private ExceptionInfoDao exceptionInfoDao;



    @Override
    public PageInfo<ExceptionInfoVo> findExceptionInfoList(Pageable pageable, ExceptionInfoDto exceptionInfoDto) {
        return PageHelper.startPage(pageable.getPageNo(), pageable.getPageSize()).doSelectPageInfo(
                () -> exceptionInfoDao.findExceptionList(exceptionInfoDto)
        );
    }

}
