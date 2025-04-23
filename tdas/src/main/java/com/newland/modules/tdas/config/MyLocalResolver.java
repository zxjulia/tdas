package com.newland.modules.tdas.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.LocaleResolver;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Locale;

/**
 * @author zengyw
 * @date 2021/8/4  14:09
 */
@Slf4j
public class MyLocalResolver implements LocaleResolver {

    /**
     * 国际化请求头名称
     */
    private final String LANGUAGE = "lang";

    @Override
    public Locale resolveLocale(HttpServletRequest request) {
        String headerLang = request.getHeader(LANGUAGE);
        if (I18nEnum.ZH_CN.getLocale().equals(headerLang)) {
            return Locale.SIMPLIFIED_CHINESE;
        } else if (I18nEnum.EN_US.getLocale().equals(headerLang)) {
            return Locale.US;
        } else if (I18nEnum.PT_BR.getLocale().equals(headerLang)) {
            Locale PT_BR = new Locale("pt", "BR");
            return PT_BR;
        }else if (I18nEnum.JA_PT.getLocale().equals(headerLang)) {
            return Locale.JAPAN;
        }else if (I18nEnum.FR_FR.getLocale().equals(headerLang)) {
            return Locale.FRANCE;
        }else {
            return Locale.US;
        }
    }

    @Override
    public void setLocale(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Locale locale) {
    }
}
