package com.newland.modules.tdas.exception;

import com.newland.modules.tdas.utils.ContextAware;
import org.fty.web.base.exception.base.CommonException;
import org.fty.web.base.exception.base.Paramsable;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

import java.text.MessageFormat;

/**
 * 业务异常（非运行时）
 */
public class TdasException extends CommonException implements Paramsable {

    private ResultStatus resultStatus;
    private String msg = null;
    private Object[] params;

    public TdasException(){
        this(ResultStatus.SYSTEM_ERROR);
    }

    //用标准错误码和默认错误消息
    public TdasException(ResultStatus resultStatus){
        super(resultStatus.getMessage(), resultStatus.getMessage());
        this.msg = resultStatus.getMessage();
        this.resultStatus = resultStatus;
    }

    //标准错误码，并提供定制的错误消息, 走国际化
    public TdasException(ResultStatus resultStatus, Object[] params){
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
