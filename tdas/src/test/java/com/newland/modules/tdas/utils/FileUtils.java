package com.newland.modules.tdas.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * @author zengxx
 * @create 2025/10/27
 * @description
 */
public class FileUtils {

    public static String getJsonString(String filePath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }
}
