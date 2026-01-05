package movieproject;
import java.util.List;

import movieproject.MovieDaoImpl;
import movieproject.Movie;

public class MovieServiceImpl implements MovieService {

    MovieDaoImpl movieDao;

    public MovieServiceImpl() {
        movieDao = new MovieDaoImpl();
    }

    @Override
    public boolean addMovie(Movie movie) {
        return movieDao.addMovie(movie);
    }

    @Override
    public List<Movie> searchMovies(String language, String genre) {
        return movieDao.searchMovies(language, genre);
    }

    @Override
    public void deleteMovie(int movieId) {
        movieDao.deleteMovie(movieId);
    }

    @Override
    public List<Movie> getAllMovies() {
        return movieDao.getAllMovies();
    }

    @Override
    public boolean updateMovie(int movieId, Movie movie) {
        return movieDao.updateMovie(movieId, movie);
    }
}


