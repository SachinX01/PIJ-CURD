import java.util.regex.Pattern;

/**
 * Utility class for validating user inputs
 */
public class InputValidator {
    
    // Regex patterns for validation
    private static final Pattern PHONE_PATTERN = Pattern.compile("\\d{3}-\\d{3}-\\d{4}");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    
    /**
     * Validates if string is within length limits
     */
    public static boolean isValidLength(String input, int minLength, int maxLength) {
        if (input == null) {
            return false;
        }
        int length = input.length();
        return length >= minLength && length <= maxLength;
    }
    
    /**
     * Validates phone number format (123-456-7890)
     */
    public static boolean isValidPhoneNumber(String phone) {
        if (phone == null) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }
    
    /**
     * Validates email address format
     */
    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }
    
    /**
     * Validates integer input
     */
    public static Integer parseIntOrNull(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    /**
     * Validates difficulty level (1, 2, or 3)
     */
    public static boolean isValidDifficulty(int difficulty) {
        return difficulty >= 1 && difficulty <= 3;
    }
    
    /**
     * Validates experience level (1, 2, or 3)
     */
    public static boolean isValidExperienceLevel(int level) {
        return level >= 1 && level <= 3;
    }
    
    /**
     * Validates yes/no input
     */
    public static boolean isYes(String input) {
        if (input == null) {
            return false;
        }
        String lower = input.toLowerCase().trim();
        return lower.equals("y") || lower.equals("yes");
    }
    
    /**
     * Validates no input
     */
    public static boolean isNo(String input) {
        if (input == null) {
            return false;
        }
        String lower = input.toLowerCase().trim();
        return lower.equals("n") || lower.equals("no");
    }
    
    /**
     * Checks if string is not empty
     */
    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }
}
