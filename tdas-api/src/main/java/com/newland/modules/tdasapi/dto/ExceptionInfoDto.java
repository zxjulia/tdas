package com.newland.modules.tdasapi.dto;

import lombok.Data;

import java.util.List;

/**
 * @author ：zengxx
 * @date ：Created in 2023/1/4 15:22
 * @description：Device information
 * @modified By：
 * @version: $
 */
@Data
public class ExceptionInfoDto {

    private String devSn;

    private List<String> oids;

    private String deviceModel;

    private String moduleCode;

    private String exceptionCode;

    private String collectMonth;

}
