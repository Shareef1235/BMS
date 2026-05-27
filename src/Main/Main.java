package Main;
import java.util.Scanner;
import Bank.Bank;
import User.User;
import Account.CurrentAccount;
import Account.SavingsAccount;
import Account.Account;

public class Main 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("*** BANK SYSTEM ***");
        // User Details
        System.out.print("Enter User ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter User Name : ");

        String name = sc.nextLine();

        // Create User Object 
        User user = new User(id, name);
        // Display User
        user.displayUser();

        // Account Type
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");

        System.out.print("Choose Account Type : ");

        int type = sc.nextInt();

        // Account Details
        System.out.print("Enter Account Number : ");

        int accNo = sc.nextInt();

        System.out.print("Enter Initial Balance : ");

        double balance = sc.nextDouble();

        Account acc;

        if (type == 1) {

            acc = new SavingsAccount(accNo, balance);

        } 
        else 
        {

            acc = new CurrentAccount(accNo, balance);
        }

        // Start Bank Menu
        Bank bank = new Bank();

        bank.start(acc);

        sc.close();
    }
}