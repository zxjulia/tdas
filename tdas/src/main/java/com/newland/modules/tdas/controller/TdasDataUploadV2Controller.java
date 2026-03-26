package com.newland.modules.tdas.controller;

import com.newland.modules.managementapi.domain.device.model.DevKeyVO;
import com.newland.modules.managementapi.domain.device.service.DeviceApiService;
import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.PreviousResult;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBService;
import com.newland.modules.tdas.exception.PreviousTdasRuntimeException;
import org.apache.commons.lang.StringUtils;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.fty.web.base.encryption.rsa.RSAUtils;
import org.fty.web.base.exception.AppBizException;
import org.fty.web.base.util.ISOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.NestedExceptionUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.PublicKey;

/**
 * Accept the data which is send from terminal
 * @ignore
 */
@RestController
@RequestMapping(path = "/v2")
//@EventLogConfig(tags = {EventLogTagEnum.terminalPospTag},sourceEnum = SourceEnum.TERMINAL_POSP,platCodeEnum= PlatCodeEnum.TOMS,bodyCollection = true)
public class TdasDataUploadV2Controller {

    private static Logger log = LoggerFactory.getLogger(TdasDataUploadV2Controller.class);


    @Autowired @Qualifier("localDBService")
    private LocalDBService localDBService;

    @Autowired
    private DeviceApiService deviceApiService;

    @Autowired
    private DistributedLockHandler distributedLockHandler;

    //分布式锁
    public static final String DISTRIBUTED_LOCK_HEAD_V2 = "TDAS-TRANS-V2";

    /**
     * Receive big data and upload
     * 接收大数据上送
     * @param oid
     * @param sn
     * @param data zip file and encode to base64
     * @return
     */
    @RequestMapping(path = "/data/oid/{oid}/device/{sn}/recoder",method = RequestMethod.POST)
    public PreviousResult recodeDataUpload(HttpServletRequest request,@PathVariable(name = "oid") String oid,
                                           @PathVariable(name = "sn") String sn,
                                           @RequestParam(name = "data") String data) throws UnsupportedEncodingException, AppBizException {

        Boolean lock = distributedLockHandler.tryLock(DISTRIBUTED_LOCK_HEAD_V2 + oid+sn, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
        if(!lock){
            log.debug("Operator[{}] device[{}] has sync data.",oid,sn);
            return PreviousResult.OK();
        }
        try {
            String timestamp = request.getHeader("X-TDAS-TIME");
            String signature = request.getHeader("X-TDAS-AUTH");
            data = URLDecoder.decode(data,"utf-8");
            if(!checkAuth(timestamp, oid, sn, data, signature)){
                log.error("Signature is wrong.");
                throw new PreviousTdasRuntimeException(Const.PreviousCode.SIGN_ERROR, "Signature is wrong");
            }
            String content = Const.readContentFromZip.apply(data);
            if(StringUtils.isBlank(content)){
                return PreviousResult.OK();
            }
            log.debug("content:{}",content);

            localDBService.saveRecordAndNotify(oid, sn, content, Const.TdasVersion.V2,data);
            return PreviousResult.OK();
        }finally {
            distributedLockHandler.freeLock(DISTRIBUTED_LOCK_HEAD_V2 + oid+sn);
        }

    }

    private boolean checkAuth(String timestamp,String oid, String sn,String data, String authCode){
        long ONE_DAY = 24*60*60*1000;
        StringBuilder sb = new StringBuilder();
        sb.append("data=").append(data);
        sb.append("&oid=").append(oid)
                .append("&sn=").append(sn)
                .append("&timestamp=").append(timestamp);

        boolean pass = false;
        long time = Long.parseLong(timestamp);


        DevKeyVO devKeyVO = null;
        try {
            devKeyVO = deviceApiService.publicKeyOfDevice(sn);
        }catch (Exception e){
            log.error("Fail to fetch pub-key of terminal");
            throw new PreviousTdasRuntimeException(Const.PreviousCode.SIGN_ERROR,
                    NestedExceptionUtils.buildMessage("Fail to fetch pub-key of terminal ", e));
        }
        if (devKeyVO == null || StringUtils.isBlank(devKeyVO.getKey())) {
            log.error("pub-key of terminal is blank");
            throw new PreviousTdasRuntimeException(Const.PreviousCode.SIGN_ERROR,
                    "pub-key of terminal is blank");
        }

/*        if((System.currentTimeMillis() - time) > ONE_DAY){
            logger.error(">>DATA IS EXPIRE ONE DAY<<");
            return false;
        }*/
        //logger.info("sign data is [{}]", sb.toString());
        try {
            PublicKey publicKey = RSAUtils.loadPublicKey(devKeyVO.getKey());
            pass = RSAUtils.verify(publicKey, RSAUtils.SIGNATURE_ALGORITHM_SHA1WITHRSA, sb.toString().getBytes(),
                    ISOUtils.hex2byte(authCode.toUpperCase()));
        } catch (Exception e) {
            log.error("Check signature is failed");
            throw new PreviousTdasRuntimeException(Const.PreviousCode.SIGN_ERROR,
                    NestedExceptionUtils.buildMessage("Check signature is failed", e));
        }
        if(!pass){
            log.info("To be signed: {}", sb.toString());
        }
        return pass;
    }
}
