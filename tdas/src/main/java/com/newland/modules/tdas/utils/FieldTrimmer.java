package com.newland.modules.tdas.utils;

import com.newland.modules.tdas.domain.datacollection.entity.format.FieldLength;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author zengxx
 * @create 2026/01/26
 * @description
 */
public class FieldTrimmer {
    /**
     * 截取对象的所有字符串字段
     */
    public static <T> T trimFields(T obj) {
        if (obj == null) {
            return null;
        }

        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            // 只处理String类型的字段
            if (!String.class.equals(field.getType())) {
                continue;
            }

            try {
                field.setAccessible(true);
                String value = (String) field.get(obj);
                if (value == null) {
                    continue;
                }

                // 获取最大长度
                int maxLength = getMaxLength(field);

                // 如果长度超过限制，进行截取
                if (value.length() > maxLength) {
                    String trimmedValue = truncateString(value, maxLength, field);
                    field.set(obj, trimmedValue);
                    logTrimmedField(field.getName(), value, trimmedValue);
                }

            } catch (IllegalAccessException e) {
                System.err.println("无法访问字段: " + field.getName() + ", 错误: " + e.getMessage());
            }
        }

        return obj;
    }

    /**
     * 获取字段的最大长度
     */
    private static int getMaxLength(Field field) {
        // 1. 优先使用自定义注解
        if (field.isAnnotationPresent(FieldLength.class)) {
            FieldLength annotation = field.getAnnotation(FieldLength.class);
            if (annotation.enabled()) {
                return annotation.max();
            }
        }

        // 2. 使用JPA Column注解的length属性
        if (field.isAnnotationPresent(javax.persistence.Column.class)) {
            javax.persistence.Column column = field.getAnnotation(javax.persistence.Column.class);
            if (column.length() > 0) {
                return column.length();
            }
        }

        // 3. 默认长度
        return 255;
    }

    /**
     * 截取字符串
     */
    private static String truncateString(String value, int maxLength, Field field) {
        // 检查是否按字节模式截取
        boolean byteMode = false;
        if (field.isAnnotationPresent(FieldLength.class)) {
            FieldLength annotation = field.getAnnotation(FieldLength.class);
            byteMode = annotation.byteMode();
        }

        if (byteMode) {
            return truncateByBytes(value, maxLength);
        } else {
            return truncateByChars(value, maxLength);
        }
    }

    /**
     * 按字符截取
     */
    private static String truncateByChars(String value, int maxLength) {
        if (value == null || value.length() <= maxLength) {
            return value;
        }
        if(maxLength < 2){
            return ".";
        }
        return value.substring(0, maxLength-2)+"..";
    }

    /**
     * 按字节截取（避免截断中文字符）
     */
    private static String truncateByBytes(String value, int maxBytes) {
        if (value == null) {
            return null;
        }

        byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
        if (bytes.length <= maxBytes) {
            return value;
        }

        // 从后往前检查，避免截断多字节字符
        int safeLength = maxBytes -2;
        while (safeLength > 0) {
            byte b = bytes[safeLength - 1];
            // 检查是否是多字节字符的中间字节
            if ((b & 0xC0) == 0x80) {
                // 是中间字节，继续往前找
                safeLength--;
            } else {
                break;
            }
        }

        // 如果safeLength为0，说明第一个字节就是中间字节，这种情况很少见
        if (safeLength == 0) {
            safeLength = maxBytes;
        }

        return new String(bytes, 0, safeLength, StandardCharsets.UTF_8)+"..";
    }

    /**
     * 记录截取日志
     */
    private static void logTrimmedField(String fieldName, String original, String trimmed) {
        System.out.println(String.format(
            "字段 '%s' 被截取: %d -> %d 字符",
            fieldName, original.length(), trimmed.length()
        ));
        // 实际项目中可以使用日志框架
        // log.info("字段 '{}' 被截取: {} -> {} 字符", fieldName, original.length(), trimmed.length());
    }

    /**
     * 批量处理多个对象
     */
    public static <T> List<T> trimFields(List<T> list) {
        if (list == null || list.isEmpty()) {
            return list;
        }

        List<T> result = new ArrayList<>();
        for (T obj : list) {
            result.add(trimFields(obj));
        }
        return result;
    }

    /**
     * 获取对象的字段长度信息（用于调试）
     */
    public static Map<String, Integer> getFieldLengthInfo(Object obj) {
        Map<String, Integer> info = new HashMap<>();

        if (obj == null) {
            return info;
        }

        Class<?> clazz = obj.getClass();
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            if (String.class.equals(field.getType())) {
                info.put(field.getName(), getMaxLength(field));
            }
        }

        return info;
    }
}
