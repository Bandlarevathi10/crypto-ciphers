package crypto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CryptoCipherLogin {
    // Hardcoded credentials
    private static final String USERNAME = "user";
    private static final String PASSWORD = "pass123";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createLoginFrame());
    }

    public static void createLoginFrame() {
        JFrame loginFrame = new JFrame("Login - Crypto Cipher");
        loginFrame.setSize(350, 200);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setLayout(new GridLayout(4, 2, 10, 10));

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();
        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();
        JButton loginButton = new JButton("Login");

        loginFrame.add(userLabel);
        loginFrame.add(userField);
        loginFrame.add(passLabel);
        loginFrame.add(passField);
        loginFrame.add(new JLabel());
        loginFrame.add(loginButton);

        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals(USERNAME) && password.equals(PASSWORD)) {
                JOptionPane.showMessageDialog(loginFrame, "Login Successful!");
                loginFrame.dispose();
                CipherMenu.createMenu(); // Go to cipher menu
            } else {
                JOptionPane.showMessageDialog(
                    loginFrame,
                    "Invalid username or password",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        loginFrame.setLocationRelativeTo(null);
        loginFrame.setVisible(true);
    }
}
