public class Cinema {

    // Fields
    private String name;
    private Movie[] movies = new Movie[10];
    private int logicalSize;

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
}
