package com.newland.modules.tdas.utils;

import java.io.IOException;
import java.nio.file.Files;

import java.nio.file.Path;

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


    public static String getTxtString(String fileUrl) throws IOException{
        Path filePath = Paths.get(fileUrl);
        String content = "";
        if (Files.exists(filePath)) {
            // 读取文件
            content = new String(Files.readAllBytes(filePath));
        } else {
            System.out.println("文件不存在: " + filePath.toAbsolutePath());

        }
        return content;
    }

}
