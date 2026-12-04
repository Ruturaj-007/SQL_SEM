package OOPS;

import java.util.Scanner;

class InsufficiendFundsException extends Exception {
    InsufficiendFundsException(String message) {
        super(message);
    }
}

public class Funds_4 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        double balance = 5000;

        System.out.println("Available Balance: " + balance);

        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();

        try {

            if (amount > balance) {
                double required = amount - balance;

                throw new InsufficiendFundsException(
                    "Insufficient Funds!! You need Rs " + required + "more"
                );
            }

            balance = balance - amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: " + balance);

            
        } catch (InsufficiendFundsException e) {
            System.out.println(e.getMessage());
        }

    }
}
