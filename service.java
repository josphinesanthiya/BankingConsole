package service;

import java.util.ArrayList;
import model.Account;

public class BankService {

    ArrayList<Account> accounts = new ArrayList<>();

    // Create Account
    public void createAccount(Account account) {

        for (Account a : accounts) {

            if (a.getAccountNumber() == account.getAccountNumber()) {
                System.out.println("Account already exists!");
                return;
            }
        }

        accounts.add(account);
        System.out.println("Account Created Successfully!");
    }

    // Deposit
    public void deposit(int accountNumber, double amount) {

        for (Account a : accounts) {

            if (a.getAccountNumber() == accountNumber) {

                if (amount > 0) {
                    a.setBalance(a.getBalance() + amount);
                    System.out.println("Amount Deposited Successfully!");
                    System.out.println("Current Balance: " + a.getBalance());
                } else {
                    System.out.println("Invalid Amount!");
                }

                return;
            }
        }

        System.out.println("Account Not Found!");
    }

    // Withdraw
    public void withdraw(int accountNumber, double amount) {

        for (Account a : accounts) {

            if (a.getAccountNumber() == accountNumber) {

                if (amount <= 0) {
                    System.out.println("Invalid Amount!");
                } else if (amount > a.getBalance()) {
                    System.out.println("Insufficient Balance!");
                } else {
                    a.setBalance(a.getBalance() - amount);
                    System.out.println("Amount Withdrawn Successfully!");
                    System.out.println("Current Balance: " + a.getBalance());
                }

                return;
            }
        }

        System.out.println("Account Not Found!");
    }

    // Check Balance
    public void checkBalance(int accountNumber) {

        for (Account a : accounts) {

            if (a.getAccountNumber() == accountNumber) {

                System.out.println("Account Holder: "
                        + a.getAccountHolderName());

                System.out.println("Account Number: "
                        + a.getAccountNumber());

                System.out.println("Balance: "
                        + a.getBalance());

                return;
            }
        }

        System.out.println("Account Not Found!");
    }
}
