package javaapplication7;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginPanal extends JFrame {
    private JPanel mainPanel;
    private JTextField username;
    private JPasswordField password;
    private JButton loginButton;
    private JButton exitButton;

    public LoginPanal() {
        setTitle("Student Registration");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        setContentPane(mainPanel);

        loginButton.addActionListener(e -> {
            String usernameInput = username.getText();
            String passwordInput = new String(password.getPassword());

            if ("admin".equals(usernameInput) && "admin".equals(passwordInput)) {
                this.dispose();
                new StudentsPanel();
            } else {
                JOptionPane.showMessageDialog(mainPanel, "Failed");
            }
        });

        exitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    private void initComponents() {
        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 12, 6, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1.0;

        JLabel titleLabel = new JLabel("Student Registration", JLabel.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0x1E6B7B));
        gbc.gridy = 0;
        mainPanel.add(titleLabel, gbc);

        JLabel userLabel = new JLabel("Username");
        gbc.gridy = 1;
        mainPanel.add(userLabel, gbc);

        username = new JTextField();
        gbc.gridy = 2;
        mainPanel.add(username, gbc);

        JLabel passLabel = new JLabel("Password");
        gbc.gridy = 3;
        mainPanel.add(passLabel, gbc);

        password = new JPasswordField();
        gbc.gridy = 4;
        mainPanel.add(password, gbc);

        loginButton = new JButton("Login");
        loginButton.setBackground(new Color(0x1E6B7B));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        gbc.gridy = 5;
        gbc.insets = new Insets(14, 12, 6, 12);
        mainPanel.add(loginButton, gbc);

        exitButton = new JButton("Exit");
        exitButton.setBackground(new Color(0xA2A2A3));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        gbc.gridy = 6;
        gbc.insets = new Insets(4, 12, 10, 12);
        mainPanel.add(exitButton, gbc);
    }
}