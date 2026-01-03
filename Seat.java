package MovieBookingSystem;

public class Seat {
    private int id;
    private int seatNumber;
    private boolean isBooked;

    public Seat(int id, int seatNumber, boolean isBooked) {
        this.id = id;
        this.seatNumber = seatNumber;
        this.isBooked = isBooked;
    }

    public int getId() { return id; }
    public int getSeatNumber() { return seatNumber; }
    public boolean isBooked() { return isBooked; }

    public void setBooked(boolean booked) { isBooked = booked; }

    @Override
    public String toString() {
        return "Seat " + seatNumber + (isBooked ? " (Booked)" : " (Available)");
    }
}

