public class Cinema {

    // Fields
    private String name;
    private Movie[] movies = new Movie[10];
    private int logicalSize;
    private Screening[] screenings = new Screening[20];

    // Builders




    // Additional functions
    boolean addMovie(Movie movie) {
        if (logicalSize == movies.length) {
            return false;
        }

        if (movie == null) {
            return false;
        }

        movies[logicalSize++] = movie;
        return true;
    }

    Movie findMovie(String title) {
        for (Movie movie : movies) {
            if (movie.getTitle().equalsIgnoreCase(title)) {
                return movie;
            }
        }
        return null;
    }

    public void printMovies() {
        for (Movie movie : movies) {
            System.out.println(movie.toString());
        }
    }

    public void printMovies(String genre){
        for (Movie movie : movies) {
            if (movie.getGenre().name().equalsIgnoreCase(genre)) {
                System.out.println(movie.toString());
            }
        }
    }

    public double getAverageDuration() {
        double total = 0;
        for (Movie movie : movies) {
            total += movie.getDuration();
        }
        return total / logicalSize;
    }

    public boolean addScreening(Screening screening){
        if (findMovie(screening.getMovie().getTitle())==null){
            return false;
        }
        if (findScreening(screening.getId())!=null){
            return false;

        }
        for (int i = 0; i < screenings.length; i++) {
            if (screenings[i]==null){
                screenings[i] = new Screening(screening.getMovie(), screening.getStartTime(), screening.getAvailableSeats());
                return true;
            }
        }
        return false;
    }

    public Screening findScreening(int id){
        for (Screening screening : screenings){
            if (screening.getId() == id){
                return screening;
            }
        }
        return null;
    }

    public void printScreenings(){
        for (Screening screening : screenings){
            if (screening==null){
                return;
            }
            screening.toString();
        }
    }

    public void printScreenings(Movie movie){
        if (movie == null){
            return;
        }
        for (Screening screening : screenings){
            if (screening==null){
                return;
            }
            if (screening.getMovie()==movie){
                screening.toString();
            }
        }
    }

    public boolean removeMovie(int id){
        for (int i = 0; i < movies.length; i++){
            if (movies[i]!=null && movies[i].getId()==id){
                movies[i] = null;
                return true;
            }
        }
        return false;
    }
}
