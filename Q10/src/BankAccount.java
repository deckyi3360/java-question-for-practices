public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public void withdraw(double atm) {
        if (atm > 0 && atm <= balance) {
            balance -= atm;
            System.out.println("Money withdrawn successfully.");
        } else {
            System.out.println("Withdrawal rejected.");
        }
    }
}