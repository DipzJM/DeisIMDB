package pt.ulusofona.aed.deisimdb;

public class Genre {
    int genreId;
    String genreName;

    public Genre(int genreId, String genreName) {
        this.genreId = genreId;
        this.genreName = genreName;
    }

    @Override
    public String toString() {
        return genreId + " | " + genreName;
    }
}
