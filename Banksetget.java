class BankAccount {
    private int accountnumber;
    private double balance;

    public BankAccount(int accountnumber, double initialBalance) {
        this.accountnumber = accountnumber;
        this.balance = initialBalance;

    }

    public double getBalance() {
        return balance;
    }

    void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            setBalance(balance + amount);
            System.out.println("Deposited: " + amount);

        } else {
            System.out.println("invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            setBalance(balance - amount);
            System.out.println("withdrawn: " + amount);

        } else {
            System.out.println("invalid or insufficent balance");
        }
    }

    public void dispolay() {
        System.out.println("Account number: " + accountnumber);
        System.out.println("Current balance: " + getBalance());
    }
}

public class Banksetget {
    public static void main(String[] args) {
        ;
        BankAccount acc = new BankAccount(12344, 1000);
        acc.dispolay();
        acc.deposit(500);
        acc.withdraw(200);
        acc.withdraw(1100);
        System.out.println("final balnce: " + acc.getBalance());

    }

}
