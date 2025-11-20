package com.ewallet;

import java.io.*;
import java.util.*;
import java.util.regex.*;

public class EWalletService {
    private static final String FILE_NAME = "accounts.txt";
    private List<Account> accounts = new ArrayList<>();
    private Account currentAccount;

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final String PASSWORD_REGEX = "^[A-Za-z0-9@#$%^&+=!]{8,16}$";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);

    public EWalletService() {
        loadAccounts();
    }

    public boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }

    public boolean isValidPassword(String password) {
        return PASSWORD_PATTERN.matcher(password).matches();
    }

    public boolean register(String email, String password, int type) {
        if (!isValidEmail(email)) {
            System.out.println("Invalid email format.");
            return false;
        }

        if (!isValidPassword(password)) {
            System.out.println("Password must be 8-16 characters long.");
            return false;
        }

        for (Account acc : accounts) {
            if (acc.getName().equals(email)) {
                System.out.println("Account already exists!");
                return false;
            }
        }

        Account newAcc;
        String accNo = "ACC" + (1000 + accounts.size());

        if (type == 1)
            newAcc = new SavingsAccount(email, accNo, 0.0, 5.0);
        else
            newAcc = new BusinessAccount(email, accNo, 0.0, 10.0);

        accounts.add(newAcc);
        saveAccounts();

        System.out.println("Registration successful! Your Account No: " + accNo);
        return true;
    }

    public boolean login(String email, String password) {
        if (!isValidEmail(email) || !isValidPassword(password)) {
            System.out.println("Invalid login format.");
            return false;
        }

        for (Account acc : accounts) {
            if (acc.getName().equals(email)) {
                currentAccount = acc;
                System.out.println("Login successful! Welcome " + acc.getName());
                acc.displayAccountType();
                return true;
            }
        }

        System.out.println("No account found. Please register.");
        return false;
    }

    public Account getCurrentAccount() {
        return currentAccount;
    }

    public void saveAccounts() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts.");
        }
    }

    @SuppressWarnings("unchecked")
    public void loadAccounts() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
                accounts = (List<Account>) in.readObject();
            } catch (Exception e) {
                System.out.println("Error loading accounts.");
            }
        }
    }
}
