package com.newland.modules.tdas.config;

import lombok.Getter;

/**
 * 语言
 * @author mulin
 * @date 2020/8/5  9:44
 */
@Getter
public enum I18nEnum {
    /**
     * 简体中文
     */
    ZH_CN("zh-CN"),

    PT_BR("pt-BR"),
    FR_FR("fr-FR"),
    /**
     * 英文
     */
    EN_US("en-US"),
    JA_PT("ja-JP");


    private String locale;

    I18nEnum(String locale) {
        this.locale = locale;
    }
}
