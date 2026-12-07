package bank;
public class SavingsAccount  extends Account {
    double interestRate;

    public SavingsAccount(int id, String name, double balance, double rate) {
        super(id, name, balance, "Savings");
        interestRate = rate;
    }

     public void makeWithdrawal(double amount) {
        withdraw(amount);
    }

    public void showDetails() {
        System.out.println("Savings Account");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + getBalance());
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Account Type: " + accountType);
    }
}
