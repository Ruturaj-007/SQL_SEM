// most imp assn opps entire folder 

package OOPS;

import java.util.Scanner;

class Bank {
    String cust_name;
    int ac_no;
    double balance;

    Bank(String name, int ac, double bal) {
        cust_name = name;
        ac = ac_no;
        balance = bal;
    }

    void deposit(double amount) {
        if (amount > balance) {
            System.out.println("Low balance !!");
        }

        balance = balance + amount;
        System.out.println("Amount deposited: " + amount);
        System.out.println("Current balance: " + balance);
    }
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
            System.out.println("Current balance: " + balance);
        }
        
        else {
            System.out.println("Insufficient balance!");
        }
    }
}

public class Bank_1 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        System.out.print("Enter account number: ");
        int ac = sc.nextInt();

        System.out.print("Enter initial balance: ");
        double bal = sc.nextDouble();

        Bank b = new Bank(name, ac, bal);

        System.out.println("Enter deposit amt");
        double d = sc.nextDouble();
        b.deposit(d);
        
        System.out.println("Enter withdraw amt");
        double w = sc.nextDouble();
        b.withdraw(w);
    }
}
