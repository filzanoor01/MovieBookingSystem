package MovieBookingSystem;

import javax.swing.*;
import java.awt.*;

public class WelcomePage extends JFrame {

    public WelcomePage() {
        setTitle("Welcome to Cinema Booking System");
        setSize(600, 424);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Load background image
        ImageIcon bgIcon = loadIcon("cinema-with-popcorn-box.jpg", 600, 424);
        JLabel backgroundLabel = new JLabel(bgIcon);
        setContentPane(backgroundLabel);

        // Use GridBagLayout to place components over background
        setLayout(new GridBagLayout());

        // Title label
        JLabel titleLabel = new JLabel(" Welcome to Cinema Booking System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.black);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Load ticket icon for button
        ImageIcon ticketIcon = loadIcon("/MovieBookingSystem/ticket.png", 32, 32);

        // Start Booking button with icon and black text
        JButton startButton = new JButton("Start Booking", ticketIcon);
        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        startButton.setForeground(Color.BLACK);
        startButton.setFocusPainted(false);

        startButton.addActionListener(e -> {
            new GUI();  // Replace with your actual GUI class
            dispose();  // Close welcome page
        });

        // Layout constraints
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(titleLabel, gbc);

        gbc.gridy = 1;
        add(startButton, gbc);

        setVisible(true);
    }

    private ImageIcon loadIcon(String path, int width, int height) {
        try {
            java.net.URL imgURL = getClass().getResource(path);
            if (imgURL != null) {
                ImageIcon icon = new ImageIcon(imgURL);
                Image img = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
                return new ImageIcon(img);
            } else {
                System.err.println("Could not find file: " + path);
                return null;
            }
        } catch (Exception e) {
            System.err.println("Error loading icon: " + path);
            return null;
        }
    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(WelcomePage::new);
    }
}
