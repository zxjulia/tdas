package com.newland.modules.tdas.exception;

import com.newland.modules.tdas.domain.datacollection.PreviousResult;
import org.fty.web.base.exception.AbstractExceptionHandler;
import org.fty.web.base.exception.ErrorMessageResponseEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Optional;

@RestControllerAdvice
public class MyExceptionHandler extends AbstractExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(MyExceptionHandler.class);

    @Autowired
    public void setMessageSource(MessageSource messageSource) {
        super.setMessageSource(messageSource);
    }

//    @ExceptionHandler(value = {RemoteException.class})
//    public ErrorMessageResponseEntity remoteExceptionHandler(HttpServletRequest request, HttpServletResponse response,
//                                                             RemoteException exception){
//        log.error("trace id:{}, URL:({}) {}, QUERY:{}", new Object[]{exception.getTraceId(), request.getMethod(), request.getRequestURI(), request.getQueryString()});
//        response.setStatus(HttpStatus.BAD_REQUEST.value());
//        return ErrorResult.failure(exception.getCode(), exception.getMessage());
//    }


    @ExceptionHandler(value = {TdasException.class})
    public ErrorMessageResponseEntity handlerTomsClientException(HttpServletRequest request, HttpServletResponse response,
                                                                 TdasException exception){


        log.error("traceId: " + exception.getTraceId(), exception);
        response.setStatus(
                Optional.ofNullable(exception.getStatus().getHttpStatus().value()).orElse(HttpStatus.BAD_REQUEST.value()));
        return ErrorResult.failure(exception);
    }

    @ExceptionHandler(value = {TdasRuntimeException.class})
    public ErrorMessageResponseEntity handlerTomsClientRuntimeException(HttpServletRequest request, HttpServletResponse response,
                                                                        TdasRuntimeException exception){
        log.error("traceId: " + exception.getTraceId(), exception);
        response.setStatus(
                Optional.ofNullable(exception.getStatus().getHttpStatus().value()).orElse(HttpStatus.BAD_REQUEST.value()));
        return ErrorResult.failure(exception);
    }

    /**
     * 专门处理旧协议的异常应答报文
     * @param request
     * @param response
     * @param exception
     * @return
     */
    @ExceptionHandler(value = {PreviousTdasRuntimeException.class})
    public PreviousResult handlerPreviousTomsClientException(HttpServletRequest request, HttpServletResponse response,
                                                             PreviousTdasRuntimeException exception){
        log.error("traceId: " + exception.getTraceId(), exception);
        //旧协议里，http status尽一切可能返回200
        response.setStatus(HttpStatus.OK.value());
        PreviousResult tdasResult = new PreviousResult();
        tdasResult.setRetCode(exception.getCode());
        tdasResult.setRetMsg(exception.getMessage());
        return tdasResult;
    }
}
