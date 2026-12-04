import java.util.Scanner;

// Custom Exception
class InsufficientFundsException extends Exception {
    InsufficientFundsException(String message) {
        super(message);
    }
}

public class BankAccount_9 {

    static void withdraw(int balance, int amount) throws InsufficientFundsException {

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient balance! Cannot withdraw money.");
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful!");
        System.out.println("Remaining balance: " + balance);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 5000;

        System.out.print("Enter withdrawal amount: ");
        int amount = sc.nextInt();

        try {
            withdraw(balance, amount);

        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}