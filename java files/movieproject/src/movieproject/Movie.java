package movieproject;

public class Movie {
    int movieId;
    String movieName;
    String language;
    String genre;

    // No-argument constructor
    public Movie() {

    }

    // Parameterized constructor
    public Movie(int movieId, String movieName, String language, String genre) {
        super();
        this.movieId = movieId;
        this.movieName = movieName;
        this.language = language;
        this.genre = genre;
    }

    // Getters and Setters
    public int getMovieId() {
        return movieId;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    // toString method
    @Override
    public String toString() {
        return "Movie [movieId=" + movieId + ", movieName=" + movieName +
               ", language=" + language + ", genre=" + genre + "]";
    }
}