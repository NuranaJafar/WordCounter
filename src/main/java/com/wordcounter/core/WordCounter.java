package com.wordcounter.core;

import com.wordcounter.models.WordCountResult;
import java.util.*;

/**
 * Core word counting logic.
 */
public class WordCounter {
    
    public WordCountResult countWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return new WordCountResult(0, 0, 0, new HashMap<>());
        }
        
        TextProcessor processor = new TextProcessor();
        List<String> words = processor.processText(text);
        
        int totalWords = words.size();
        int uniqueWords = new HashSet<>(words).size();
        int totalCharacters = text.length();
        
        Map<String, Integer> frequency = new HashMap<>();
        for (String word : words) {
            frequency.put(word, frequency.getOrDefault(word, 0) + 1);
        }
        
        return new WordCountResult(totalWords, uniqueWords, totalCharacters, frequency);
    }
    
    public Statistics getStatistics(String text) {
        WordCountResult result = countWords(text);
        return new Statistics(result);
    }
}
