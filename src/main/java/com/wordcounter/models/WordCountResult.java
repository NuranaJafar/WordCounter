package com.wordcounter.models;

import java.util.Map;

/**
 * Result model for word count analysis.
 */
public class WordCountResult {
    private final int totalWords;
    private final int uniqueWords;
    private final int totalCharacters;
    private final Map<String, Integer> wordFrequency;
    
    public WordCountResult(int totalWords, int uniqueWords, int totalCharacters,
                          Map<String, Integer> wordFrequency) {
        this.totalWords = totalWords;
        this.uniqueWords = uniqueWords;
        this.totalCharacters = totalCharacters;
        this.wordFrequency = wordFrequency;
    }
    
    public int getTotalWords() {
        return totalWords;
    }
    
    public int getUniqueWords() {
        return uniqueWords;
    }
    
    public int getTotalCharacters() {
        return totalCharacters;
    }
    
    public Map<String, Integer> getWordFrequency() {
        return wordFrequency;
    }
    
    @Override
    public String toString() {
        return String.format(
            "WordCountResult{totalWords=%d, uniqueWords=%d, totalCharacters=%d}",
            totalWords, uniqueWords, totalCharacters
        );
    }
}
