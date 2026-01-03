package MovieBookingSystem;

import javax.swing.*;
import java.awt.*;

public class ConfirmationPage extends JFrame {
    public ConfirmationPage(String name, String movie) {
        setTitle("Booking Confirmation");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel thankYouLabel = new JLabel("🎉 Thank you for booking!");
        thankYouLabel.setBounds(100, 20, 250, 30);
        thankYouLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(thankYouLabel);

        JTextArea details = new JTextArea();
        details.setBounds(70, 70, 250, 60);
        details.setEditable(false);
        details.setText("Name: " + name + "\nMovie: " + movie);
        add(details);

        JButton exitButton = new JButton("Exit");
        exitButton.setBounds(150, 150, 80, 30);
        add(exitButton);

        exitButton.addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}
