package MovieBookingSystem;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GUI extends JFrame {
    private JComboBox<String> movieList;
    private JTextField nameField;
    private JTextArea outputArea;
    private JButton[][] seatButtons = new JButton[5][5];
    private ArrayList<Booking> bookings = new ArrayList<>();

    public GUI() {
        setTitle("🎬 Cinema Booking System");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔝 Top Panel: Name and Movie
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.setBorder(BorderFactory.createTitledBorder("Customer Details"));

        topPanel.add(new JLabel("Your Name:"));
        nameField = new JTextField(10);
        topPanel.add(nameField);

        topPanel.add(new JLabel("Select Movie:"));
        movieList = new JComboBox<>(new String[]{
                "Inception (2h 28m)",
                "Avengers: Endgame (3h 2m)",
                "Interstellar (2h 49m)",
                "The Batman (2h 56m)",
                "Joker (2h 2m)",
                "Dune (2h 35m)",
                "Frozen II (1h 43m)",
               "Spider-Man: No Way Home (2h 28m)"
        });
        topPanel.add(movieList);

        add(topPanel, BorderLayout.NORTH);

        // 🪑 Center Panel: Seats
        JPanel centerPanel = new JPanel(new GridLayout(5, 5, 5, 5));
        centerPanel.setBorder(BorderFactory.createTitledBorder("Select Seat"));

        for (int i = 0; i < seatButtons.length; i++) {
            for (int j = 0; j < seatButtons[i].length; j++) {
                JButton btn = new JButton((char) ('A' + i) + String.valueOf(j + 1));
                btn.setBackground(Color.LIGHT_GRAY);

                final JButton seatBtn = btn;
                seatBtn.addActionListener(e -> {
                    String name = nameField.getText().trim();
                    String movie = (String) movieList.getSelectedItem();
                    String seat = seatBtn.getText();

                    if (name.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "⚠ Please enter your name.");
                        return;
                    }

                    // Booking logic
                    seatBtn.setBackground(Color.RED);
                    seatBtn.setEnabled(false);

                    Booking booking = new Booking(name, movie, seat);
                    bookings.add(booking);

                    outputArea.append(booking.toString() + "\n");

                    nameField.setText(""); // Clear name for next user
                });

                seatButtons[i][j] = seatBtn;
                centerPanel.add(seatBtn);
            }
        }

        add(centerPanel, BorderLayout.CENTER);

        // 📋 Bottom Panel: Booking Summary + Reset
        JPanel bottomPanel = new JPanel(new BorderLayout());

        outputArea = new JTextArea(7, 20);
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createTitledBorder("Booking Summary"));

        bottomPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        JButton resetButton = new JButton("Reset All");
        resetButton.addActionListener(e -> resetSystem());
        bottomPanel.add(resetButton, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        setLocationRelativeTo(null); // Center screen
        setVisible(true); // GUI shown only once here
    }

    private void resetSystem() {
        nameField.setText("");
        movieList.setSelectedIndex(0);
        outputArea.setText("");
        bookings.clear();

        for (int i = 0; i < seatButtons.length; i++) {
            for (int j = 0; j < seatButtons[i].length; j++) {
                seatButtons[i][j].setEnabled(true);
                seatButtons[i][j].setBackground(Color.LIGHT_GRAY);
            }
        }
    }
}
