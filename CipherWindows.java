package crypto;

import javax.swing.*;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Base64;

public class CipherWindows {

    /* ==============================
       CAESAR CIPHER
     ============================== */
    public static void openCaesarWindow() {
        JFrame frame = new JFrame("Caesar Cipher");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(null);

        JLabel inputLabel = new JLabel("Enter text:");
        inputLabel.setBounds(50, 50, 100, 25);
        frame.add(inputLabel);

        JTextField inputField = new JTextField();
        inputField.setBounds(150, 50, 200, 25);
        frame.add(inputField);

        JLabel shiftLabel = new JLabel("Shift:");
        shiftLabel.setBounds(50, 100, 100, 25);
        frame.add(shiftLabel);

        JTextField shiftField = new JTextField();
        shiftField.setBounds(150, 100, 50, 25);
        frame.add(shiftField);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(50, 150, 300, 25);
        frame.add(resultLabel);

        JButton encryptButton = new JButton("Encrypt");
        encryptButton.setBounds(80, 200, 100, 30);
        frame.add(encryptButton);

        JButton decryptButton = new JButton("Decrypt");
        decryptButton.setBounds(200, 200, 100, 30);
        frame.add(decryptButton);

        encryptButton.addActionListener(e -> {
            String text = inputField.getText();
            try {
                int shift = Integer.parseInt(shiftField.getText());
                resultLabel.setText("Result: " + caesarEncrypt(text, shift));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid shift value");
            }
        });

        decryptButton.addActionListener(e -> {
            String text = inputField.getText();
            try {
                int shift = Integer.parseInt(shiftField.getText());
                resultLabel.setText("Result: " + caesarEncrypt(text, 26 - (shift % 26)));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid shift value");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static String caesarEncrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) {
                char base = Character.isUpperCase(c) ? 'A' : 'a';
                result.append((char) ((c - base + shift) % 26 + base));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }


    /* ==============================
       PLAYFAIR CIPHER
     ============================== */
    public static void openPlayfairWindow() {
        JFrame frame = new JFrame("Playfair Cipher");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(null);

        JLabel inputLabel = new JLabel("Enter text:");
        inputLabel.setBounds(50, 50, 100, 25);
        frame.add(inputLabel);

        JTextField inputField = new JTextField();
        inputField.setBounds(150, 50, 200, 25);
        frame.add(inputField);

        JLabel keyLabel = new JLabel("Key:");
        keyLabel.setBounds(50, 100, 100, 25);
        frame.add(keyLabel);

        JTextField keyField = new JTextField();
        keyField.setBounds(150, 100, 200, 25);
        frame.add(keyField);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(50, 150, 300, 25);
        frame.add(resultLabel);

        JButton encryptButton = new JButton("Encrypt");
        encryptButton.setBounds(80, 200, 100, 30);
        frame.add(encryptButton);

        JButton decryptButton = new JButton("Decrypt");
        decryptButton.setBounds(200, 200, 100, 30);
        frame.add(decryptButton);

        encryptButton.addActionListener(e -> {
            resultLabel.setText("Result: " + playfairEncrypt(inputField.getText(), keyField.getText()));
        });

        decryptButton.addActionListener(e -> {
            resultLabel.setText("Result: " + playfairDecrypt(inputField.getText(), keyField.getText()));
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Encryption (same as before)
    private static String playfairEncrypt(String text, String key) {
        return playfairProcess(text, key, true);
    }

    // Decryption
    private static String playfairDecrypt(String text, String key) {
        return playfairProcess(text, key, false);
    }

    private static String playfairProcess(String text, String key, boolean encrypt) {
        text = text.replace("j", "i").replaceAll("\\s+", "").toLowerCase();
        key = key.replaceAll("\\s+", "").toLowerCase();

        String alphabet = "abcdefghiklmnopqrstuvwxyz"; // no 'j'
        StringBuilder matrixKey = new StringBuilder();

        for (char c : (key + alphabet).toCharArray()) {
            if (matrixKey.indexOf(String.valueOf(c)) == -1) {
                matrixKey.append(c);
            }
        }

        char[][] matrix = new char[5][5];
        for (int i = 0; i < 25; i++) {
            matrix[i / 5][i % 5] = matrixKey.charAt(i);
        }

        if (text.length() % 2 != 0) text += "x";

        StringBuilder processed = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i), b = text.charAt(i + 1);
            int[] posA = findPos(matrix, a);
            int[] posB = findPos(matrix, b);

            if (posA[0] == posB[0]) { // same row
                processed.append(matrix[posA[0]][(posA[1] + (encrypt ? 1 : 4)) % 5]);
                processed.append(matrix[posB[0]][(posB[1] + (encrypt ? 1 : 4)) % 5]);
            } else if (posA[1] == posB[1]) { // same column
                processed.append(matrix[(posA[0] + (encrypt ? 1 : 4)) % 5][posA[1]]);
                processed.append(matrix[(posB[0] + (encrypt ? 1 : 4)) % 5][posB[1]]);
            } else { // rectangle swap
                processed.append(matrix[posA[0]][posB[1]]);
                processed.append(matrix[posB[0]][posA[1]]);
            }
        }
        return processed.toString();
    }

    private static int[] findPos(char[][] matrix, char c) {
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                if (matrix[i][j] == c) return new int[]{i, j};
        return null;
    }


    /* ==============================
       RSA CIPHER
     ============================== */
    private static BigInteger rsaN, rsaE, rsaD;

    public static void openRSAWindow() {
        JFrame frame = new JFrame("RSA Cipher");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(null);

        // Generate RSA keys once
        generateRSAKeys();

        JLabel inputLabel = new JLabel("Enter text:");
        inputLabel.setBounds(50, 50, 100, 25);
        frame.add(inputLabel);

        JTextField inputField = new JTextField();
        inputField.setBounds(150, 50, 200, 25);
        frame.add(inputField);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(50, 150, 300, 25);
        frame.add(resultLabel);

        JButton encryptButton = new JButton("Encrypt");
        encryptButton.setBounds(80, 200, 100, 30);
        frame.add(encryptButton);

        JButton decryptButton = new JButton("Decrypt");
        decryptButton.setBounds(200, 200, 100, 30);
        frame.add(decryptButton);

        encryptButton.addActionListener(e -> {
            String text = inputField.getText();
            BigInteger message = new BigInteger(text.getBytes());
            BigInteger cipher = message.modPow(rsaE, rsaN);
            resultLabel.setText("Result: " + cipher.toString());
        });

        decryptButton.addActionListener(e -> {
            try {
                BigInteger cipher = new BigInteger(inputField.getText());
                BigInteger message = cipher.modPow(rsaD, rsaN);
                resultLabel.setText("Result: " + new String(message.toByteArray()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Enter numeric ciphertext for decryption!");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void generateRSAKeys() {
        SecureRandom random = new SecureRandom();
        BigInteger p = BigInteger.probablePrime(16, random);
        BigInteger q = BigInteger.probablePrime(16, random);
        rsaN = p.multiply(q);
        BigInteger phi = (p.subtract(BigInteger.ONE)).multiply(q.subtract(BigInteger.ONE));
        rsaE = BigInteger.valueOf(65537);
        rsaD = rsaE.modInverse(phi);
    }


    /* ==============================
       REINFORCE CIPHER (Toy)
     ============================== */
    public static void openReinforceWindow() {
        JFrame frame = new JFrame("Reinforce Cipher");
        frame.setSize(400, 350);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(null);

        JLabel inputLabel = new JLabel("Enter text:");
        inputLabel.setBounds(50, 50, 100, 25);
        frame.add(inputLabel);

        JTextField inputField = new JTextField();
        inputField.setBounds(150, 50, 200, 25);
        frame.add(inputField);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(50, 150, 300, 25);
        frame.add(resultLabel);

        JButton encryptButton = new JButton("Encrypt");
        encryptButton.setBounds(80, 200, 100, 30);
        frame.add(encryptButton);

        JButton decryptButton = new JButton("Decrypt");
        decryptButton.setBounds(200, 200, 100, 30);
        frame.add(decryptButton);

        encryptButton.addActionListener(e -> {
            String text = inputField.getText();
            resultLabel.setText("Result: " + reinforceEncrypt(text));
        });

        decryptButton.addActionListener(e -> {
            try {
                resultLabel.setText("Result: " + reinforceDecrypt(inputField.getText()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid ciphertext!");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static String reinforceEncrypt(String text) {
        String reversed = new StringBuilder(text).reverse().toString();
        String caesar = caesarEncrypt(reversed, 3);
        return Base64.getEncoder().encodeToString(caesar.getBytes());
    }

    private static String reinforceDecrypt(String text) {
        String decoded = new String(Base64.getDecoder().decode(text));
        return new StringBuilder(caesarEncrypt(decoded, 23)).reverse().toString(); // reverse Caesar and reverse text
    }
}
