package com.ewallet;

public class BusinessAccount extends Account {
    private double transactionFee;

    public BusinessAccount(String name, String accNo, double balance, double fee) {
        super(name, accNo, balance);
        this.transactionFee = fee;
    }

    @Override
    public void withdraw(double amount) throws Exception {
        double total = amount + transactionFee;
        super.withdraw(total);
        System.out.println("Transaction fee applied: " + transactionFee);
    }

    @Override
    public void displayAccountType() {
        System.out.println("This is a Business Account.");
    }
}
