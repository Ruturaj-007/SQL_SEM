import java.util.Scanner;

class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}

public class InavlidAge_4 {
    public static void main(String[] args) {

        System.out.println("Enter ur age : ");
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();

        try {
            if (age < 18) {
                throw new InvalidAgeException("You must be 18 or above!!");
            }

            System.out.println("You're eligible");
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }

        sc.close();        
    }
}
