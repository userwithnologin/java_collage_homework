enum Genre{
    ACTION,
    COMEDY,
    DRAMA,
    HORROR,
    SCIENCE_FICTION,
    HISTORICAL_DRAMA,
    UNKNOWN
}


public class Movie {

    // Fields
    private String title;
    private int duration;
    private Genre genre;
    private final int id;
    public static int nextId = 1;

    // Builders
    public Movie(String title, int duration, Genre genre) {
        this.title = title;
        this.duration = Math.max(90, duration);
        this.genre = genre;
        this.id = nextId++;
    }

    public Movie(String title, int duration) {
        this.title = title;
        this.duration = Math.max(90, duration);
        this.genre = Genre.UNKNOWN;
        this.id = nextId++;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public Genre getGenre() {
        return genre;
    }

    public int getId() { return id; }

    // Setters
    public Movie setDuration(int duration) {
        if (duration > 0) {
            this.duration = duration;
        }
        return this;
    }

    // ToString

    @Override
    public String toString() {
        return  "title = " + title + '\'' +
                ", duration = " + duration +
                ", genre = " + genre;
    }
}
