package com.newland.modules.tdas.properties;

import lombok.Data;

import java.util.List;

@Data
public class ExceptionWarn {
    public String moduleCode;
    public List<String> exceptionCode;
}
