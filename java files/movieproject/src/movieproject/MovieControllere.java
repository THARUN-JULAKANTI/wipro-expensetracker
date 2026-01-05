package movieproject;
import java.util.List;
import java.util.Scanner;

import movieproject.Movie;
import movieproject.MovieServiceImpl;
public class MovieControllere {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);
        MovieServiceImpl movieService = new MovieServiceImpl();

        int choice = 0;
        while (true) {

            System.out.println("1. Add Movie");
            System.out.println("2. Delete Movie");
            System.out.println("3. Show All Movies");
            System.out.println("4. Update Movie");
            System.out.println("5. Search Movies");
            System.out.println("6. Exit");
            System.out.println("Enter your choice");

            choice = sc.nextInt();

            switch (choice) {

            case 1:
                System.out.println("Enter movie Id");
                int movieId = sc.nextInt();
                System.out.println("Enter movie name");
                String movieName = sc.next();
                System.out.println("Enter language");
                String language = sc.next();
                System.out.println("Enter genre");
                String genre = sc.next();

                Movie movie = new Movie(movieId, movieName, language, genre);
                boolean isAdded = movieService.addMovie(movie);

                if (isAdded)
                    System.out.println("Movie Added successfully...!");
                else
                    System.out.println("Not Added..!");
                break;

            case 2:
                System.out.println("Enter movie Id");
                movieId = sc.nextInt();
                movieService.deleteMovie(movieId);
                System.out.println("Movie Deleted..!");
                break;

            case 3:
                List<Movie> movies = movieService.getAllMovies();
                for (Movie m : movies)
                    System.out.println(m);
                break;

            case 4:
                System.out.println("Enter movie Id to update");
                movieId = sc.nextInt();
                System.out.println("Enter new movie name");
                movieName = sc.next();
                System.out.println("Enter new language");
                language = sc.next();
                System.out.println("Enter new genre");
                genre = sc.next();

                movie = new Movie(movieId, movieName, language, genre);
                boolean updated = movieService.updateMovie(movieId, movie);

                if (updated)
                    System.out.println("Movie Details updated..!");
                else
                    System.out.println("Movie details not updated..!");
                break;

            case 5:
                System.out.println("Enter language");
                language = sc.next();
                System.out.println("Enter genre");
                genre = sc.next();

                movies = movieService.searchMovies(language, genre);
                for (Movie m : movies)
                    System.out.println(m);
                break;

            case 6:
                System.exit(0);

            default:
                System.out.println("Invalid choice!");
            }
        }
	}

}
