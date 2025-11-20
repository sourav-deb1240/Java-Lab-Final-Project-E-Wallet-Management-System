package com.ewallet;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EWalletService service = new EWalletService();

        System.out.println("===== E-Wallet System (Terminal Version) =====");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Password (8 - 16 characters): ");
        String password = sc.nextLine();

        boolean success = false;

        if (choice == 1) {
            System.out.print("Select Account Type (1. Savings / 2. Business): ");
            int type = sc.nextInt();
            sc.nextLine();

            success = service.register(email, password, type);
        } 
        else if (choice == 2) {
            success = service.login(email, password);
        } 
        else {
            System.out.println("Invalid choice!");
            return;
        }

        if (success && choice == 2) {
            Account account = service.getCurrentAccount();
            int option;

            do {
                System.out.println("\n===== Wallet Menu =====");
                System.out.println("1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Check Balance");
                System.out.println("4. Apply Interest (Savings Only)");
                System.out.println("5. Logout");
                System.out.print("Choose option: ");
                option = sc.nextInt();

                switch (option) {
                    case 1:
                        System.out.print("Enter amount: ");
                        double dep = sc.nextDouble();
                        account.deposit(dep);
                        service.saveAccounts();
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        double with = sc.nextDouble();
                        try {
                            account.withdraw(with);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        service.saveAccounts();
                        break;

                    case 3:
                        System.out.println("Current Balance: " + account.getBalance());
                        break;

                    case 4:
                        if (account instanceof SavingsAccount) {
                            ((SavingsAccount) account).applyInterest();
                            service.saveAccounts();
                        } else {
                            System.out.println("Only for Savings Account.");
                        }
                        break;

                    case 5:
                        System.out.println("Logging out...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            } while (option != 5);
        }

        sc.close();
    }
}
