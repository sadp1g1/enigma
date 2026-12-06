package com.sadp1g1.enigma.ui;

import javax.swing.*;
import java.awt.*;

public class Menu extends JFrame {

    Menu() {
        super("Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 800);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout());

        // Title, subtitle and description
        JLabel text = new JLabel("<html><table>"
                + "<tr><td align='center' style='font-family:Serif; font-size:51pt; font-weight:bold'>ENIGMA</td></tr>"
                + "<tr><td align='center' style='font-family:Serif; font-size:28pt; font-style:italic'>The Cipher Machine That Shaped History</td></tr>"
                + "<tr><td align='center' style='font-size:16pt'><br>"
                + "Step into the world of secret codes. This program recreates the legendary<br>"
                + "Enigma machine used during World War II. Set the rotors, type your message,<br>"
                + "and watch it turn into an unbreakable cipher, or so the Germans thought."
                + "</td></tr>"
                + "</table></html>", SwingConstants.CENTER);
        text.setForeground(Theme.INK);
        text.setBorder(BorderFactory.createEmptyBorder(60, 0, 0, 0));
        add(text, BorderLayout.NORTH);

        // Picture of the rotors
        ImageIcon rotorsIcon = new ImageIcon(getClass().getResource("/image/enigma_rotors.png"));
        JLabel rotors = new JLabel(rotorsIcon);
        rotors.setVerticalAlignment(SwingConstants.TOP);
        add(rotors, BorderLayout.CENTER);

        // Buttons: the main one is filled, the second one is only outlined
        JButton aboutButton = new StyledButton("About Enigma", true);
        aboutButton.addActionListener(e -> new AboutEnigma().setVisible(true));

        JButton machineButton = new StyledButton("Open the machine", true);
        machineButton.addActionListener(e -> new EnigmaWindow().setVisible(true));

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));
        bottom.add(aboutButton);
        bottom.add(machineButton);
        add(bottom, BorderLayout.SOUTH);
    }
}