package com.newland.modules.tdas.domain.datacollection;

import com.newland.modules.tdas.common.Const;

public class PreviousResult {
    /**
     * 返回编码
     */
    private String retCode;
    /**
     * 错误信息
     */
    private String retMsg;
    /**
     * 返回包体
     */
    private Object body;

    public String getRetCode() {
        return retCode;
    }

    public void setRetCode(String retCode) {
        this.retCode = retCode;
    }

    public String getRetMsg() {
        return retMsg;
    }

    public void setRetMsg(String retMsg) {
        this.retMsg = retMsg;
    }

    public Object getBody() {
        return body;
    }

    public void setBody(Object body) {
        this.body = body;
    }

    public static PreviousResult OK(){
        PreviousResult previousResult = new PreviousResult();
        previousResult.setRetCode(Const.PreviousCode.SUCC);
        return previousResult;
    }
}
