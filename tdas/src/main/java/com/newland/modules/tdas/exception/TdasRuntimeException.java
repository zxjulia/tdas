package com.newland.modules.tdas.exception;

import com.newland.modules.tdas.utils.ContextAware;
import org.fty.web.base.exception.base.CommonRuntimeException;
import org.fty.web.base.exception.base.Paramsable;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

import java.text.MessageFormat;

public class TdasRuntimeException extends CommonRuntimeException implements Paramsable {

    private ResultStatus resultStatus;
    private String msg = null;
    private Object[] params;

    public TdasRuntimeException(){
        this(ResultStatus.SYSTEM_ERROR);
    }

    //用标准错误码和默认错误消息
    public TdasRuntimeException(ResultStatus resultStatus){
        super(resultStatus.getCode(), resultStatus.getMessage());
        this.msg = resultStatus.getMessage();
        this.resultStatus = resultStatus;
    }

    //标准错误码，并提供定制的错误消息
    public TdasRuntimeException(ResultStatus resultStatus, Object[] params){
        this(resultStatus);
        this.params = params;
        MessageSource messageSource = (MessageSource) ContextAware.getBean("messageSource");

        try {
            this.msg = messageSource.getMessage("err." + getCode(), params, LocaleContextHolder.getLocale());
        }catch (Exception e){}

        if (null == this.msg){
            MessageFormat messageFormat = new MessageFormat(resultStatus.getMessage());
            if (messageFormat != null) {
                synchronized (messageFormat) {
                    this.msg = messageFormat.format(params);
                }
            }
        }

        if (null == this.msg){
            this.msg = resultStatus.getMessage();
        }

        this.resultStatus = resultStatus;
    }

    @Override
    public String getCode(){
        return this.resultStatus.getCode();
    }
    public String getMsg(){
        return this.msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public ResultStatus getStatus(){
        return this.resultStatus;
    }

    @Override
    public Object[] getParams() {
        return this.params;
    }
}
