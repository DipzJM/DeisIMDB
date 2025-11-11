package pt.ulusofona.aed.deisimdb;

public class MovieVotes {
    int movieId;
    Double movieRating;
    int movieRatingCount;

    public MovieVotes(int movieId, Double movieRating, int movieRatingCount) {
        this.movieId = movieId;
        this.movieRating = movieRating;
        this.movieRatingCount = movieRatingCount;
    }

    @Override
    public String toString() {
        return "MovieVotes{" +
                "movieId=" + movieId +
                ", movieRating=" + movieRating +
                ", movieRatingCount=" + movieRatingCount +
                '}';
    }
}
