package com.wordcounter.services;

import java.io.*;
import java.nio.file.*;

/**
 * Service for file operations.
 */
public class FileService {
    
    public String readFile(String filePath) throws IOException {
        return new String(Files.readAllBytes(Paths.get(filePath)));
    }
    
    public void writeFile(String filePath, String content) throws IOException {
        Files.write(Paths.get(filePath), content.getBytes());
    }
    
    public boolean fileExists(String filePath) {
        return Files.exists(Paths.get(filePath));
    }
    
    public boolean isDirectory(String path) {
        return Files.isDirectory(Paths.get(path));
    }
}
