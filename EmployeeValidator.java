import java.util.regex.Pattern;

public class EmployeeValidator {

    
    private static final String NAME_REGEX = "^[a-zA-Z\\s]+$";
    private static final String ID_REGEX = "^[a-zA-Z]{2,3}-\\d{4,6}$";
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    private static final String PHONE_REGEX = "^(\\+|0|91)?[6-9]\\d{9}$";

    /**
     * Validates an input string against a given regex pattern.
     * @param input The string to validate.
     * @param regex The regular expression pattern.
     * @return true if the input matches the pattern, false otherwise.
     */
    public static boolean validate(String input, String regex) {
        if (input == null) {
            return false;
        }
        
        return Pattern.matches(regex, input);
    }

    public static void main(String[] args) {
        String name1 = "John Doe";
        String name2 = "John Doe123";
        String empId1 = "HR-12345";
        String empId2 = "E-54321"; 
        String email1 = "john.doe@example.com";
        String email2 = "john.doe@example"; 
        String phone1 = "+919876543210";
        String phone2 = "12345"; 
        System.out.println("Validating Names:");
        System.out.println(name1 + " is valid: " + validate(name1, NAME_REGEX));
        System.out.println(name2 + " is valid: " + validate(name2, NAME_REGEX));

        System.out.println("\nValidating Employee IDs:");
        System.out.println(empId1 + " is valid: " + validate(empId1, ID_REGEX));
        System.out.println(empId2 + " is valid: " + validate(empId2, ID_REGEX));

        System.out.println("\nValidating Emails:");
        System.out.println(email1 + " is valid: " + validate(email1, EMAIL_REGEX));
        System.out.println(email2 + " is valid: " + validate(email2, EMAIL_REGEX));

        System.out.println("\nValidating Phone Numbers:");
        System.out.println(phone1 + " is valid: " + validate(phone1, PHONE_REGEX));
        System.out.println(phone2 + " is valid: " + validate(phone2, PHONE_REGEX));
    }
}
