public class q10Run {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        account.withdraw(300);
        System.out.println("Balance: " + account.getBalance());

        account.withdraw(1500);
        System.out.println("Balance: " + account.getBalance());
    }
}
