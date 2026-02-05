package com.newland.modules.tdas.domain.datacollection.entity.format;

/**
 * @author zengxx
 * @create 2026/01/26
 * @description
 */
public @interface FieldLength {
    /**
     * 最大长度
     */
    int max() default 255;

    /**
     * 是否启用截取
     */
    boolean enabled() default true;

    /**
     * 截取模式：true=按字节，false=按字符
     */
    boolean byteMode() default false;
}
