package com.wordcounter.ui;

import com.wordcounter.services.AnalysisService;
import com.wordcounter.services.ReportService;
import com.wordcounter.models.WordCountResult;
import java.util.Scanner;

/**
 * Handles menu navigation and user interactions.
 */
public class MenuHandler {
    private final AnalysisService analysisService;
    private final ReportService reportService;
    
    public MenuHandler() {
        this.analysisService = new AnalysisService();
        this.reportService = new ReportService();
    }
    
    public boolean handleChoice(int choice, Scanner scanner) {
        switch (choice) {
            case 1:
                handleTextInput(scanner);
                break;
            case 2:
                handleFileInput(scanner);
                break;
            case 3:
                handleReportGeneration(scanner);
                break;
            case 4:
                return false;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
        return true;
    }

    /**
     * Generates a default report output when running in non-interactive mode.
     */
    public void generateDefaultReport() {
        try {
            String defaultInput = "examples/sample.txt";
            String defaultOutput = "output/reports/auto_report.txt";
            WordCountResult result = analysisService.analyzeFile(defaultInput);
            reportService.saveReportToFile(result, defaultOutput);
            System.out.println("Report generated at: " + defaultOutput);
        } catch (Exception e) {
            System.out.println("Error generating default report: " + e.getMessage());
        }
    }
    
    private void handleTextInput(Scanner scanner) {
        System.out.print("Enter your text: ");
        String text = scanner.nextLine();
        
        WordCountResult result = analysisService.analyzeText(text);
        displayResult(result);
    }
    
    private void handleFileInput(Scanner scanner) {
        System.out.print("Enter file path: ");
        String filePath = scanner.nextLine();
        
        try {
            WordCountResult result = analysisService.analyzeFile(filePath);
            displayResult(result);
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
    
    private void handleReportGeneration(Scanner scanner) {
        System.out.print("Enter text or file path: ");
        String input = scanner.nextLine();
        
        try {
            WordCountResult result = analysisService.analyzeText(input);
            System.out.print("Enter output file path for report: ");
            String outputPath = scanner.nextLine();
            reportService.saveReportToFile(result, outputPath);
            System.out.println("Report saved successfully!");
        } catch (Exception e) {
            System.out.println("Error generating report: " + e.getMessage());
        }
    }
    
    private void displayResult(WordCountResult result) {
        System.out.println("\n--- Analysis Results ---");
        System.out.println("Total Words: " + result.getTotalWords());
        System.out.println("Unique Words: " + result.getUniqueWords());
        System.out.println("Total Characters: " + result.getTotalCharacters());
    }
}
