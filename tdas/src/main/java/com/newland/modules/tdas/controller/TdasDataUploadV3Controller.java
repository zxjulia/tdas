package com.newland.modules.tdas.controller;

import com.newland.modules.managementapi.domain.device.model.DevKeyVO;
import com.newland.modules.managementapi.domain.device.service.DeviceApiService;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.PreviousResult;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBV3Service;
import com.newland.modules.tdas.exception.PreviousTdasRuntimeException;
import com.newland.modules.tdas.feign.terminal.RemoteTdasV3VerifyApiService;
import com.newland.modules.tdas.utils.AESEncrypt;
import com.newland.modules.tdas.utils.MacUtils;
import com.newland.modules.tomspospapi.domain.operator.dto.TdasV3VerifyDto;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.StringUtils;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.fty.web.base.encryption.rsa.RSAUtils;
import org.fty.web.base.util.ISOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.PublicKey;
import java.util.Optional;

/**
 * Accept the data which is send from terminal
 *
 * @ignore
 */
@RestController
@RequestMapping(path = "/v3")
//@EventLogConfig(tags = {EventLogTagEnum.terminalPospTag}, sourceEnum = SourceEnum.TERMINAL_POSP, platCodeEnum = PlatCodeEnum.TOMS, bodyCollection = true)
public class TdasDataUploadV3Controller {

    private static Logger log = LoggerFactory.getLogger(TdasDataUploadV3Controller.class);


    @Autowired
    @Qualifier("localDBV3Service")
    private LocalDBV3Service localDBV3Service;

    @Autowired
    private DeviceApiService deviceApiService;

    @Value("${device.fixKey}")
    private String terminalSwitchKey;

    @Autowired
    private DistributedLockHandler distributedLockHandler;

    //分布式锁
    public static final String DISTRIBUTED_LOCK_HEAD_V3 = "TDAS-TRANS-V3";

    @Autowired
    private RemoteTdasV3VerifyApiService remoteTdasV3VerifyApiService;

    /**
     * Receive big data and upload
     * 接收大数据上送
     *
     * @param oid
     * @param sn
     * @param data zip file and encode to base64
     * @return
     */
    @RequestMapping(path = "/data/oid/{oid}/device/{sn}/recoder", method = RequestMethod.POST)
    public PreviousResult recodeDataUpload(HttpServletRequest request, @PathVariable(name = "oid") String oid,
                                           @PathVariable(name = "sn") String sn,
                                           @RequestParam(name = "DSN", required = false) String DSN,
                                           @RequestParam(name = "data") String data) throws UnsupportedEncodingException {


        String timestamp = request.getHeader("X-TDAS-TIME");
        String signature = request.getHeader("X-TDAS-AUTH");
        String authalg = request.getHeader(Const.header.authalg);
        String clientSubjectDn = Optional.ofNullable(request.getHeader(Const.header.clientSubjectDn)).orElse("");
        String clientCert = Optional.ofNullable(request.getHeader(Const.header.clientCert)).orElse("");
        data = URLDecoder.decode(data, "utf-8");
        Boolean lock = distributedLockHandler.tryLock(DISTRIBUTED_LOCK_HEAD_V3 + oid+sn, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
        if(!lock){
            if(log.isDebugEnabled()) {
                log.debug("Operator[{}] device[{}] has sync data.",oid,sn);
            }
            return PreviousResult.OK();
        }
        try {
            if (!checkAuth(timestamp, oid, sn, DSN, data, signature, authalg, clientSubjectDn,clientCert)) {
                log.error("Signature is wrong.");
                throw new PreviousTdasRuntimeException(Const.PreviousCode.SIGN_ERROR, "Signature is wrong");
            }
            String content = Const.readContentFromZip.apply(data);
            if (StringUtils.isBlank(content)) {
                return PreviousResult.OK();
            }
            if(log.isDebugEnabled()) {
                log.debug("content:{}", content);
            }

            localDBV3Service.saveRecordAndNotify(oid, sn, content, Const.TdasVersion.V2,data);
            return PreviousResult.OK();
        }finally {
            distributedLockHandler.freeLock(DISTRIBUTED_LOCK_HEAD_V3 + oid+sn);
        }


    }

    private boolean checkAuth(String timestamp, String oid, String sn, String DSN, String data, String authCode, String authalg,String clientSubjectDn,String clientCert) {
        TdasV3VerifyDto tdasV3VerifyDto = new TdasV3VerifyDto();
        tdasV3VerifyDto.setTimestamp(timestamp);
        tdasV3VerifyDto.setDSN(DSN);
        tdasV3VerifyDto.setData(data);
        tdasV3VerifyDto.setAuthCode(authCode);
        tdasV3VerifyDto.setAuthalg(authalg);
        tdasV3VerifyDto.setClientSubjectDn(clientSubjectDn);
        tdasV3VerifyDto.setClientCert(clientCert);
        return remoteTdasV3VerifyApiService.verifyTerminal(oid, sn, tdasV3VerifyDto);
//        long ONE_DAY = 24 * 60 * 60 * 1000;
//        StringBuilder sb = new StringBuilder();
//        if(StringUtils.isNotBlank(DSN)){
//            sb.append("DSN=").append(DSN).append("&");
//        }
//        sb.append("data=").append(data);
//        sb.append("&oid=").append(oid)
//                .append("&sn=").append(sn)
//                .append("&timestamp=").append(timestamp);
//        boolean pass = false;
//        long time = Long.parseLong(timestamp);
//        DevKeyVO devKeyVO = null;
//        try {
//            devKeyVO = deviceApiService.publicKeyOfDevice(sn);
//        } catch (Exception e) {
//            log.error("Fail to fetch pub-key of terminal");
//            throw new PreviousTdasRuntimeException(Const.PreviousCode.SIGN_ERROR,
//                    NestedExceptionUtils.buildMessage("Fail to fetch pub-key of terminal ", e));
//        }
//        if (devKeyVO == null || StringUtils.isBlank(devKeyVO.getKey())) {
//            log.error("pub-key of terminal is blank");
//            throw new PreviousTdasRuntimeException(Const.PreviousCode.SIGN_ERROR,
//                    "pub-key of terminal is blank");
//        }
//
///*        if((System.currentTimeMillis() - time) > ONE_DAY){
//            logger.error(">>DATA IS EXPIRE ONE DAY<<");
//            return false;
//        }*/
//        //logger.info("sign data is [{}]", sb.toString());
//        try {
//            if (Const.SignType.AES.equals(authalg) || (StringUtils.isBlank(authalg) && authCode.length() == 8)) {
//                byte[] key = AESEncrypt.decrypt(Base64.decodeBase64(devKeyVO.getDevTransKey()), terminalSwitchKey);
//                String keyStr = new String(key);
//                keyStr = keyStr.substring(4);
//                String macData = MacUtils.genMac(sb.toString().getBytes(), Base64.decodeBase64(keyStr));
//
//                if(log.isDebugEnabled()) {
//                    log.debug("Data to sign:[{}]; Signature Value:[{}],value:[{}]", sb.toString(), authCode, macData);
//                }
//                if (authCode.equals(macData)) {
//                    pass = true;
//                }
//            } else {
//                PublicKey publicKey = RSAUtils.loadPublicKey(devKeyVO.getKey());
//                pass = RSAUtils.verify(publicKey, RSAUtils.SIGNATURE_ALGORITHM_SHA1WITHRSA, sb.toString().getBytes(),
//                        ISOUtils.hex2byte(authCode.toUpperCase()));
//            }
//        } catch (Exception e) {
//            log.error("Check signature is failed");
//            throw new PreviousTdasRuntimeException(Const.PreviousCode.SIGN_ERROR,
//                    NestedExceptionUtils.buildMessage("Check signature is failed", e));
//        }
//        if (!pass && log.isDebugEnabled()) {
//            log.debug("To be signed: {}", sb.toString());
//        }
//        return pass;
    }
}
