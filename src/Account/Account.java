package Account;

public class Account {

    protected int accountNumber;
    protected double balance;

    public Account(int accountNumber, double balance) {

        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {

        balance = balance + amount;

        System.out.println(amount + " Deposited");
    }

    public void withdraw(double amount) {

        if (balance >= amount) {

            balance = balance - amount;

            System.out.println(amount + " Withdrawn");

        } else {

            System.out.println("Insufficient Balance");
        }
    }

    public void checkBalance() {

        System.out.println("Current Balance : " + balance);
    }
}