package pt.ulusofona.aed.deisimdb;

import java.util.Objects;

public class Movie {
    int movieId;
    String movieName;
    Double movieDuration;
    int movieBudget;
    String movieReleaseDate;
    String nomesGeneros;
    String nomesRealizadores;
    int nGeneros;
    int nRealizadores;
    int nAtores;
    int nAtrizes;
    Double mediaVotos;
    int nVotos;
    String nomeAtores;

    public Movie(int movieId, String movieName, Double movieDuration, int movieBudget, String movieReleaseDate, String nomesGeneros,String nomesRealizadores,int nAtores,int nAtrizes) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.movieDuration = movieDuration;
        this.movieBudget = movieBudget;
        this.movieReleaseDate = movieReleaseDate;
        this.nomesGeneros = nomesGeneros;
        this.nomesRealizadores = nomesRealizadores;
        this.nAtores = nAtores;
        this.nAtrizes = nAtrizes;
    }

    public Movie(int movieId, String movieName, Double movieDuration, int movieBudget, String movieReleaseDate, int nGeneros, int nRealizadores, int nAtores, int nAtrizes) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.movieDuration = movieDuration;
        this.movieBudget = movieBudget;
        this.movieReleaseDate = movieReleaseDate;
        this.nGeneros = nGeneros;
        this.nRealizadores = nRealizadores;
        this.nAtores = nAtores;
        this.nAtrizes = nAtrizes;
    }

    public Movie(int movieId, String movieName, String movieReleaseDate, Double mediaVotos, int nVotos, String nomeAtores) {
        this.movieId = movieId;
        this.movieName = movieName;
        this.movieReleaseDate = movieReleaseDate;
        this.mediaVotos = mediaVotos;
        this.nVotos = nVotos;
        this.nomeAtores = nomeAtores;
    }

    @Override
    public String toString() {
        if (movieId >= 100 && movieId <= 200){
            return movieId + " | " + movieName + " | " + movieReleaseDate + " | " + mediaVotos + " | " + nVotos + " | " + nomeAtores;
        }

        if (movieId < 1000) {
            return movieId + " | " + movieName + " | " + movieReleaseDate + " | " + nomesGeneros + " | " + nomesRealizadores  + " | " + nAtores + " | " + nAtrizes;
        }else {
            return movieId + " | " + movieName + " | " + movieReleaseDate + " | " + nGeneros + " | " + nRealizadores + " | " + nAtores + " | " + nAtrizes;
        }

    }
}
