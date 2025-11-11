package pt.ulusofona.aed.deisimdb;

public class Result {
    boolean sucess;
    String error;
    String result;

    public Result(boolean sucess, String error, String result) {
        this.sucess = sucess;
        this.error = error;
        this.result = result;
    }
}
