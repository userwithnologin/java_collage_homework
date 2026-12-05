public class main_movies {
    void main(){
        Cinema cinema =  new Cinema();
        Movie movie1 = new Movie("Schindler's List", 375, Genre.HISTORICAL_DRAMA);
        Movie movie2 = new Movie("avengers ", 143, Genre.ACTION);
        Movie movie3 = new Movie("matrix", 135);
        Movie movie4 = new Movie("superman", 375, Genre.ACTION);

        cinema.addMovie(movie1);
        cinema.addMovie(movie2);
        cinema.addMovie(movie3);
        cinema.addMovie(movie4);

        cinema.printMovies();
        cinema.printMovies("ACTION");
        System.out.printf("the average movie duration at this cinema is: %d", cinema.getAverageDuration());

        Movie temp_movie =  cinema.findMovie("matrix");
        if (temp_movie!=null){
            temp_movie.setDuration(136);
            temp_movie.toString();
        }

        int duration_before = movie1.getDuration();
        movie1.setDuration(-10);
        if (duration_before==movie1.getDuration()){
            System.out.println("the duration didn't change");
        }
        else{
            System.out.println("the duration changed");
        }

        movie1.setDuration(123);
        if (cinema.findMovie(movie1.getTitle()).getDuration()==movie1.getDuration()){
            System.out.println("tha change in the original variable affects the movie stored at the cinema");
            System.out.println("yes effect");
        }
        else {
            System.out.println("tha change in the original variable doesn't affects the movie stored at the cinema");
            System.out.println("no effect");
        }
        // the change in the original affected the movie in the cinema class because the one in the class
        // stores only the pointer to the original variable.
    }
}
