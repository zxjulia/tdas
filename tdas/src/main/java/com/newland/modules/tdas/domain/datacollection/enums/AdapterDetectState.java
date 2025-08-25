package com.newland.modules.tdas.domain.datacollection.enums;

import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 适配器检测状态枚举
 */
public enum AdapterDetectState {
    DETECTING(1, "检测中", "detecting"),
    NORMAL(2, "功率正常", "normal"),
    UNDERLOAD(3, "功率较低", "underload");

    private final int code;
    private final String description;
    private final String terminalString;

    // 用于快速查找的映射表
    private static final Map<String, AdapterDetectState> TERMINAL_STRING_MAP =
        Arrays.stream(values())
            .collect(Collectors.toMap(
                state -> state.terminalString.toLowerCase(),
                state -> state
            ));

    AdapterDetectState(int code, String description, String terminalString) {
        this.code = code;
        this.description = description;
        this.terminalString = terminalString;
    }

    public int getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public String getTerminalString() {
        return terminalString;
    }

    /**
     * 从终端字符串转换为状态码
     * @param terminalStr 终端上送的字符串（如"detecting"）
     * @return 对应的状态码
     * @throws IllegalArgumentException 如果传入无效的字符串
     */
    public static Integer codeFromTerminalString(String terminalStr) {
        if(StringUtils.isNotBlank(terminalStr)) {
            AdapterDetectState state = TERMINAL_STRING_MAP.get(terminalStr.toLowerCase());
            if (state == null) {
                throw new IllegalArgumentException("无效的适配器终端字符串: " + terminalStr);
            }
            return state.getCode();
        }
        return null;
    }

    /**
     * 从终端字符串转换为枚举实例
     * @param terminalStr 终端上送的字符串
     * @return 对应的枚举实例
     */
    public static AdapterDetectState fromTerminalString(String terminalStr) {
        AdapterDetectState state = TERMINAL_STRING_MAP.get(terminalStr.toLowerCase());
        if (state == null) {
            throw new IllegalArgumentException("无效的适配器终端字符串: " + terminalStr);
        }
        return state;
    }

    /**
     * 通过状态码获取枚举实例
     * @param code 状态编码
     * @return 对应的枚举实例
     */
    public static AdapterDetectState fromCode(int code) {
        for (AdapterDetectState state : values()) {
            if (state.code == code) {
                return state;
            }
        }
        throw new IllegalArgumentException("无效的适配器状态码: " + code);
    }



    @Override
    public String toString() {
        return description;
    }
}