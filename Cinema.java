package MovieBookingSystem;

import java.util.ArrayList;
import java.util.List;

public class Cinema {
    private List<String> movies;

    public Cinema() {
        movies = new ArrayList<>();
        movies.add("Avengers: Endgame");
        movies.add("Inception");
        movies.add("Interstellar");
    }

    public List<String> getMovies() {
        return movies;
    }
}

