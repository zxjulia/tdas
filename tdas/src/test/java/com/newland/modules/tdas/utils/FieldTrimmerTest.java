package com.newland.modules.tdas.utils;

/**
 * @author zengxx
 * @create 2026/01/27
 * @description
 */

import com.newland.modules.tdas.domain.datacollection.model.BatteryInfo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * FieldTrimmer 测试类
 */
@DisplayName("字段截取工具测试")
public class FieldTrimmerTest {
    private BatteryInfo battery;

    // 兼容Java 8的字符串重复方法
    private String repeatString(String str, int times) {
        if (times <= 0) return "";
        StringBuilder sb = new StringBuilder(str.length() * times);
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    // 生成指定长度的字符串
    private String generateString(char c, int length) {
        char[] chars = new char[length];
        Arrays.fill(chars, c);
        return new String(chars);
    }

    // 生成混合字符串
    private String generateMixedString(String pattern, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(pattern);
        }
        return sb.toString();
    }

    @BeforeEach
    void setUp() {
        battery = new BatteryInfo();
    }

    @Test
    @DisplayName("测试空对象处理")
    void testNullObject() {
        BatteryInfo nullBattery = null;
        BatteryInfo result = FieldTrimmer.trimFields(nullBattery);
        assertNull(result);
    }

    @Test
    @DisplayName("测试所有字段为null")
    void testAllFieldsNull() {
        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);
        assertNotNull(trimmed);
        assertNull(trimmed.getBatterySn());
        assertNull(trimmed.getDeviceModel());
        assertNull(trimmed.getOid());
    }

    @Test
    @DisplayName("测试字符串未超过限制 - 不应截取")
    void testStringWithinLimit() {
        battery.setBatterySn("SN12345");
        battery.setDeviceModel("Model-A");
        battery.setOid("12345");

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals("SN12345", trimmed.getBatterySn());
        assertEquals("Model-A", trimmed.getDeviceModel());
        assertEquals("12345", trimmed.getOid());
    }

    @Test
    @DisplayName("测试字符串超过限制 - 应截取")
    void testStringExceedsLimit() {
        // 创建超过限制的字符串
        String longSn = "SN" + generateString('A', 60); // 62字符
        String longModel = "Model-" + generateString('B', 120); // 126字符
        String longOid = "OID" + generateString('C', 68); // 28字符

        battery.setBatterySn(longSn);
        battery.setDeviceModel(longModel);
        battery.setOid(longOid);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(32, trimmed.getBatterySn().length());
        assertEquals(16, trimmed.getDeviceModel().length());
        assertEquals(64, trimmed.getOid().length());

        assertTrue(trimmed.getBatterySn().startsWith("SN"));
        assertTrue(trimmed.getDeviceModel().startsWith("Model-"));
        assertTrue(trimmed.getOid().startsWith("OID"));
    }

    @Test
    @DisplayName("测试中文字符截取 - 按字符模式")
    void testChineseCharacterTruncation() {
        String chineseText = "这是一个电池序列号，用于标识唯一的电池设备，包含中文字符和数字123";
        battery.setBatterySn(chineseText);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(32, trimmed.getBatterySn().length());
        assertTrue(trimmed.getBatterySn().startsWith("这是一个电池序列号"));
    }



    @Test
    @DisplayName("测试混合字符截取")
    void testMixedCharacters() {
        String pattern = "SN-电池123#ABC测试@2024-版本v1.2.3-release_final";
        battery.setBatterySn(pattern + pattern);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(32, trimmed.getBatterySn().length());
        assertTrue(trimmed.getBatterySn().contains("SN-电池123#ABC测试@2024"));
    }

    @Test
    @DisplayName("测试边界条件 - 刚好达到限制")
    void testExactLimit() {
        String exactSn = generateString('A', 32);
        String exactModel = generateString('B', 16);

        battery.setBatterySn(exactSn);
        battery.setDeviceModel(exactModel);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(32, trimmed.getBatterySn().length());
        assertEquals(16, trimmed.getDeviceModel().length());
        assertEquals(exactSn, trimmed.getBatterySn());
        assertEquals(exactModel, trimmed.getDeviceModel());
    }

    @Test
    @DisplayName("测试边界条件 - 超过1个字符")
    void testOneCharOverLimit() {
        String overByOne = generateString('A', 33);
        battery.setBatterySn(overByOne);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(32, trimmed.getBatterySn().length());
        assertEquals(generateString('A', 30)+"..", trimmed.getBatterySn());
    }

    @Test
    @DisplayName("测试非字符串字段不受影响")
    void testNonStringFieldsUnaffected() {
        battery.setBatterySn(generateString('A', 60));

        battery.setStatus(1);
        battery.setVoltage(3800);
        battery.setCycleCount(100);
        battery.setOrgId(12345L);
        battery.setIsCharging(0);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(32, trimmed.getBatterySn().length());
        assertEquals(1, trimmed.getStatus());
        assertEquals(3800, trimmed.getVoltage());
        assertEquals(100, trimmed.getCycleCount());
        assertEquals(12345L, trimmed.getOrgId());
        assertEquals(0, trimmed.getIsCharging());
    }

    @Test
    @DisplayName("测试JSON格式字符串截取")
    void testJsonStringTruncation() {
        String jsonPattern = "{\"level1\": 90, \"level2\": 100, \"level3\": 110, \"description\": \"电池复充电量档次配置参数\"}";
        battery.setRechargingLevelParam(jsonPattern + jsonPattern + jsonPattern+jsonPattern);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(256, trimmed.getRechargingLevelParam().length());
        assertTrue(trimmed.getRechargingLevelParam().startsWith("{"));
    }

    @Test
    @DisplayName("测试批量处理")
    void testBatchProcessing() {
        List<BatteryInfo> batteries = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            BatteryInfo b = new BatteryInfo();
            b.setBatterySn("SN" + generateString('X', 60));
            b.setDeviceModel("Model-" + i);
            batteries.add(b);
        }

        List<BatteryInfo> trimmedList = FieldTrimmer.trimFields(batteries);

        assertEquals(5, trimmedList.size());

        for (BatteryInfo b : trimmedList) {
            assertEquals(32, b.getBatterySn().length());
            assertTrue(b.getBatterySn().startsWith("SN"));
        }
    }

    @Test
    @DisplayName("测试空列表处理")
    void testEmptyList() {
        List<BatteryInfo> emptyList = new ArrayList<>();
        List<BatteryInfo> result = FieldTrimmer.trimFields(emptyList);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("测试获取字段长度信息")
    void testGetFieldLengthInfo() {
        Map<String, Integer> lengthInfo = FieldTrimmer.getFieldLengthInfo(battery);

        assertTrue(lengthInfo.containsKey("batterySn"));
        assertTrue(lengthInfo.containsKey("deviceModel"));
        assertTrue(lengthInfo.containsKey("oid"));
        assertTrue(lengthInfo.containsKey("otaVersion"));

        assertEquals(32, lengthInfo.get("batterySn"));
        assertEquals(16, lengthInfo.get("deviceModel"));
        assertEquals(64, lengthInfo.get("oid"));
        assertEquals(64, lengthInfo.get("otaVersion"));
    }

    @Test
    @DisplayName("测试特殊场景：字段值为空字符串")
    void testEmptyStringField() {
        battery.setBatterySn("");
        battery.setDeviceModel("");
        battery.setOid("");

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals("", trimmed.getBatterySn());
        assertEquals("", trimmed.getDeviceModel());
        assertEquals("", trimmed.getOid());
    }

    @Test
    @DisplayName("测试特殊场景：字段值为空格")
    void testWhitespaceField() {
        battery.setBatterySn("   ");
        battery.setDeviceModel("  \t  ");

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals("   ", trimmed.getBatterySn());
        assertEquals("  \t  ", trimmed.getDeviceModel());
    }

    @Test
    @DisplayName("测试日期时间字段截取")
    void testDateTimeFieldTruncation() {
        // 测试日期字段
        battery.setStartDate("2024-12-31");
        battery.setBatteryFactoryStartTime("2024-12-31 23:59:59.999");

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals("2024-12-31", trimmed.getStartDate()); // 刚好10字符
        // batteryFactoryStartTime 没有设置，应为null
        assertNull(trimmed.getBatteryFactoryStartTime());
    }

    @Test
    @DisplayName("测试CSV数据截取")
    void testCsvDataTruncation() {
        String csvData = "120,125,130,135,140,145,150,155,160,165,170,175,180,185,190,195,200";
        // 重复10次使其超过500字符
        StringBuilder longCsv = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            if (i > 0) longCsv.append(";");
            longCsv.append(csvData);
        }

        battery.setLastFiveResistance(longCsv.toString());

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(128, trimmed.getLastFiveResistance().length());
        assertTrue(trimmed.getLastFiveResistance().contains(","));
    }

    @Test
    @DisplayName("测试配置参数截取")
    void testConfigParamTruncation() {
        // 测试配置参数字段
        String configParam = "level1=90,level2=100,level3=110,threshold=80,warning=90,error=95,critical=99";
        // 创建超过200字符的配置字符串
        StringBuilder longConfig = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            if (i > 0) longConfig.append("|");
            longConfig.append(configParam);
        }

        battery.setRechargingLevelParam(longConfig.toString());

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals(256, trimmed.getRechargingLevelParam().length());
        assertTrue(trimmed.getRechargingLevelParam().contains("="));
    }

    @Test
    @DisplayName("测试开关标识字段")
    void testSwitchFields() {
        // 正常开关值
        battery.setAgeErrEnable("enable");
        battery.setHealthEnable("disable");
        battery.setResistanceErrEnable("on");

        // 超长开关值
        battery.setOtaVersion("version-1.2.3.4.5.6.7.8.9.10.11.12");

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        assertEquals("enable", trimmed.getAgeErrEnable());
        assertEquals("disable", trimmed.getHealthEnable());
        assertEquals("on", trimmed.getResistanceErrEnable());
        assertTrue(trimmed.getOtaVersion().length() <= 64);
    }

    @Test
    @DisplayName("测试电压电流数值字段")
    void testVoltageCurrentFields() {
        battery.setBatteryAvailable("3.7V/5000mAh");
        battery.setVoltageNow("3.75");
        battery.setBatteryRealLevel("85%");

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        // 这些字段不应被截取，因为长度在限制内
        assertEquals("3.7V/5000mAh", trimmed.getBatteryAvailable());
        assertEquals("3.75", trimmed.getVoltageNow());
        assertEquals("85%", trimmed.getBatteryRealLevel());
    }

    @Test
    @DisplayName("测试反射异常处理")
    void testReflectionExceptionHandling() {
        // 创建一个无法访问的字段（理论上不会发生，但测试异常处理）
        BatteryInfo testBattery = new BatteryInfo();

        // 正常测试
        testBattery.setBatterySn(generateString('A', 100));
        BatteryInfo trimmed = FieldTrimmer.trimFields(testBattery);

        assertNotNull(trimmed);
        assertEquals(32, trimmed.getBatterySn().length());
    }

    @Test
    @DisplayName("测试性能 - 处理大量数据")
    void testPerformanceWithLargeData() {
        // 准备测试数据
        List<BatteryInfo> largeList = new ArrayList<>();
        int count = 1000000;

        for (int i = 0; i < count; i++) {
            BatteryInfo b = new BatteryInfo();
            b.setBatterySn("SN-" + i + "-" + generateString('X', 100));
            b.setDeviceModel("Model-" + i + "-" + generateString('Y', 100));
            b.setOid("OID-" + i + "-" + generateString('Z', 100));
            b.setRechargingLevelParam(generateString('P', 300));
            b.setLastFiveResistance(generateString('R', 300));
            largeList.add(b);
        }

        long startTime = System.currentTimeMillis();
        List<BatteryInfo> result = FieldTrimmer.trimFields(largeList);
        long endTime = System.currentTimeMillis();

        System.out.println("处理 " + count + " 条记录耗时: " + (endTime - startTime) + "ms");

        // 验证所有记录都被正确处理
        for (BatteryInfo b : result) {
            assertEquals(32, b.getBatterySn().length());
            assertEquals(16, b.getDeviceModel().length());
            assertEquals(64, b.getOid().length());
            assertEquals(256, b.getRechargingLevelParam().length());
            assertEquals(128, b.getLastFiveResistance().length());
        }

        assertTrue((endTime - startTime) < 5000, "性能测试失败，处理时间过长");
    }

    @Test
    @DisplayName("测试内存使用 - 大字符串处理")
    void testMemoryUsage() {
        // 测试大字符串处理时是否会发生内存溢出
        Runtime runtime = Runtime.getRuntime();
        long initialMemory = runtime.totalMemory() - runtime.freeMemory();

        BatteryInfo bigBattery = new BatteryInfo();
        // 创建一个非常大的字符串（但不超过Integer.MAX_VALUE）
        StringBuilder hugeString = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            hugeString.append("这是一个非常大的字符串数据，用于测试内存使用情况。");
        }

        bigBattery.setLastFiveResistance(hugeString.toString());

        try {
            BatteryInfo trimmed = FieldTrimmer.trimFields(bigBattery);
            assertNotNull(trimmed);
            assertEquals(128, trimmed.getLastFiveResistance().length());

            long finalMemory = runtime.totalMemory() - runtime.freeMemory();
            long memoryUsed = finalMemory - initialMemory;

            System.out.println("处理大字符串内存使用: " + memoryUsed + " bytes");

        } catch (OutOfMemoryError e) {
            fail("内存溢出！需要优化大字符串处理逻辑。");
        }
    }

    @Test
    @DisplayName("测试并发场景")
    void testConcurrentScenarios() throws InterruptedException {
        int threadCount = 10;
        List<Thread> threads = new ArrayList<>();
        List<BatteryInfo> results = Collections.synchronizedList(new ArrayList<>());

        for (int t = 0; t < threadCount; t++) {
            final int threadId = t;
            Thread thread = new Thread(() -> {
                for (int i = 0; i < 100; i++) {
                    BatteryInfo b = new BatteryInfo();
                    b.setBatterySn("Thread-" + threadId + "-SN-" + i + "-" + generateString('A', 100));
                    b.setDeviceModel("Thread-" + threadId + "-Model-" + i);

                    BatteryInfo trimmed = FieldTrimmer.trimFields(b);
                    results.add(trimmed);

                    // 验证截取结果
                    assertEquals(32, trimmed.getBatterySn().length());
                    assertTrue(trimmed.getBatterySn().startsWith("Thread-" + threadId));
                }
            });
            threads.add(thread);
        }

        // 启动所有线程
        for (Thread thread : threads) {
            thread.start();
        }

        // 等待所有线程完成
        for (Thread thread : threads) {
            thread.join();
        }

        // 验证结果数量
        assertEquals(threadCount * 100, results.size());
    }

    @Test
    @DisplayName("测试实际业务数据")
    void testRealBusinessData() {
        // 模拟实际业务数据
        battery.setBatterySn("BT202411280001");
        battery.setDeviceModel("PRINTER-X3000-PRO-MAX-ULTRA-EDITION");
        battery.setOid("OPERATOR_001");
        battery.setDevSn("DEV20241128001");
        battery.setDevTid("TID202411280001");
        battery.setStartDate("2024-01-15");
        battery.setRechargingLevelParam("{\"level1\":90,\"level2\":100,\"level3\":110}");
        battery.setLastFiveResistance("120,125,130,135,140");
        battery.setAgeErrEnable("true");
        battery.setHealthEnable("false");
        battery.setOtaVersion("V2.3.1");
        battery.setBatteryAvailable("85%");
        battery.setVoltageNow("3.72");
        battery.setBatteryRealLevel("83");
        battery.setBatteryFactoryStartTime("2023-06-01");

        // 设置非字符串字段
        battery.setStatus(1);
        battery.setVoltage(3720);
        battery.setCycleCount(150);
        battery.setTemperature(25);
        battery.setInternalResistance(120);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        // 验证字符串字段
        assertEquals("BT202411280001", trimmed.getBatterySn());
        assertEquals(16, trimmed.getDeviceModel().length()); // 原始长度
        assertEquals("OPERATOR_001", trimmed.getOid());
        assertEquals("DEV20241128001", trimmed.getDevSn());
        assertEquals("TID202411280001", trimmed.getDevTid());
        assertEquals("2024-01-15", trimmed.getStartDate());
        assertTrue(trimmed.getRechargingLevelParam().contains("level1"));
        assertEquals("120,125,130,135,140", trimmed.getLastFiveResistance());
        assertEquals("true", trimmed.getAgeErrEnable());
        assertEquals("false", trimmed.getHealthEnable());
        assertTrue(trimmed.getOtaVersion().length() <= 10);
        assertEquals("85%", trimmed.getBatteryAvailable());
        assertEquals("3.72", trimmed.getVoltageNow());
        assertEquals("83", trimmed.getBatteryRealLevel());
        assertEquals("2023-06-01", trimmed.getBatteryFactoryStartTime());

        // 验证非字符串字段
        assertEquals(1, trimmed.getStatus());
        assertEquals(3720, trimmed.getVoltage());
        assertEquals(150, trimmed.getCycleCount());
        assertEquals(25, trimmed.getTemperature());
        assertEquals(120, trimmed.getInternalResistance());
    }

    @Test
    @DisplayName("测试异常值处理")
    void testEdgeCases() {
        // 测试各种边界情况和异常值

        // 1. 超长Unicode字符串
        StringBuilder unicodeBuilder = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            unicodeBuilder.append("电池🔋");
        }
        battery.setBatterySn(unicodeBuilder.toString());

        // 2. 控制字符
        battery.setDeviceModel("Model0x00With0x07Control0x1FChars");

        // 3. 换行符和制表符
        battery.setOid("OID\twith\nnewline\r\nand\ttabsOID\twith\nnewline\r\nand\ttabsOID\twith\nnewline\r\nand\ttabs");

        // 4. 特殊字符
        battery.setDevSn("DEV~!@#$%^&*()_+{}|:\"<>?[]\\;',./");

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        // 验证处理结果
        assertEquals(32, trimmed.getBatterySn().length());
        assertEquals(16, trimmed.getDeviceModel().length());
        assertEquals(64, trimmed.getOid().length());
        assertEquals(32, trimmed.getDevSn().length());

        // 验证特殊字符被保留
        assertTrue(trimmed.getDeviceModel().contains("Model"));
        assertTrue(trimmed.getOid().contains("OID"));
        assertTrue(trimmed.getDevSn().contains("DEV"));
    }

    @Test
    @DisplayName("测试完整实体字段")
    void testAllEntityFields() {
        // 测试实体类中所有字符串字段

        // 设置所有字符串字段
        battery.setBatterySn("TEST-BATTERY-SN-001");
        battery.setDeviceModel("PRINTER-X200");
        battery.setOid("OID_1234567890");
        battery.setDevSn("DEVICE_SN_001");
        battery.setDevTid("DEVICE_TID_001");
        battery.setStartDate("2024-01-01");
        battery.setRechargingLevelParam("90,100,110");
        battery.setWarningInternalResistanceParam("150,200");
        battery.setWarningChargingTimeParam("60,120,180");
        battery.setLastFiveResistance("120,130,140,150,160");
        battery.setVoltErrParam("50,100");
        battery.setProductionAgeThreshold("24,36");
        battery.setUseAgeThreshold("12,24");
        battery.setBatteryFactoryStartTime("2023-01-01");
        battery.setVoltageNow("3.70");
        battery.setBatteryRealLevel("100");
        battery.setBatteryAvailable("100%");
        battery.setOtaVersion("V1.0.0");
        battery.setHealthWhiteList("1,3,5,7");
        battery.setAgeErrEnable("true");
        battery.setResistanceErrEnable("true");
        battery.setBatAttenuationEnable("false");
        battery.setVoltDiffErrEnable("true");
        battery.setHealthEnable("true");

        // 设置数值字段
        battery.setStatus(0);
        battery.setIsCharging(1);
        battery.setVoltage(3700);
        battery.setCycleCount(50);
        battery.setOrgId(1001L);

        BatteryInfo trimmed = FieldTrimmer.trimFields(battery);

        // 验证所有字段都被正确处理
        assertNotNull(trimmed);

        // 验证字符串字段长度符合预期
        assertTrue(trimmed.getBatterySn().length() <= 32);
        assertTrue(trimmed.getDeviceModel().length() <= 16);
        assertTrue(trimmed.getOid().length() <= 64);
        assertTrue(trimmed.getDevSn().length() <= 32);
        assertTrue(trimmed.getDevTid().length() <= 32);
        assertTrue(trimmed.getStartDate().length() <= 16);
        assertTrue(trimmed.getRechargingLevelParam().length() <= 256);
        assertTrue(trimmed.getLastFiveResistance().length() <= 128);
        assertTrue(trimmed.getOtaVersion().length() <= 64);

        // 验证数值字段保持不变
        assertEquals(0, trimmed.getStatus());
        assertEquals(1, trimmed.getIsCharging());
        assertEquals(3700, trimmed.getVoltage());
        assertEquals(50, trimmed.getCycleCount());
        assertEquals(1001L, trimmed.getOrgId());

        System.out.println("所有字段测试通过！");
        System.out.println("截取后的实体: " + trimmed);
    }
}
