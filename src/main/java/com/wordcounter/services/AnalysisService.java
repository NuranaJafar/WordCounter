package com.wordcounter.services;

import com.wordcounter.core.WordCounter;
import com.wordcounter.models.WordCountResult;
import java.io.IOException;

/**
 * Service for analyzing text and files.
 */
public class AnalysisService {
    private final FileService fileService;
    private final WordCounter wordCounter;
    
    public AnalysisService() {
        this.fileService = new FileService();
        this.wordCounter = new WordCounter();
    }
    
    public WordCountResult analyzeText(String text) {
        return wordCounter.countWords(text);
    }
    
    public WordCountResult analyzeFile(String filePath) throws IOException {
        String content = fileService.readFile(filePath);
        return analyzeText(content);
    }
    
    public WordCountResult analyzeMultipleFiles(String[] filePaths) throws IOException {
        StringBuilder combinedText = new StringBuilder();
        for (String filePath : filePaths) {
            combinedText.append(fileService.readFile(filePath)).append(" ");
        }
        return analyzeText(combinedText.toString());
    }
}
