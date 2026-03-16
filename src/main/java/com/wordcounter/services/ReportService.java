package com.wordcounter.services;

import com.wordcounter.models.WordCountResult;
import com.wordcounter.models.WordFrequency;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service for generating reports from analysis results.
 */
public class ReportService {
    private final FileService fileService;
    
    public ReportService() {
        this.fileService = new FileService();
    }
    
    public String generateTextReport(WordCountResult result) {
        StringBuilder report = new StringBuilder();
        report.append("=== Word Count Report ===\n\n");
        report.append(String.format("Total Words: %d\n", result.getTotalWords()));
        report.append(String.format("Unique Words: %d\n", result.getUniqueWords()));
        report.append(String.format("Total Characters: %d\n\n", result.getTotalCharacters()));
        
        report.append("Top 10 Most Frequent Words:\n");
        List<WordFrequency> topWords = result.getWordFrequency()
            .entrySet()
            .stream()
            .map(e -> new WordFrequency(e.getKey(), e.getValue()))
            .sorted()
            .limit(10)
            .collect(Collectors.toList());
        
        for (WordFrequency wf : topWords) {
            report.append(String.format("  %s: %d\n", wf.getWord(), wf.getFrequency()));
        }
        
        return report.toString();
    }
    
    public void saveReportToFile(WordCountResult result, String outputPath) throws IOException {
        String report = generateTextReport(result);
        fileService.writeFile(outputPath, report);
    }
}
