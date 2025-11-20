package com.ewallet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {
    private EWalletService service;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JLabel statusLabel;

    public LoginFrame(EWalletService service) {
        this.service = service;
        setTitle("E-Wallet Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        emailField = new JTextField();
        passwordField = new JPasswordField();
        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");
        statusLabel = new JLabel("", SwingConstants.CENTER);

        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(registerButton);
        panel.add(statusLabel);

        add(panel);

        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e -> openRegister());
    }

    private void login() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        if(service.login(email, password)) {
            Account acc = service.getCurrentAccount();
            new DashboardFrame(service, acc).setVisible(true);
            dispose();
        } else {
            statusLabel.setText("Invalid login or account does not exist.");
        }
    }

    private void openRegister() {
        new RegisterFrame(service).setVisible(true);
        dispose();
    }
}
