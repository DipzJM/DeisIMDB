package pt.ulusofona.aed.deisimdb;

public class InputInvalidos {
    String nomeFicheiro;
    int linhasLidas;
    int linhasErro;
    int primeiraLinhaErro;

    public InputInvalidos(String nomeFicheiro, int linhasLidas, int linhasErro, int primeiraLinhaErro) {
        this.nomeFicheiro = nomeFicheiro;
        this.linhasLidas = linhasLidas;
        this.linhasErro = linhasErro;
        this.primeiraLinhaErro = primeiraLinhaErro;
    }

    @Override
    public String toString() {
        return nomeFicheiro + " | " + linhasLidas + " | " + linhasErro + " | " + primeiraLinhaErro;
    }
}
