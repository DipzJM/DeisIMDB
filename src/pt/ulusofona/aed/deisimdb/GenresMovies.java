package pt.ulusofona.aed.deisimdb;

public class GenresMovies {
    int genreId;
    int movieId;

    public GenresMovies(int genreId, int movieId) {
        this.genreId = genreId;
        this.movieId = movieId;
    }

    @Override
    public String toString() {
        return "GenresMovies{" +
                "genreId=" + genreId +
                ", movieId=" + movieId +
                '}';
    }
}
