package MovieBookingSystem.moviebookingSys;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {
    private final JTextField emailField;
    private final JPasswordField passwordField;

    public Main() {
        setTitle("Login");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel emailLabel = new JLabel("Email:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(emailLabel, gbc);

        emailField = new JTextField(15);
        gbc.gridx = 1;
        add(emailField, gbc);

        JLabel passwordLabel = new JLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 1;
        add(passwordLabel, gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        add(passwordField, gbc);

        JButton loginButton = new JButton("Login");
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(loginButton, gbc);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String email = emailField.getText();
                String password = new String(passwordField.getPassword());

                if (!email.isEmpty() && !password.isEmpty()) {
                    dispose(); // close login window

                    // Step 1: Show Popcorn/Welcome Page
                    new MovieBookingSystem.WelcomePage(); // this should open WelcomePage

                    // Step 2: Add delay and open Seat Booking Page

                    javax.swing.Timer timer = new javax.swing.Timer(5000, new ActionListener(){
                        public void actionPerformed(ActionEvent evt) {
                            new MovieBookingSystem.GUI(); // open Seat Booking GUI
                        }
                    });
                    timer.setRepeats(false);
                    timer.start();
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter email and password.");
                }
            }
        });
    }

    public static void main(String[] args) {
        new Main().setVisible(true);
    }
}