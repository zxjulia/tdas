package com.newland.modules.tdas.exception;

import com.fasterxml.jackson.core.type.TypeReference;
import feign.FeignException;
import feign.Response;
import feign.Util;
import feign.codec.ErrorDecoder;
import org.apache.commons.lang3.StringUtils;
import org.fty.web.base.exception.ErrorMessageResponseEntity;
import org.fty.web.base.exception.RemoteException;
import org.fty.web.base.util.JacksonUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

/**
 * @author
 */
@Configuration
public class BizExceptionFeignErrorDecoder implements ErrorDecoder {
    private static final Logger logger = LoggerFactory.getLogger(BizExceptionFeignErrorDecoder.class);

    @Override
    public Exception decode(String methodKey, Response response) {
        logger.error("Fegin error decode, status: {}, {}", response.status(), methodKey);
        String s = null;

        try {

            s = Util.toString(response.body().asReader());
        } catch (Exception e) {
            logger.debug("Fail while transfer error information of feign：", e);
            s = e.getMessage();
        }
        if(StringUtils.isNotBlank(s)){
            ErrorMessageResponseEntity errorEntity = JacksonUtil.str2Obj(s, new TypeReference<ErrorMessageResponseEntity>() {});
            if(errorEntity == null){
                return new RemoteException(ResultStatus.SYSTEM_ERROR.getCode(), s);
            }else{
                return new RemoteException(errorEntity.getCode(), errorEntity.getMessage());
            }

        }
        return FeignException.errorStatus(methodKey, response);
    }
}
