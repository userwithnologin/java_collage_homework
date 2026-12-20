import java.util.Arrays;

public class Screening {

    // Fields
    private final int id;
    private Movie movie;
    private String screeningHour;
    private Seat[] seats;
    private static int nextId = 1;
    private static final int DEFAULT_CAPACITY = 10;


    // Constructors
    public Screening(Movie movie, String startTime, int capacity){
        this.id = nextId++;
        this.movie = movie;
        this.screeningHour = startTime;
        this.seats = setSeats(capacity);
    }

    public Screening(Movie movie, String startTime){
        this(movie, startTime, DEFAULT_CAPACITY);
    }

    // Initializers
    private Seat[] initSeats(int capacity){
        if (capacity<=0){
            return new Seat[DEFAULT_CAPACITY];
        }
        return new Seat[capacity];
    }

    // Setters
    private Seat[] setSeats(int capacity){
        Seat[] tamp_seats = initSeats(capacity);
        for (int i = 0; i < tamp_seats.length; i++) {
            tamp_seats[i] = new Seat(i+1);
        }
        return tamp_seats;
    }

    // Getters
    public Movie getMovie(){
        return movie;
    }

    public int getId(){
        return id;
    }

    public String getStartTime(){
        return screeningHour;
    }

    public int getAvailableSeats(){
        int countAvailableSeats = 0;
        for (int i = 0; i < seats.length; i++) {
            if (seats[i].isReserved()){
                countAvailableSeats++;
            }
        }
        return countAvailableSeats;
    }

    // Methods
    public boolean reserveSeat(int number){
        if (number>seats.length){
            return false;
        }
        return seats[number].reserve();
    }

    public boolean cancelReservation(int number){
        if (number>seats.length){
            return false;
        }
        return seats[number].cancelReservation();
    }

    public boolean isFull(){
        return getAvailableSeats()==seats.length;
    }

    public void printSeats(){
        for (Seat seat : seats){
            System.out.println(seat.getNumber() + ":" + seat.isReserved());
        }
    }

    @Override
    public String toString() {
        return "id=" + id +
                ", movie: \"" + movie.getTitle() +
                "\", screeningHour: '" + screeningHour +
                "', seats available: " + this.getAvailableSeats() +
                '/' + seats.length;
    }
}
