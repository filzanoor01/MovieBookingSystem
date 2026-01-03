package MovieBookingSystem;

public class Movie {
    private int id;
    private String name;
    private String duration;
    private String image;

    public Movie(int id, String name, String duration, String image) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.image = image;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDuration() { return duration; }
    public String getImage() { return image; }

    @Override
    public String toString() {
        return id + ". " + name + " (" + duration + ")";
    }
}

