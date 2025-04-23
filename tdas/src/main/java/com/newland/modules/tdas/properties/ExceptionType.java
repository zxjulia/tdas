package com.newland.modules.tdas.properties;

import lombok.Data;

@Data
public class ExceptionType {
    //异常类型
    private String code;
    //异常类型值
    private String value;


    public ExceptionType(){}

    public ExceptionType(String code,String value) {
        this.code = code;
        this.value = value;
    }
}
