package MovieBookingSystem;

import java.util.HashMap;
import java.util.Map;

public class CinemaManager {
    private final String[] movies = { "Avengers", "Inception", "Interstellar" };
    private final Map<String, boolean[]> movieSeats = new HashMap<>();
    private String currentMovie;

    public CinemaManager() {
        for (String movie : movies) {
            movieSeats.put(movie, new boolean[25]); // Each movie has 25 seats
        }
        currentMovie = movies[0];
    }

    public String[] getMovies() {
        return movies;
    }

    public void setCurrentMovie(String movie) {
        currentMovie = movie;
    }

    public boolean isSeatAvailable(int seatNumber) {
        return !movieSeats.get(currentMovie)[seatNumber];
    }

    public boolean bookSeat(int seatNumber) {
        if (isSeatAvailable(seatNumber)) {
            movieSeats.get(currentMovie)[seatNumber] = true;
            return true;
        }
        return false;
    }

    public boolean[] getCurrentSeats() {
        return movieSeats.get(currentMovie);
    }
}
