# Word Counter API Documentation

## Core Classes

### WordCounter
Main class for counting words in text.

**Methods:**
- `WordCountResult countWords(String text)` - Counts words in the given text
- `Statistics getStatistics(String text)` - Returns statistical analysis

### TextProcessor
Processes text for analysis.

**Methods:**
- `List<String> processText(String text)` - Extracts words from text
- `String removeStopWords(String text)` - Filters common stop words

### Statistics
Provides statistical analysis of word data.

**Methods:**
- `double getAverageWordLength()` - Calculates average word length
- `int getMostFrequentWordCount()` - Returns count of most frequent word
- `String getMostFrequentWord()` - Returns most frequently appearing word
- `double getUniqueWordPercentage()` - Calculates percentage of unique words

## Service Classes

### FileService
Handles file I/O operations.

**Methods:**
- `String readFile(String filePath)` - Reads file contents
- `void writeFile(String filePath, String content)` - Writes content to file
- `boolean fileExists(String filePath)` - Checks if file exists
- `boolean isDirectory(String path)` - Checks if path is directory

### AnalysisService
Orchestrates analysis operations.

**Methods:**
- `WordCountResult analyzeText(String text)` - Analyzes text
- `WordCountResult analyzeFile(String filePath)` - Analyzes file
- `WordCountResult analyzeMultipleFiles(String[] filePaths)` - Analyzes multiple files

### ReportService
Generates analysis reports.

**Methods:**
- `String generateTextReport(WordCountResult result)` - Creates text report
- `void saveReportToFile(WordCountResult result, String outputPath)` - Saves report to file

## Models

### WordCountResult
Contains word count analysis results.

**Properties:**
- `totalWords` - Total number of words
- `uniqueWords` - Number of unique words
- `totalCharacters` - Total character count
- `wordFrequency` - Map of word frequencies

### WordFrequency
Represents a word and its frequency.

**Properties:**
- `word` - The word string
- `frequency` - Number of occurrences
