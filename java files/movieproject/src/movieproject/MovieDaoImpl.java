package movieproject;
import java.util.ArrayList;
import java.util.List;

import movieproject.Movie;

public class MovieDaoImpl implements MovieDao {

	    List<Movie> movies;

	    public MovieDaoImpl() {
	        movies = new ArrayList<>();
	    }

	    @Override
	    public boolean addMovie(Movie movie) {
	        return movies.add(movie);
	    }

	    @Override
	    public List<Movie> searchMovies(String language, String genre) {
	        List<Movie> result = new ArrayList<>();
	        for (Movie m : movies) {
	            if (m.getLanguage().equalsIgnoreCase(language)
	                    && m.getGenre().equalsIgnoreCase(genre)) {
	                result.add(m);
	            }
	        }
	        return result;
	    }

	    @Override
	    public void deleteMovie(int movieId) {
	        movies.removeIf(m -> m.getMovieId() == movieId);
	    }

	    @Override
	    public List<Movie> getAllMovies() {
	        return movies;
	    }

	    @Override
	    public boolean updateMovie(int movieId, Movie movie) {
	        for (int i = 0; i < movies.size(); i++) {
	            if (movies.get(i).getMovieId() == movieId) {
	                movies.set(i, movie);
	                return true;
	            }
	        }
	        return false;
}
}