package com.newland.modules.tdas.exception;

import org.fty.web.base.exception.base.CommonRuntimeException;
import org.fty.web.base.exception.base.Paramsable;

/**
 * Toms旧协议异常
 */
public class PreviousTdasRuntimeException extends CommonRuntimeException implements Paramsable {

    private Object[] params;


    //标准错误码，并提供定制的错误消息
    public PreviousTdasRuntimeException(String code, String msg){
        super(code, msg);
    }


    @Override
    public Object[] getParams() {
        return this.params;
    }
}
