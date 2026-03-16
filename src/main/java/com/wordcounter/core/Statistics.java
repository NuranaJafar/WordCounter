package com.wordcounter.core;

import com.wordcounter.models.WordCountResult;
import java.util.*;

/**
 * Statistical analysis for word count data.
 */
public class Statistics {
    private final WordCountResult result;
    
    public Statistics(WordCountResult result) {
        this.result = result;
    }
    
    public double getAverageWordLength() {
        if (result.getTotalWords() == 0) return 0;
        return (double) result.getTotalCharacters() / result.getTotalWords();
    }
    
    public int getMostFrequentWordCount() {
        return result.getWordFrequency().values().stream()
            .max(Integer::compare)
            .orElse(0);
    }
    
    public String getMostFrequentWord() {
        return result.getWordFrequency().entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("");
    }
    
    public double getUniqueWordPercentage() {
        if (result.getTotalWords() == 0) return 0;
        return (double) result.getUniqueWords() / result.getTotalWords() * 100;
    }
    
    @Override
    public String toString() {
        return String.format(
            "Statistics{" +
            "Total Words=%d, Unique Words=%d, Characters=%d, " +
            "Avg Word Length=%.2f, Unique %%.2f}",
            result.getTotalWords(),
            result.getUniqueWords(),
            result.getTotalCharacters(),
            getAverageWordLength(),
            getUniqueWordPercentage()
        );
    }
}
