import java.util.Scanner;

// Custom Exception
class InvalidEmailException extends Exception {
    InvalidEmailException(String message) {
        super(message);
    }
}

public class Email_10 {

    static void validateEmail(String email) throws InvalidEmailException {

        if (Character.isDigit(email.charAt(0)) || !email.contains("@")) {
            throw new InvalidEmailException("Invalid email address!");
        }

        System.out.println("Valid email address!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        try {
            validateEmail(email);

        } catch (InvalidEmailException e) {
            System.out.println(e.getMessage());

        } finally {
            System.out.println("Validation process completed.");
        }

        sc.close();
    }
}