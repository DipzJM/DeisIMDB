package pt.ulusofona.aed.deisimdb;

public class Actor {
    int actorId;
    String actorName;
    String actorGender;
    int movieId;

    public Actor(int actorId, String actorName, String actorGender, int movieId) {
        this.actorId = actorId;
        this.actorName = actorName;
        this.actorGender = actorGender;
        this.movieId = movieId;
    }

    @Override
    public String toString() {
        return actorId + " | " + actorName + " | " + actorGender + " | " + movieId;
    }
}
