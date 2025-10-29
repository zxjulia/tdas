package com.newland.modules.tdas.domain.datacenter.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.google.gson.Gson;
import com.newland.modules.estatequeryapi.domain.device.model.DeviceBindEntity;
import com.newland.modules.estatequeryapi.domain.operator.vo.DeviceOnlineCfgVo;
import com.newland.modules.tdas.domain.datacenter.dao.SystemParameterDao;
import com.newland.modules.tdas.domain.datacenter.model.SystemParameter;
import com.newland.modules.tdas.domain.datacenter.service.SystemParameterService;
import com.newland.modules.tdas.domain.datacollection.entity.DataObj;
import com.newland.modules.tdas.domain.datacollection.entity.DataObjUtil;
import com.newland.modules.tdas.domain.datacollection.entity.Item;
import com.newland.modules.tdasapi.entity.SystemParameterVo;
import lombok.extern.slf4j.Slf4j;
import org.fty.web.base.dao.DatabaseTableSplit;
import org.fty.web.base.util.JacksonUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.time.Instant;
import java.util.*;

@Slf4j
@Service
public class SystemParameterServiceImpl implements SystemParameterService {

    @Autowired
    private SystemParameterDao systemParameterDao;


    /**
     * 保存系统参数 (终端只上送指令下发的数据,而非全量系统参数)
     * @param sn
     * @param oid
     * @param deviceBindInfo
     */
    @Override
    public void saveSystemParameter(DataObj dataObj, String sn, String oid, DeviceBindEntity deviceBindInfo) {
        Item systemParameter = DataObjUtil.fetchDeviceItem(dataObj, "SYSTEM_PARAMETER");
        if(Objects.isNull(systemParameter)) {
            return;
        }
        log.debug("systemParameter:{}", new Gson().toJson(systemParameter));
        int dbNum = DatabaseTableSplit.getTableIndex(oid);
        List<SystemParameter> parameterList = systemParameterDao.queryList(dbNum, sn, oid);
        Map<String, SystemParameter> dbParamsMap = new HashMap<>();
        if (!CollectionUtils.isEmpty(parameterList)) {
            parameterList.forEach(parameter -> {
                dbParamsMap.put(parameter.getParamKey(), parameter);
            });
        }
        String parameterJson = systemParameter.getValue();
        Map<String, String> paramsMap = buildMapByJson(parameterJson);

        // paramsMap如果在存在db内更新value，不存在db内则保存数据
        paramsMap.forEach((key, value) ->{
            SystemParameter dbSystemParameter = dbParamsMap.get(key);
            if (dbSystemParameter != null ) {
                if (dbSystemParameter.getParamValue().equals(value)) {
                    dbSystemParameter.setParamValue(value).setUpdTime(Instant.now().getEpochSecond());
                    systemParameterDao.updateSystemParameter(dbNum, dbSystemParameter);
                }
            } else {
                SystemParameter parameter = new SystemParameter();
                parameter.setOid(oid).setOrgId(deviceBindInfo.getOrgId()).setDevSn(sn).setOperatorId(deviceBindInfo.getOperatorId())
                        .setParamKey(key).setParamValue(value).setCreTime(Instant.now().getEpochSecond());
                systemParameterDao.saveSystemParameter(dbNum, parameter);
            }
        });
    }

    private Map<String, String> buildMapByJson(String parameter) {
        Map<String, String> map = new HashMap<>();
        JsonNode jsonNode = JacksonUtil.str2JsonNode(parameter);
        Iterator<Map.Entry<String, JsonNode>> fieldsIterator = jsonNode.fields();
        while (fieldsIterator.hasNext()) {
            Map.Entry<String, JsonNode> field = fieldsIterator.next();
            String key = field.getKey();
            JsonNode value = field.getValue();
            map.put(key, value.asText());
        }
        return map;
    }

    @Override
    public PageInfo<SystemParameterVo> querySystemParameter(String oid, String devSn, Integer pageNo, Integer pageSize) {
        int dbNum = DatabaseTableSplit.getTableIndex(oid);
        PageInfo<SystemParameterVo> pageInfo = PageHelper.startPage(pageNo, pageSize).doSelectPageInfo(
                () -> {
                    List<SystemParameter> parameterList = systemParameterDao.queryList(dbNum, devSn, oid);
                    List<SystemParameterVo> systemParameterVoList = new ArrayList<>();
                    for(SystemParameter parameter : parameterList) {
                        SystemParameterVo parameterVo = new SystemParameterVo();
                        BeanUtils.copyProperties(parameter, parameterVo);
                        systemParameterVoList.add(parameterVo);
                    }
                }
        );
        /*List<SystemParameter> parameterList = systemParameterDao.queryList(dbNum, devSn, oid);
        List<SystemParameterVo> systemParameterVoList = new ArrayList<>();

        for(SystemParameter parameter : parameterList) {
            SystemParameterVo parameterVo = new SystemParameterVo();
            BeanUtils.copyProperties(parameter, parameterVo);
            systemParameterVoList.add(parameterVo);
        }*/
        return pageInfo;
    }
}
