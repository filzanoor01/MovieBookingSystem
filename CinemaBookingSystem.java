package MovieBookingSystem;

import java.sql.*;
import java.util.Scanner;

public class CinemaBookingSystem {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            System.out.println("Welcome to Cinema Booking System!");

            // Show movies
            showMovies(conn);

            // Register customer
            Customer customer = registerCustomer(conn);

            // Login customer
            if (loginCustomer(conn, customer)) {
                // Book seat
                bookSeat(conn, customer);
            } else {
                System.out.println("Login failed. Exiting.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Database error!");
        }
    }

    private static void showMovies(Connection conn) throws SQLException {
        String sql = "SELECT * FROM movies";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\nAvailable Movies:");
        while (rs.next()) {
            System.out.println(rs.getInt("id") + ". " + rs.getString("name") + " (" + rs.getString("duration") + ")");
        }
    }

    private static Customer registerCustomer(Connection conn) throws SQLException {
        System.out.println("\n--- Register ---");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String password = sc.nextLine();

        String insertSql = "INSERT INTO customers (name, email, password) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, password);
        ps.executeUpdate();

        ResultSet keys = ps.getGeneratedKeys();
        int customerId = 0;
        if (keys.next()) {
            customerId = keys.getInt(1);
        }
        System.out.println("Registration successful!");

        return new Customer(customerId, name, email, password);
    }

    private static boolean loginCustomer(Connection conn, Customer customer) throws SQLException {
        System.out.println("\n--- Login ---");
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        String sql = "SELECT * FROM customers WHERE email = ? AND password = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();

        boolean loggedIn = rs.next();

        if (loggedIn) {
            System.out.println("Login successful! Welcome " + rs.getString("name"));
        } else {
            System.out.println("Invalid credentials.");
        }

        return loggedIn;
    }

    private static void bookSeat(Connection conn, Customer customer) throws SQLException {
        System.out.print("\nEnter movie id to book: ");
        int movieId = Integer.parseInt(sc.nextLine());

        // Show available seats
        String seatSql = "SELECT * FROM seats WHERE is_booked = FALSE";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(seatSql);

        System.out.println("Available Seats:");
        while (rs.next()) {
            System.out.println("Seat Number: " + rs.getInt("seat_number") + " (ID: " + rs.getInt("id") + ")");
        }

        System.out.print("Enter seat id to book: ");
        int seatId = Integer.parseInt(sc.nextLine());

        // Check seat availability
        String checkSql = "SELECT is_booked FROM seats WHERE id = ?";
        PreparedStatement psCheck = conn.prepareStatement(checkSql);
        psCheck.setInt(1, seatId);
        ResultSet seatRs = psCheck.executeQuery();

        if (seatRs.next() && !seatRs.getBoolean("is_booked")) {
            // Book seat
            String updateSeatSql = "UPDATE seats SET is_booked = TRUE WHERE id = ?";
            PreparedStatement psUpdate = conn.prepareStatement(updateSeatSql);
            psUpdate.setInt(1, seatId);
            psUpdate.executeUpdate();

            // Insert booking
            String insertBookingSql = "INSERT INTO bookings (customer_id, movie_id, seat_id) VALUES (?, ?, ?)";
            PreparedStatement psBooking = conn.prepareStatement(insertBookingSql);
            psBooking.setInt(1, customer.getId());
            psBooking.setInt(2, movieId);
            psBooking.setInt(3, seatId);
            psBooking.executeUpdate();

            System.out.println("Booking confirmed! Enjoy your movie.");
        } else {
            System.out.println("Sorry, seat is already booked or invalid.");
        }
    }
}
