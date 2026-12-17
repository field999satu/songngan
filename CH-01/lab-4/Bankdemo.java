public class BankDemo {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("field", 3000);
        BankAccount a2 = new BankAccount("fah", 8000);
        BankAccount a3 = new BankAccount("sudrutiao", 1000);

        a1.deposit(2000);
        a1.withdraw(500);
        a1.showBalance();

        a2.withdraw(3000);
        a2.deposit(1500);
        a2.showBalance();

        a3.withdraw(2500);
        a3.deposit(700);
        a3.showBalance();
    }
}
