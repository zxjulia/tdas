package com.newland.modules.tdasapi.entity;

import lombok.Data;

@Data
public class ExceptionInfoVo {

    private String oid;

    private String deviceModel;

    private String devSn;

    private String moduleCode;

    private Integer exceptionCode;

    private Long collectMonth;

    private Long creTime;

    private Long updTime;


}