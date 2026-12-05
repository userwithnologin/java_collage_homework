public class Screening {

    private final int id;
    private Movie movie;
    private String screeningHour;
    private Seat[] seats;
    private static int nextId = 1;

    private static final int DEFAULT_CAPACITY = 10;

    public Screening(Movie movie, String startTime){
        this.movie = movie;
        this.id = nextId++;
        this.screeningHour = startTime;
    }

    //public Screening(Movie movie, String startTime, int capacity){

    //}


}
