//package com.newland.modules.tdas.interceptor;
//
//import com.newland.modules.managementapi.domain.device.model.DevKeyVO;
//import com.newland.modules.managementapi.domain.device.service.DeviceApiService;
//import com.newland.modules.tdas.common.Const;
//import com.newland.modules.tdas.exception.PreviousTdasRuntimeException;
//import com.newland.modules.tdas.exception.ResultStatus;
//import com.newland.modules.tdas.exception.TdasRuntimeException;
//import com.newland.modules.terminal.verify.ISercurity;
//import com.newland.modules.terminal.verify.entity.SercurityEntity;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang.StringUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.core.NestedExceptionUtils;
//import org.springframework.stereotype.Service;
//
//@Service("security")
//@Slf4j
//public class Security implements ISercurity {
//
//
//    @Value("${device.delta.seconds}")
//    private Integer deltaSeconds;
//
//    @Value("${device.fixKey}")
//    private String terminalSwitchKey;
//
//    @Autowired
//    private DeviceApiService deviceApiService;
//
//    @Override
//    public SercurityEntity setSercurity(String devSn) {
//        SercurityEntity sercurityEntity = new SercurityEntity();
//        sercurityEntity.setDelta(deltaSeconds);
//        sercurityEntity.setTerminalSwitchKey(terminalSwitchKey);
//        //签名校验
//        DevKeyVO devKeyVO = null;
//        try {
//            devKeyVO = deviceApiService.publicKeyOfDevice(devSn);
//        } catch (Exception e) {
//            log.error("Fail to fetch pub-key of terminal");
//            throw new TdasRuntimeException(ResultStatus.CHECK_MAC_FAIL);
//        }
//        if (devKeyVO == null || StringUtils.isBlank(devKeyVO.getKey())) {
//            log.error("pub-key of terminal is blank");
//            throw new TdasRuntimeException(ResultStatus.CHECK_MAC_FAIL);
//        }
//        sercurityEntity.setPubKey(devKeyVO.getKey());
//        sercurityEntity.setTransKey(devKeyVO.getDevTransKey());
//        return sercurityEntity;
//    }
//}
