package com.ewallet;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegisterFrame extends JFrame {
    private EWalletService service;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JComboBox<String> typeBox;
    private JLabel statusLabel;

    public RegisterFrame(EWalletService service) {
        this.service = service;
        setTitle("E-Wallet Registration");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        emailField = new JTextField();
        passwordField = new JPasswordField();
        typeBox = new JComboBox<>(new String[]{"Savings", "Business"});
        JButton registerButton = new JButton("Register");
        JButton backButton = new JButton("Back to Login");
        statusLabel = new JLabel("", SwingConstants.CENTER);

        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Account Type:"));
        panel.add(typeBox);
        panel.add(registerButton);
        panel.add(backButton);
        panel.add(statusLabel);

        add(panel);

        registerButton.addActionListener(e -> register());
        backButton.addActionListener(e -> backToLogin());
    }

    private void register() {
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        int type = typeBox.getSelectedIndex() + 1; // 1: Savings, 2: Business
        if(service.register(email, password, type)) {
            statusLabel.setText("Registration successful!");
        } else {
            statusLabel.setText("Registration failed. Check email/password.");
        }
    }

    private void backToLogin() {
        new LoginFrame(service).setVisible(true);
        dispose();
    }
}
