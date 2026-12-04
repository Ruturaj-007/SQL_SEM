package OOPS;

import java.util.Scanner;

class InvalidEmailException extends Exception {
    InvalidEmailException(String message) {
        super(message);
    }
}

public class EmailValiddation_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter email adress: ");
        String email = sc.nextLine();

        try {
            validateEmail(email);
        } catch (InvalidEmailException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }  
    
    static void validateEmail(String email) throws InvalidEmailException{
        if (Character.isDigit(email.charAt(0)) || !email.contains("@")){
            throw new InvalidEmailException("Invlid email Address");
        }

        System.out.println("Email adress valid!!!");
    }
}
