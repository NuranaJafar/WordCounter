package com.wordcounter.utils;

/**
 * Validation utility class.
 */
public class Validator {
    
    public static boolean isValidText(String text) {
        return text != null && !text.trim().isEmpty();
    }
    
    public static boolean isValidFilePath(String filePath) {
        return filePath != null && !filePath.trim().isEmpty();
    }
    
    public static boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    public static boolean isValidEmail(String email) {
        return email != null && email.matches("[A-Za-z0-9+_.-]+@(.+)$");
    }
}
