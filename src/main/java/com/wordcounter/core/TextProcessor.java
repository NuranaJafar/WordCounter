package com.wordcounter.core;

import java.util.*;
import java.util.regex.Pattern;

/**
 * Processes text for word counting analysis.
 */
public class TextProcessor {
    private static final Pattern WORD_PATTERN = Pattern.compile("[a-zA-Z0-9]+");
    
    public List<String> processText(String text) {
        List<String> words = new ArrayList<>();
        
        if (text == null || text.isEmpty()) {
            return words;
        }
        
        String normalizedText = text.toLowerCase();
        var matcher = WORD_PATTERN.matcher(normalizedText);
        
        while (matcher.find()) {
            words.add(matcher.group());
        }
        
        return words;
    }
    
    public String removeStopWords(String text) {
        Set<String> stopWords = getCommonStopWords();
        List<String> words = processText(text);
        
        List<String> filtered = new ArrayList<>();
        for (String word : words) {
            if (!stopWords.contains(word)) {
                filtered.add(word);
            }
        }
        
        return String.join(" ", filtered);
    }
    
    private Set<String> getCommonStopWords() {
        return new HashSet<>(Arrays.asList(
            "the", "a", "an", "and", "or", "but", "in", "on", "at", "to", "for",
            "of", "with", "is", "was", "are", "been", "be", "have", "has", "had",
            "do", "does", "did", "will", "would", "could", "should", "may", "might"
        ));
    }
}
