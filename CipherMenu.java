package crypto;

import javax.swing.*;
import java.awt.*;

public class CipherMenu {

    public static void createMenu() {
        JFrame menuFrame = new JFrame("Cipher Menu");
        menuFrame.setSize(400, 300);
        menuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menuFrame.setLayout(new GridLayout(5, 1, 10, 10));

        JButton caesarButton = new JButton("Caesar Cipher");
        JButton playfairButton = new JButton("Playfair Cipher");
        JButton rsaButton = new JButton("RSA Cipher");
        JButton reinforceButton = new JButton("Reinforce Cipher");
        JButton exitButton = new JButton("Exit");

        menuFrame.add(caesarButton);
        menuFrame.add(playfairButton);
        menuFrame.add(rsaButton);
        menuFrame.add(reinforceButton);
        menuFrame.add(exitButton);

        // 🔹 Button Actions
        caesarButton.addActionListener(e -> CipherWindows.openCaesarWindow());
        playfairButton.addActionListener(e -> CipherWindows.openPlayfairWindow());
        rsaButton.addActionListener(e -> CipherWindows.openRSAWindow());
        reinforceButton.addActionListener(e -> CipherWindows.openReinforceWindow());

        // TODO: Reinforce Cipher (if you create one in CipherWindows)
        reinforceButton.addActionListener(e -> 
            JOptionPane.showMessageDialog(menuFrame, "Reinforce Cipher not implemented yet!")
        );

        exitButton.addActionListener(e -> System.exit(0));

        menuFrame.setLocationRelativeTo(null);
        menuFrame.setVisible(true);
    }
}
