package com.wordcounter.utils;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Utility methods for file operations.
 */
public class FileUtils {
    
    public static boolean isValidFile(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.isFile() && file.canRead();
    }
    
    public static String getFileExtension(String filePath) {
        int lastDot = filePath.lastIndexOf('.');
        return lastDot > 0 ? filePath.substring(lastDot + 1) : "";
    }
    
    public static long getFileSize(String filePath) {
        try {
            return Files.size(Paths.get(filePath));
        } catch (Exception e) {
            return -1;
        }
    }
    
    public static String getFileName(String filePath) {
        return new File(filePath).getName();
    }
}
