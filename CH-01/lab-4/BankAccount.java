public class BankAccount {
    private String accountName;
    private double balance;

    public BankAccount(String accountName, double balance) {
        this.accountName = accountName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println(accountName + " fak ngoen " + amount + " baht");
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println(accountName + " thon ngoen " + amount + " baht mai dai phro ngoen mai phor");
        } else {
            balance -= amount;
            System.out.println(accountName + " thon ngoen " + amount + " baht");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void showBalance() {
        System.out.println(">> yod ngoen khong " + accountName + " = " + balance + " baht");
        System.out.println("---------------------------");
    }
}
