package com.wordcounter;

import com.wordcounter.services.FileService;
import java.io.IOException;

/**
 * Test class for FileService functionality.
 */
public class FileServiceTest {
    
    public static void main(String[] args) {
        testFileOperations();
    }
    
    private static void testFileOperations() {
        FileService service = new FileService();
        String testFile = "test_output.txt";
        String testContent = "This is a test file for word counter application.";
        
        try {
            // Test write
            service.writeFile(testFile, testContent);
            System.out.println("✓ File write successful");
            
            // Test read
            String content = service.readFile(testFile);
            System.out.println("✓ File read successful");
            System.out.println("Content: " + content);
            
            // Test exists
            boolean exists = service.fileExists(testFile);
            System.out.println("✓ File exists: " + exists);
            
        } catch (IOException e) {
            System.out.println("✗ Test failed: " + e.getMessage());
        }
    }
}
