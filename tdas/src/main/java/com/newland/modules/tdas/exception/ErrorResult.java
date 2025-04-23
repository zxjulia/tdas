package com.newland.modules.tdas.exception;

import org.fty.web.base.exception.ErrorMessageResponseEntity;

public class ErrorResult {

    private ErrorMessageResponseEntity errorEntity;

    private ErrorResult(TdasRuntimeException exception) {
        this.errorEntity = new ErrorMessageResponseEntity(exception.getCode(), exception.getMessage());
    }

    private ErrorResult(TdasException exception){
        this.errorEntity = new ErrorMessageResponseEntity(exception.getCode(), exception.getMessage());
    }

    private ErrorResult(String msg) {
        this.errorEntity = new ErrorMessageResponseEntity(ResultStatus.SYSTEM_ERROR.getCode(), msg);
    }

    private ErrorResult(String code, String msg){
        this.errorEntity = new ErrorMessageResponseEntity(code, msg);
    }


    public static ErrorMessageResponseEntity failure(TdasRuntimeException exception){
        return failure(exception.getCode(), exception.getMessage(), exception.getTraceId());
    }
    public static ErrorMessageResponseEntity failure(TdasException exception){
        return failure(exception.getCode(), exception.getMessage(), exception.getTraceId());
    }
    public static ErrorMessageResponseEntity failure(String msg){
        return failure(ResultStatus.SYSTEM_ERROR.getCode(), msg);
    }
    public static ErrorMessageResponseEntity failure(String code, String msg){
        return new ErrorMessageResponseEntity(code, msg);
    }
    public static ErrorMessageResponseEntity failure(String code, String msg, String traceId){
        return new ErrorMessageResponseEntity(code, msg, traceId);
    }


    public String getCode() {
        return this.errorEntity.getCode();
    }

    public String getMsg() {
        return this.errorEntity.getMessage();
    }

}
