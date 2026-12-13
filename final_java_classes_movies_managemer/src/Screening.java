public class Screening {

    private final int id;
    private Movie movie;
    private String screeningHour;
    private Seat[] seats;
    private static int nextId = 1;

    private static final int DEFAULT_CAPACITY = 10;


    public Screening(Movie movie, String startTime){
        this.id = nextId++;
        this.movie = movie;
        this.screeningHour = startTime;
        this.seats = new Seat[DEFAULT_CAPACITY];
    }

    public Screening(Movie movie, String startTime, int capacity){
        this.id = nextId++;
        this.seats = new Seat[DEFAULT_CAPACITY];
    }


    /*
    public static class Builder {
        private int id;
        private Movie movie;
        private String screeningHour;
        private Seat[] seats;
        private static int nextId = 1;

        public Builder setMovie(Movie movie) {
            this.movie = movie;
            return this;
        }

        public Builder setScreeningHour(String screeningHour) {
            this.screeningHour = screeningHour;
            return this;
        }

        public Builder setSeat(Seat[] seats) {
            this.seats = seats;
            return this;
        }

        public Screening build() {
            return new Screening(this);
        }
    }
    */

}
