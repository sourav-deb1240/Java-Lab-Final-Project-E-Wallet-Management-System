package com.ewallet;

public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String name, String accNo, double balance, double interestRate) {
        super(name, accNo, balance);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = getBalance() * (interestRate / 100);
        deposit(interest);
        System.out.println("Interest applied: " + interest);
    }

    @Override
    public void displayAccountType() {
        System.out.println("This is a Savings Account.");
    }
}
