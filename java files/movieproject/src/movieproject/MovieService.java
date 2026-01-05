package movieproject;
import java.util.List;

import movieproject.Movie;
public interface MovieService {
	  public boolean addMovie(Movie movie);
	    public List<Movie> searchMovies(String language, String genre);
	    public void deleteMovie(int movieId);
	    public List<Movie> getAllMovies();
	    public boolean updateMovie(int movieId, Movie movie);

}
