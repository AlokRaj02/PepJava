package Oops;

import java.util.ArrayList;

public class BankManager {

    public static void main(String[] args) {

        // Polymorphism: Parent reference holding child objects
        ArrayList<BankAccount> accounts = new ArrayList<>();

        SavingsAccount savings = new SavingsAccount("101", "Alok Raj", 0.02);
        CheckingAccount checking = new CheckingAccount("102", "Rahul Sharma", 500);

        accounts.add(savings);
        accounts.add(checking);

        System.out.println("---- Initial Account Details ----");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }

        System.out.println("\n---- Transactions ----");
        savings.deposit(200);
        checking.withdraw(100);

        savings.applyInterest();

        System.out.println("\n---- Final Account Details ----");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }
}