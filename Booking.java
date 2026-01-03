
package MovieBookingSystem;

public class Booking {
    private String name;
    private String movie;
    private String seat;

    public Booking(String name, String movie, String seat) {
        this.name = name;
        this.movie = movie;
        this.seat = seat;
    }

    @Override
    public String toString() {
        return "👤 " + name + " | 🎬 " + movie + " | 🪑 Seat: " + seat;
    }
}
