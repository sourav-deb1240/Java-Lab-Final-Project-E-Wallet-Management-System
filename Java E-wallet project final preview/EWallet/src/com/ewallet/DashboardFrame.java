package com.ewallet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DashboardFrame extends JFrame {
    private EWalletService service;
    private Account account;
    private JLabel balanceLabel;

    public DashboardFrame(EWalletService service, Account account) {
        this.service = service;
        this.account = account;
        setTitle("E-Wallet Dashboard");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        balanceLabel = new JLabel("Balance: " + account.getBalance(), SwingConstants.CENTER);
        JButton depositBtn = new JButton("Deposit");
        JButton withdrawBtn = new JButton("Withdraw");
        JButton interestBtn = new JButton("Apply Interest (Savings Only)");
        JButton logoutBtn = new JButton("Logout");

        panel.add(balanceLabel);
        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(interestBtn);
        panel.add(logoutBtn);

        add(panel);

        depositBtn.addActionListener(e -> deposit());
        withdrawBtn.addActionListener(e -> withdraw());
        interestBtn.addActionListener(e -> applyInterest());
        logoutBtn.addActionListener(e -> logout());
    }

    private void deposit() {
        String amtStr = JOptionPane.showInputDialog(this, "Enter deposit amount:");
        try {
            double amt = Double.parseDouble(amtStr);
            account.deposit(amt);
            service.saveAccounts();
            refreshBalance();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid amount!");
        }
    }

    private void withdraw() {
        String amtStr = JOptionPane.showInputDialog(this, "Enter withdraw amount:");
        try {
            double amt = Double.parseDouble(amtStr);
            account.withdraw(amt);
            service.saveAccounts();
            refreshBalance();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void applyInterest() {
        if(account instanceof SavingsAccount) {
            ((SavingsAccount) account).applyInterest();
            service.saveAccounts();
            refreshBalance();
        } else {
            JOptionPane.showMessageDialog(this, "Interest applies only to Savings Accounts!");
        }
    }

    private void logout() {
        new LoginFrame(service).setVisible(true);
        dispose();
    }

    private void refreshBalance() {
        balanceLabel.setText("Balance: " + account.getBalance());
    }
}
