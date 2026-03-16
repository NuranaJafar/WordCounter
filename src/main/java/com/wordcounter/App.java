package com.wordcounter;

import com.wordcounter.ui.ConsoleUI;
import com.wordcounter.ui.WebServer;

/**
 * Main entry point for the Word Counter application.
 */
public class App {
    public static void main(String[] args) {
        // If launched without a console (e.g., via "gradle run"), start web UI.
        if (System.console() == null || args.length > 0 && "web".equalsIgnoreCase(args[0])) {
            try {
                new WebServer().start(8080);
            } catch (Exception e) {
                System.err.println("Failed to start web server: " + e.getMessage());
                System.exit(1);
            }
        } else {
            ConsoleUI ui = new ConsoleUI();
            ui.start();
        }
    }
}
