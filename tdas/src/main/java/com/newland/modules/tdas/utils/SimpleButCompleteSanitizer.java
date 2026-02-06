package com.newland.modules.tdas.utils;

/**
 * @author zengxx
 * @create 2026/02/05
 * @description
 */
public class SimpleButCompleteSanitizer {

    /**
     * 这个方法是真正能解决所有问题的
     */
    public static String fixForMySQL(String input) {
        if (input == null) return null;

        // 转换为 Latin-1（确保所有字符都在 1 字节内）
        try {
            byte[] latin1Bytes = input.getBytes("ISO-8859-1");
            return new String(latin1Bytes, "ISO-8859-1");
        } catch (Exception e1) {
            // 如果 Latin-1 失败，尝试以下方法
        }

        // 方法 2：移除所有非 ASCII 字符
        String asciiOnly = input.replaceAll("[^\\x00-\\x7F]", "");
        if (!asciiOnly.isEmpty()) {
            return asciiOnly;
        }

        // 方法 3：转换为 Base64 存储
        byte[] bytes = input.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        String base64 = java.util.Base64.getEncoder().encodeToString(bytes);

        // 添加标记表示这是 Base64 编码的
        return "[B64]" + base64;
    }

    /**
     * 或者使用这个暴力但有效的方法
     */
    public static String bruteForceSanitize(String input) {
        StringBuilder safe = new StringBuilder();

        for (char c : input.toCharArray()) {
            // 只保留可打印的 ASCII 字符
            if (c >= 32 && c <= 126) {
                safe.append(c);
            } else if (c == '\n' || c == '\r' || c == '\t') {
                safe.append(c); // 保留空白字符
            }
        }

        return safe.toString();
    }
}
