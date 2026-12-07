package bank;

public abstract class Account {
    int id;
    private double balance;
    protected String accountType;
    public String name;

    public Account(int id, String name,
                   double balance, String accountType) {

        this.id = id;
        this.name = name;
        this.balance = balance;
        this.accountType = accountType;
    }

    public void deposit(int amount) {
        if (amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient funds!!");
        }
    }

    public double getBalance() {
        return balance;
    }

    public abstract void showDetails();
}