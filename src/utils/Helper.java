package utils;

public class Helper {
    // Utility method to reverse a string
    public static String reverseString(String input) {
        return new StringBuilder(input).reverse().toString();
    }

    // Utility method to check if a string is null or empty
    public static boolean isNullOrEmpty(String input) {
        return input == null || input.isEmpty();
    }

    // Utility method to validate an email format
    public static boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        return email != null && email.matches(emailRegex);
    }
}