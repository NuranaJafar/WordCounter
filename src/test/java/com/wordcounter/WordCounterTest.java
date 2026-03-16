package com.wordcounter;

import com.wordcounter.core.WordCounter;
import com.wordcounter.models.WordCountResult;

/**
 * Test class for WordCounter functionality.
 */
public class WordCounterTest {
    
    public static void main(String[] args) {
        testBasicCounting();
        testEmptyText();
        testUniqueWords();
    }
    
    private static void testBasicCounting() {
        WordCounter counter = new WordCounter();
        String text = "Hello world hello java java java";
        WordCountResult result = counter.countWords(text);
        
        System.out.println("Test: Basic Counting");
        System.out.println("Total Words: " + result.getTotalWords() + " (expected: 6)");
        System.out.println("Unique Words: " + result.getUniqueWords() + " (expected: 3)");
        System.out.println();
    }
    
    private static void testEmptyText() {
        WordCounter counter = new WordCounter();
        WordCountResult result = counter.countWords("");
        
        System.out.println("Test: Empty Text");
        System.out.println("Total Words: " + result.getTotalWords() + " (expected: 0)");
        System.out.println();
    }
    
    private static void testUniqueWords() {
        WordCounter counter = new WordCounter();
        String text = "apple banana apple cherry banana apple";
        WordCountResult result = counter.countWords(text);
        
        System.out.println("Test: Unique Words");
        System.out.println("Unique Words: " + result.getUniqueWords() + " (expected: 3)");
        System.out.println("Word Frequency: " + result.getWordFrequency());
        System.out.println();
    }
}
