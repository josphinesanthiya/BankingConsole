package main;

import java.util.Scanner;

import model.Account;
import service.BankService;

public class BankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService bank = new BankService();

        while (true) {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    Account account =
                            new Account(accNo, name, balance);

                    bank.createAccount(account);

                    break;

                case 2:

                    System.out.print("Enter Account Number: ");
                    int depositAccNo = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    bank.deposit(depositAccNo, depositAmount);

                    break;

                case 3:

                    System.out.print("Enter Account Number: ");
                    int withdrawAccNo = sc.nextInt();

                    System.out.print("Enter Withdraw Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    bank.withdraw(withdrawAccNo, withdrawAmount);

                    break;

                case 4:

                    System.out.print("Enter Account Number: ");
                    int balanceAccNo = sc.nextInt();

                    bank.checkBalance(balanceAccNo);

                    break;

                case 5:

                    System.out.println("Thank you for using Banking System!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
