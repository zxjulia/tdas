package com.newland.modules.tdas.controller;

import com.newland.modules.tdas.common.Const;
import com.newland.modules.tdas.domain.datacollection.dto.DataCollectionDto;
import com.newland.modules.tdas.domain.datacollection.service.LocalDBV3Service;
import org.apache.commons.lang.StringUtils;
import org.fty.web.base.distributed.DistributedLockHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;

/**
 * Device data collection
 */
@RestController
@RequestMapping(path = "/v4")
//@EventLogConfig(tags = {EventLogTagEnum.terminalPospTag},sourceEnum = SourceEnum.TERMINAL_POSP,platCodeEnum= PlatCodeEnum.TOMS,bodyCollection = true)
public class TdasDataUploadV4Controller {

    private static Logger log = LoggerFactory.getLogger(TdasDataUploadV4Controller.class);


    @Autowired
    @Qualifier("localDBV3Service")
    private LocalDBV3Service localDBV3Service;

    @Autowired
    private DistributedLockHandler distributedLockHandler;

    //分布式锁
    public static final String DISTRIBUTED_LOCK_HEAD_V4 = "TDAS-TRANS-V4";
    

    /**
     * Device data collection
     *
     * @param oid
     * @param devSn
     * @param dto |Zip file and encode to base64
     * @return
     */
    @RequestMapping(path = "manufacturer/{manufacturerCode}/oid/{oid}/device/{devSn}/record/data", method = RequestMethod.POST)
    public void recodeDataUpload(HttpServletRequest request,
                                 @PathVariable(name = "manufacturerCode") String manufacturerCode,
                                 @PathVariable(name = "oid") String oid,
                                 @PathVariable(name = "devSn") String devSn,
                                 @RequestBody DataCollectionDto dto) throws UnsupportedEncodingException {
        Boolean lock = distributedLockHandler.tryLock(DISTRIBUTED_LOCK_HEAD_V4 + oid+devSn, Const.DISTRIBUTED_WAIT_TIME, Const.DISTRIBUTED_LOCK_TIME);
        if(!lock){
            log.debug("Operator[{}] device[{}] has sync data.",oid,devSn);
            return;
        }
        try {
            String content = Const.readContentFromZip.apply(dto.getData());
            log.debug("content:{}", content);
            if (StringUtils.isNotBlank(content)) {
                localDBV3Service.saveRecordAndNotify(oid, devSn, content, Const.TdasVersion.V2,dto.getData());
            }
        }finally {
            distributedLockHandler.freeLock(DISTRIBUTED_LOCK_HEAD_V4 + oid+devSn);
        }

    }



}
