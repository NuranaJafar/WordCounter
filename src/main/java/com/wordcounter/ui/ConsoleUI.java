package com.wordcounter.ui;

import java.util.Scanner;

/**
 * Console-based user interface for the application.
 */
public class ConsoleUI {
    private static final int AUTO_REPORT_CHOICE = 0;
    private final MenuHandler menuHandler;
    private final Scanner scanner;
    
    public ConsoleUI() {
        this.menuHandler = new MenuHandler();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("========================================");
        System.out.println("     Welcome to Word Counter");
        System.out.println("========================================\n");
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getUserChoice();
            if (choice == AUTO_REPORT_CHOICE) {
                menuHandler.generateDefaultReport();
                break;
            }
            running = menuHandler.handleChoice(choice, scanner);
        }
        
        System.out.println("\nThank you for using Word Counter. Goodbye!");
        scanner.close();
    }
    
    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Count words from text input");
        System.out.println("2. Count words from file");
        System.out.println("3. Generate report");
        System.out.println("4. Exit");
        System.out.print("\nEnter your choice (1-4): ");
    }
    
    private int getUserChoice() {
        try {
            if (!scanner.hasNextLine()) {
                // Running in a non-interactive environment (e.g., `gradle run` without stdin)
                // Exit gracefully.
                return 4;
            }
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        } catch (java.util.NoSuchElementException e) {
            // No input available; exit.
            return 4;
        }
    }
}
