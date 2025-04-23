package com.newland.modules.tdas.domain.datacollection.entity.annotation;

import com.newland.modules.tdas.domain.datacollection.entity.format.DevStatusFormat;
import com.newland.modules.tdas.domain.datacollection.entity.format.SimpleStringFmt;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.METHOD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * 映射上送的终端状态和持久化字段
 */
@Target({METHOD, FIELD})
@Retention(RUNTIME)
public @interface DevStatusAnnotation {

    String desc() default "";
    //对应的表字段
    String dbColumn() default "";
    //上送字段
    String uploadItem() default "";
    //
    int maxLen() default 0;

    Class<? extends DevStatusFormat> formatter() default SimpleStringFmt.class;
}
