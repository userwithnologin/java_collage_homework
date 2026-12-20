public class main_movies {
    public static void main(String[] args){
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

        Screening screening1 = new Screening(movie1, "10:00", 5);
        Screening screening2 = new Screening(movie1, "10:30");
        Screening screening3 = new Screening(movie2, "11:00", 8);
        cinema.addScreening(screening1);
        cinema.addScreening(screening2);
        cinema.addScreening(screening3);

        screening1.reserveSeat(1);
        System.out.println(screening1.reserveSeat(1));
        System.out.println(screening2.reserveSeat(1));

        System.out.println(screening2.reserveSeat(0));
        System.out.println(screening2.reserveSeat(120));
        System.out.println(screening2.cancelReservation(1));
        System.out.println(screening2.cancelReservation(1));
        System.out.println("there are: " + screening2.getAvailableSeats() + " seats left");

        Screening tempScreening = cinema.findScreening(1);
        tempScreening.toString();
        tempScreening.printSeats();

        screening1.getMovie().setDuration(123);
        System.out.println(screening2.getMovie().getDuration());
        System.out.println(cinema.findMovie(screening1.getMovie().getTitle()).getDuration());

        cinema.removeMovie(movie1.getId());
        cinema.findMovie(movie1.getTitle());
        screening1.toString();
        screening2.toString();

        // the connection is: Screening is a Movie, because one Screening screens a certain movie,
        // if you change the movie, then it's a screening of a different movie.
        // one movie can be common to numerous of Screenings because the Screening's field
        // movies only points at a movie that exist even without the Screening object.

        // the connection is: Screening has a Seat, because the seats isn't something that describes
        // the screening, the screening just have a few seats, they can be reserved, that can be empty,
        // it's still the same screening.
        // one seats at certain screening doesn't affect the seat with the same number at the other
        // screening because they belong to different arrays with different pointers.

        // it depends whether the movie was created in the call of the addMoive() function - it can be
        // deleted by the garbage collector, if it was created and then added with the addMovie()
        // function - it will not be deleted.

        // the static counter id shows how many objects there are, final id locks it's changeability.
    }
}
