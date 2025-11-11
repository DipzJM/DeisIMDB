package pt.ulusofona.aed.deisimdb;

import java.io.File;
import java.io.FileNotFoundException;
import java.sql.SQLOutput;
import java.util.*;


public class Main {
    //ArrayExemplo.sort(Comparator.reverseOrder)
    static ArrayList<Genre> genres = new ArrayList<>();
    static ArrayList<Director> directors = new ArrayList<>();
    static ArrayList<Actor> actors = new ArrayList<>();
    static ArrayList<Movie> movies = new ArrayList<>();
    static ArrayList<GenresMovies> genresMoviesList = new ArrayList<>();
    static ArrayList<MovieVotes> movieVotesList = new ArrayList<>();
    static ArrayList<InputInvalidos> inputInvalidosList = new ArrayList<>();

    //Parte1
    public static ArrayList getObjects(TipoEntidade tipo){
        ArrayList<InputInvalidos> inputInvalidosListOrdenado = new ArrayList<>();
        if (tipo == TipoEntidade.INPUT_INVALIDO) {
            // Definir a ordem correta dos ficheiros como o professor pediu
            String[] ordemFicheiros = {
                    "movies.csv",
                    "actors.csv",
                    "directors.csv",
                    "genres.csv",
                    "genres_movies.csv",
                    "movie_votes.csv"
            };

            // Percorrer a ordem desejada e adicionar os elementos ao novo arraylistOrdenado
            for (String ficheiro : ordemFicheiros) {
                for (InputInvalidos inputInvalidos : inputInvalidosList) {
                    //Compara se o ficheiro é igual inputinvalidos.nomeficheiro se for adiciona ao arraylist ordenado
                    if (ficheiro.equals(inputInvalidos.nomeFicheiro)) {
                        inputInvalidosListOrdenado.add(inputInvalidos);
                    }
                }
            }

        }

        switch (tipo){
            case ATOR -> {
                return actors;
            }
            case FILME -> {
                return movies;
            }
            case REALIZADOR -> {
                return directors;
            }
            case GENERO_CINEMATOGRAFICO -> {
                return genres;
            }
            case INPUT_INVALIDO -> {
                return inputInvalidosListOrdenado;
            }
            default -> {
                return new ArrayList<>();
            }
        }

    }
    //Parte1
    public static boolean parseFiles(File folder){
        actors.clear();
        directors.clear();
        genres.clear();
        movies.clear();
        genresMoviesList.clear();
        movieVotesList.clear();
        inputInvalidosList.clear();

        /*Feito para organizar a forma comos os ficheiros estão a ser lido por ultimo
         * Isso é necessário porque os dados dos filmes dependem de outras informações, como:
         * Número de atores e atrizes*/
        String[] ordemLeituraFicheiros = {
                "actors.csv",
                "genres.csv",
                "genres_movies.csv",
                "movie_votes.csv",
                "directors.csv",
                "movies.csv"
        };

        File[] files = folder.listFiles();
        for (String nomeFicheiro : ordemLeituraFicheiros) {
            File file = new File(folder, nomeFicheiro);
            switch (file.getName()) {
                case "actors.csv" -> {
                    Scanner scanner = null;
                    int linhasValidas = 0;
                    int linhasErro = 0;
                    int primeiraLinhaErro = -1;
                    try {
                        scanner = new Scanner(file);
                    } catch (FileNotFoundException e) {
                        return false;
                    }

                    boolean primeiraLinha = true;

                    while (scanner.hasNext()) {
                        String linha = scanner.nextLine();
                        //If responsável por nao ler a primeira linha do ficheiro
                        if (primeiraLinha) {
                            primeiraLinha = false;
                        } else {
                            try {
                                String[] partes = linha.split(",");
                                if (partes.length != 4) {
                                    linhasErro++;
                                    if (primeiraLinhaErro == -1) {
                                        primeiraLinhaErro = linhasValidas + linhasErro;
                                    }
                                    continue; // Pula para a próxima linha
                                }
                                int actorId = Integer.parseInt(partes[0]);
                                String actorName = partes[1];
                                String actorGender = partes[2];
                                if (actorGender.equals("F")) {
                                    actorGender = "Feminino";
                                } else if (actorGender.equals("M")) {
                                    actorGender = "Masculino";
                                }
                                int movieId = Integer.parseInt(partes[3].trim());

                                Actor actor = new Actor(actorId, actorName, actorGender, movieId);
                                actors.add(actor);
                                linhasValidas++;
                            } catch (Exception e) {
                                linhasErro++;
                                if (primeiraLinhaErro == -1) {
                                    primeiraLinhaErro = linhasValidas + 1;
                                }
                            }
                        }
                    }
                    InputInvalidos inputInvalidos = new InputInvalidos(file.getName(), linhasValidas, linhasErro, primeiraLinhaErro);
                    inputInvalidosList.add(inputInvalidos);
                }
                case "directors.csv" -> {
                    Scanner scanner = null;
                    int linhasValidas = 0;
                    int linhasErro = 0;
                    int primeiraLinhaErro = -1;
                    try {
                        scanner = new Scanner(file);
                    } catch (FileNotFoundException e) {
                        return false;
                    }

                    boolean primeiraLinha = true;

                    while (scanner.hasNext()) {
                        String linha = scanner.nextLine();
                        //If responsável por nao ler a primeira linha do ficheiro
                        if (primeiraLinha) {
                            primeiraLinha = false;
                        } else {
                            try {
                                String[] partes = linha.split(",");
                                int directorId = Integer.parseInt(partes[0]);
                                String directorName = partes[1];
                                int movieId = Integer.parseInt(partes[2]);

                                Director director = new Director(directorId, directorName, movieId);
                                directors.add(director);
                                linhasValidas++;
                            } catch (Exception e) {
                                linhasErro++;
                                if (primeiraLinhaErro == -1) {
                                    primeiraLinhaErro = linhasValidas + 1;
                                }
                            }
                        }
                    }
                    InputInvalidos inputInvalidos = new InputInvalidos(file.getName(), linhasValidas, linhasErro, primeiraLinhaErro);
                    inputInvalidosList.add(inputInvalidos);
                }
                case "genres.csv" -> {
                    Scanner scanner = null;
                    int linhasValidas = 0;
                    int linhasErro = 0;
                    int primeiraLinhaErro = -1;
                    try {
                        scanner = new Scanner(file);
                    } catch (FileNotFoundException e) {
                        return false;
                    }

                    boolean primeiraLinha = true;

                    while (scanner.hasNext()) {
                        String linha = scanner.nextLine().trim();
                        //If responsável por nao ler a primeira linha do ficheiro
                        if (primeiraLinha) {
                            primeiraLinha = false;
                        } else {
                            try {
                                String[] partes = linha.split(",");
                                if (partes.length != 2) {
                                    linhasErro++;
                                    if (primeiraLinhaErro == -1) {
                                        primeiraLinhaErro = linhasValidas + linhasErro;
                                    }
                                    continue; // Pula para a próxima linha
                                }
                                int genreId = Integer.parseInt(partes[0].trim());
                                String genreName = partes[1].trim();

                                Genre genre = new Genre(genreId, genreName);
                                genres.add(genre);
                                linhasValidas++;
                            } catch (Exception e) {
                                linhasErro++;
                                if (primeiraLinhaErro == -1) {
                                    primeiraLinhaErro = linhasValidas + 1;
                                }
                            }
                        }
                    }
                    InputInvalidos inputInvalidos = new InputInvalidos(file.getName(), linhasValidas, linhasErro, primeiraLinhaErro);
                    inputInvalidosList.add(inputInvalidos);
                }
                case "genres_movies.csv" -> {
                    Scanner scanner = null;
                    int linhasValidas = 0;
                    int linhasErro = 0;
                    int primeiraLinhaErro = -1;
                    try {
                        scanner = new Scanner(file);
                    } catch (FileNotFoundException e) {
                        return false;
                    }

                    boolean primeiraLinha = true;

                    while (scanner.hasNext()) {
                        String linha = scanner.nextLine().trim();
                        //If responsável por nao ler a primeira linha do ficheiro
                        if (primeiraLinha) {
                            primeiraLinha = false;
                        } else {
                            try {
                                String[] partes = linha.split(",");
                                int genreId = Integer.parseInt(partes[0].trim());
                                int movieId = Integer.parseInt(partes[1].trim());

                                GenresMovies genresMovies = new GenresMovies(genreId, movieId);
                                genresMoviesList.add(genresMovies);
                                linhasValidas++;
                            } catch (Exception e) {
                                linhasErro++;
                                if (primeiraLinhaErro == -1) {
                                    primeiraLinhaErro = linhasValidas + 1;
                                }
                            }
                        }
                    }
                    InputInvalidos inputInvalidos = new InputInvalidos(file.getName(), linhasValidas, linhasErro, primeiraLinhaErro);
                    inputInvalidosList.add(inputInvalidos);
                }
                case "movie_votes.csv" -> {
                    Scanner scanner = null;
                    int linhasValidas = 0;
                    int linhasErro = 0;
                    int primeiraLinhaErro = -1;
                    try {
                        scanner = new Scanner(file);
                    } catch (FileNotFoundException e) {
                        return false;
                    }

                    boolean primeiraLinha = true;

                    while (scanner.hasNext()) {
                        String linha = scanner.nextLine().trim();
                        //If responsável por nao ler a primeira linha do ficheiro
                        if (primeiraLinha) {
                            primeiraLinha = false;
                        } else {
                            try {
                                String[] partes = linha.split(",");
                                int movieId = Integer.parseInt(partes[0].trim());
                                Double movieRating = Double.parseDouble(partes[1].trim());
                                int movieRatingCount = Integer.parseInt(partes[2].trim());

                                MovieVotes movieVotes = new MovieVotes(movieId, movieRating, movieRatingCount);
                                movieVotesList.add(movieVotes);
                                linhasValidas++;
                            } catch (Exception e) {
                                //Contabliza os erros
                                linhasErro++;
                                if (primeiraLinhaErro == -1) {
                                    primeiraLinhaErro = linhasValidas + 1;
                                }
                            }
                        }
                    }
                    InputInvalidos inputInvalidos = new InputInvalidos(file.getName(), linhasValidas, linhasErro, primeiraLinhaErro);
                    inputInvalidosList.add(inputInvalidos);
                }
                case "movies.csv" -> {
                    Scanner scanner = null;
                    int linhasValidas = 0;
                    int linhasErro = 0;
                    int primeiraLinhaErro = -1;
                    try {
                        scanner = new Scanner(file);
                    } catch (FileNotFoundException e) {
                        return false;
                    }

                    boolean primeiraLinha = true;

                    // Criamos Mapas para acesso rápido aos dados relacionados a cada filme, usando o movieId como chave.
                    Map<Integer, List<GenresMovies>> generosPorFilme = new HashMap<>();
                    Map<Integer, List<Director>> realizadoresPorFilme = new HashMap<>();
                    Map<Integer, List<Actor>> atoresPorFilme = new HashMap<>();
                    Map<Integer, String> nomeGeneroPorId = new HashMap<>();
                    Map<Integer, String> nomeAtoresPorId = new HashMap<>();

                    for (Genre genero : genres) {
                        nomeGeneroPorId.put(genero.genreId, genero.genreName);
                    }

                    for (Actor actor : actors) {
                        nomeAtoresPorId.put(actor.actorId, actor.actorName);
                    }

                    for (GenresMovies generoFilme : genresMoviesList) {
                        generosPorFilme.computeIfAbsent(generoFilme.movieId, k -> new ArrayList<>()).add(generoFilme);
                    }

                    for (Director director : directors) {
                        realizadoresPorFilme.computeIfAbsent(director.movieId, k -> new ArrayList<>()).add(director);
                    }

                    for (Actor actor : actors) {
                        atoresPorFilme.computeIfAbsent(actor.movieId, k -> new ArrayList<>()).add(actor);
                    }

                    //Serve para não permitir filmes repetidos e permite uma leitura mais eficiente
                    Set<Integer> movieIdsExistentes = new HashSet<>();

                    while (scanner.hasNext()) {

                        Set<String> nomesGeneros = new HashSet<>();
                        Set<String> nomesRealizadores = new HashSet<>();
                        Set<String> nomesAtores = new HashSet<>();

                        int nGeneros = 0;
                        int nRealizadores = 0;
                        int nAtores = 0;
                        int nAtrizes = 0;
                        int nVotos = 0;
                        Double mediaVotos = 0.0;
                        String linha = scanner.nextLine();
                        //If responsável por nao ler a primeira linha do ficheiro
                        if (primeiraLinha) {
                            primeiraLinha = false;
                            continue;
                        }

                        try {

                            String[] partes = linha.split(",");
                            int movieId = Integer.parseInt(partes[0].trim());

                            //Validação para verificar se um determinado filme já existe se sim passa para o próximo
                            if (movieIdsExistentes.contains(movieId)) {
                                linhasValidas++;
                                continue;
                            }

                            String movieName = partes[1];
                            Double movieDuration = Double.parseDouble(partes[2].trim());
                            int movieBudget = Integer.parseInt(partes[3].trim());
                            //Inverter a ordem da data do filme
                            String[] partesDate = partes[4].split("-");
                            String dia = partesDate[0];
                            String mes = partesDate[1];
                            String ano = partesDate[2];
                            String movieReleaseDate = ano + "-" + mes + "-" + dia;

                            //Atores
                            List<Actor> actorsFilme = atoresPorFilme.getOrDefault(movieId,Collections.emptyList());
                            for (Actor actor : actorsFilme) {
                                if (movieId >= 100 && movieId <=200){
                                    String nomeAtor = nomeAtoresPorId.get(actor.actorId);
                                    if (nomeAtor!= null){
                                        nomesAtores.add(nomeAtor);
                                    }
                                }
                            }


                            // Gêneros
                            List<GenresMovies> generosFilme = generosPorFilme.getOrDefault(movieId, Collections.emptyList());
                            for (GenresMovies generoFilme : generosFilme) {
                                if (movieId >= 1000) {
                                    nGeneros++;
                                } else {
                                    String nomeGenero = nomeGeneroPorId.get(generoFilme.genreId);
                                    if (nomeGenero != null) {
                                        nomesGeneros.add(nomeGenero);
                                    }
                                }
                            }

                            List<Director> realizadoresFilme = realizadoresPorFilme.getOrDefault(movieId, Collections.emptyList());
                            for (Director director : realizadoresFilme) {
                                if (movieId >= 1000) {
                                    nRealizadores++;
                                } else {
                                    nomesRealizadores.add(director.directorName);
                                }
                            }

                            List<Actor> atoresFilme = atoresPorFilme.getOrDefault(movieId, Collections.emptyList());
                            for (Actor actor : atoresFilme) {
                                switch (actor.actorGender) {
                                    case "Feminino" -> nAtrizes++;
                                    case "Masculino" -> nAtores++;
                                }
                            }

                            for (MovieVotes movieVotes : movieVotesList) {
                                if (movieVotes.movieId == movieId){
                                    nVotos = movieVotes.movieRatingCount;
                                    mediaVotos = movieVotes.movieRating;
                                }
                            }

                            if (movieId >= 1000) {
                                movies.add(new Movie(movieId, movieName, movieDuration, movieBudget, movieReleaseDate,
                                        nGeneros, nRealizadores, nAtores, nAtrizes));
                                movieIdsExistentes.add(movieId);
                            } else if (movieId >= 100 && movieId <= 200){
                                List<String> atores = new ArrayList<>(nomesAtores);
                                String atoresOrg = String.join(";",atores);
                                movies.add(new Movie(movieId,movieName,movieReleaseDate,mediaVotos,nVotos,atoresOrg));
                            }else {
                                // Organiza alfabeticamente
                                List<String> generosOrdenados = new ArrayList<>(nomesGeneros);
                                List<String> realizadoresOrdenados = new ArrayList<>(nomesRealizadores);
                                Collections.sort(generosOrdenados);
                                Collections.sort(realizadoresOrdenados);

                                String generosOrg = String.join(",", generosOrdenados);
                                String realizadoresOrg = String.join(",", realizadoresOrdenados);

                                movies.add(new Movie(movieId, movieName, movieDuration, movieBudget, movieReleaseDate,
                                        generosOrg, realizadoresOrg, nAtores, nAtrizes));
                                movieIdsExistentes.add(movieId);
                            }

                            linhasValidas++;
                        } catch (Exception e) {
                            //Contabliza os erros
                            linhasErro++;
                            if (primeiraLinhaErro == -1) {
                                primeiraLinhaErro = linhasValidas + 1;
                            }
                        }

                    }
                    inputInvalidosList.add(new InputInvalidos(file.getName(), linhasValidas, linhasErro, primeiraLinhaErro));
                }
            }
        }

        return true;

    }
    //Parte2
    public static Result execute(String command) {

        String[] commandPartes = command.trim().split(" ");

        Result result = new Result(false, "Comando invalido", "0");
        if (commandPartes.length == 0){
            return new Result(false, "Comando invalido", "0");
        }

        String comando = commandPartes[0];

        switch (comando){
            //OBG
            case "HELP" ->{
                System.out.println("-------------------------");
                System.out.println("Comandos disponíveis:");
                System.out.println("COUNT_MOVIES_MONTH_YEAR <month> <year>");
                System.out.println("COUNT_MOVIES_DIRECTOR <full-name>");
                System.out.println("COUNT_ACTORS_IN_2_YEARS <year-1> <year-2>");
                System.out.println("COUNT_MOVIES_BETWEEN_YEARS_WITH_N_ACTORS <year-start> <year-end> <min> <max>");
                System.out.println("GET_MOVIES_ACTOR_YEAR <year> <full-name>");
                System.out.println("GET_MOVIES_WITH_ACTOR_CONTAINING <name>");
                System.out.println("GET_TOP_4_YEARS_WITH_MOVIES_CONTAINING <search-string>");
                System.out.println("GET_ACTORS_BY_DIRECTOR <num> <full-name>");
                System.out.println("TOP_MONTH_MOVIE_COUNT <year>");
                System.out.println("TOP_VOTED_ACTORS <num> <year>");
                System.out.println("TOP_MOVIES_WITH_MORE_GENDER <num> <year> <gender>");
                System.out.println("TOP_MOVIES_WITH_GENDER_BIAS <num> <year>");
                System.out.println("TOP_6_DIRECTORS_WITHIN_FAMILY <year-start> <year-end>");
                System.out.println("INSERT_ACTOR <id>;<name>;<gender>;<movie-id>");
                System.out.println("INSERT_DIRECTOR <id>;<name>;<movie-id>");
                System.out.println("DISTANCE_BETWEEN_ACTORS <actor-1>,<actor-2>");
                System.out.println("TOP_10_MOVIES_WITH_BUDGET_ABOVE <minBudget>");
                System.out.println("HELP");
                System.out.println("QUIT");
                System.out.println("-------------------------");
                return new Result(true,null,"");
            }
            //OBG
            case "COUNT_MOVIES_MONTH_YEAR" ->{
                //COUNT_MOVIES_MONTH_YEAR <month> <year>
                String[] partes = command.split(" ");

                int contadorMovies = 0;
                int mes = Integer.parseInt(partes[1]);
                int ano = Integer.parseInt(partes[2]);

                for (Movie movie : movies) {

                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int mesMovie = Integer.parseInt(partesMovies[1]);
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    if (mes == mesMovie && ano == anoMovie){
                        contadorMovies++;
                    }
                }
                return new Result(true,null,""+contadorMovies);


            }
            //OBG
            case "COUNT_MOVIES_DIRECTOR" -> {
                //COUNT_MOVIES_DIRECTOR 5 André Hunebelle
                //COUNT_MOVIES_DIRECTOR <full-name>
                String[] partes = command.split(" ");
                String nomeRealizador = command.substring(command.indexOf(partes[2]));
                int numVotos = Integer.parseInt(partes[1]);
                int contadorRealizadores = 0;

                if (numVotos< 0){
                    return new Result(true,null,":(");
                }

                for (Director director : directors) {
                    if (nomeRealizador.equals(director.directorName)){
                        for (MovieVotes movieVotes : movieVotesList) {
                            if (director.movieId == movieVotes.movieId && movieVotes.movieRatingCount >= numVotos){
                                contadorRealizadores++;
                            }
                        }
                    }
                }

                return new Result(true,null,""+contadorRealizadores);

            }
            //OBG
            case "COUNT_ACTORS_IN_2_YEARS" -> {
                //COUNT_ACTORS_IN_2_YEARS <year-1> <year-2>
                String[] partes = command.split(" ");


                int anoInicio = Integer.parseInt(partes[1]);
                int anoFim = Integer.parseInt(partes[2]);

                if (anoInicio == anoFim){
                    return new Result(true,null,"NAO SAO PERMITIDOS ANOS IGUAIS");
                }

                Set<Integer> filmePrimeiroAno = new HashSet<>();
                Set<Integer> filmeSegundoAno = new HashSet<>();

                for (Movie movie : movies) {

                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    if (anoMovie == anoInicio){
                        filmePrimeiroAno.add(movie.movieId);
                    }
                    if (anoMovie == anoFim){
                        filmeSegundoAno.add(movie.movieId);
                    }
                }

                Set<Integer> atoresPrimeiroAno = new HashSet<>();
                Set<Integer> atoresSegundoAno = new HashSet<>();

                for (Actor actor : actors) {
                    if (filmePrimeiroAno.contains(actor.movieId)){
                        atoresPrimeiroAno.add(actor.actorId);
                    }
                    if (filmeSegundoAno.contains(actor.movieId)){
                        atoresSegundoAno.add(actor.actorId);
                    }
                }

                int contador = 0;
                for (Integer atorPrimeiroAno : atoresPrimeiroAno) {
                    if (atoresSegundoAno.contains(atorPrimeiroAno)){
                        contador++;
                    }
                }


                return new Result(true,null,""+contador);
            }
            case "COUNT_MOVIES_BETWEEN_YEARS_WITH_N_ACTORS" -> {

                //Conta filmes entre ano a x ano com min atores e max atores é exclusivo
                /*Numero de filmes que  Deste ano a este ano  tenho no min x actores e max y atores*/
                String[] partesComando = command.split(" ");

                int anoInicio = Integer.parseInt(partesComando[1]);
                int anoFim = Integer.parseInt(partesComando[2]);
                int minAtores = Integer.parseInt(partesComando[3]);
                int maxAtores = Integer.parseInt(partesComando[4]);
                int contadorFilmes = 0;

                for (Movie movie : movies) {

                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    if (anoMovie > anoInicio && anoMovie < anoFim){
                        int totalAtores = movie.nAtores + movie.nAtrizes;
                        if (totalAtores > minAtores && totalAtores < maxAtores){
                            contadorFilmes++;
                        }
                    }

                }

                return new Result(true,null,""+contadorFilmes);

            }
            //OBG
            case "GET_MOVIES_ACTOR_YEAR" -> {
                //Retorna os nomes dos filmes de um determinado ano onde x ator esteve inserido
                //GET_MOVIES_ACTOR_YEAR <year> <full-name>
                String[] partes = command.split(" ");

                int contadorMovies = 0;
                int ano = Integer.parseInt(partes[1]);
                String nomeActor = command.substring(command.indexOf(partes[2]));


                List<Movie> filmesAtor = new ArrayList<>();
                //Procura os filmes do ano inserido pelo utilizador e insere num HashSet
                for (Movie movie : movies) {
                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    if (ano == anoMovie){
                        for (Actor actor : actors) {
                            if (nomeActor.equals(actor.actorName) && actor.movieId == movie.movieId){
                                filmesAtor.add(movie);
                                break;
                            }
                        }
                    }
                }
                if (filmesAtor.isEmpty()){
                    return new Result(true,null,"No results");
                }

                //Organiza os filmes por ordem de lançamento

                filmesAtor.sort(Comparator.comparing(m -> m.movieReleaseDate));

                List<String> nomesDosFilmes = new ArrayList<>();
                for (Movie m : filmesAtor) {
                    nomesDosFilmes.add(m.movieName);
                }

                return new Result(true,null,String.join("\n",nomesDosFilmes));
            }
            //ERRO Dp
            case "GET_MOVIES_WITH_ACTOR_CONTAINING" -> {
                //Todos os filmes dos atores cujo o nome tem a string indicada
                String[] partes = command.split(" ");
                String palavra = partes[1];


                Set<Movie> filmesAtor = new HashSet<>();//Evita os filmes duplicados
                for (Actor actor : actors) {
                    if (actor.actorName.contains(palavra)){
                        for (Movie movie : movies) {
                            if (actor.movieId == movie.movieId){
                                filmesAtor.add(movie);
                            }
                        }
                    }
                }

                if (filmesAtor.isEmpty()){
                    return new Result(true,null,"No results");
                }

                Set<String> filmesOrganizados = new HashSet<>();
                for (Movie m : filmesAtor) {
                    filmesOrganizados.add(m.movieName);
                }

                List<String> aux = new ArrayList<>(filmesOrganizados);

                //Organiza os filmes por ordem Alfabetica
                Collections.sort(aux);

                return new Result(true,null,String.join("\n",aux));

            }
            case "GET_TOP_4_YEARS_WITH_MOVIES_CONTAINING" -> {

                String[] partes = command.split(" ");
                String palavra = partes[1];

                //Procura os filmes que contem a palavra
                List<Movie> filmesContemPalavra = new ArrayList<>();//Evita os filmes duplicados
                for (Movie movie : movies) {
                    if (movie.movieName.contains(palavra)){
                        filmesContemPalavra.add(movie);
                    }
                }

                Map<Integer, Integer> contarFilmes = new HashMap<>();

                for (Movie movie : filmesContemPalavra) {

                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    // contarFilmes.get(anoMovie)+1 ao valor que o get tem Exemplo:contarFilmes.get(2010) retorna 3 ou seja 3+1
                    if (contarFilmes.containsKey(anoMovie)){
                        contarFilmes.put(anoMovie,contarFilmes.get(anoMovie)+1);
                    }else {
                        contarFilmes.put(anoMovie,1);
                    }

                }

                if (filmesContemPalavra.isEmpty()){
                    return new Result(true,null,"No results");
                }

                List<Integer> anosFilmes = new ArrayList<>(contarFilmes.keySet());

                anosFilmes.sort((a, b) -> {
                    int diferenca = contarFilmes.get(b) - contarFilmes.get(a); // primeiro por nº filmes (desc)
                    if (diferenca != 0) {
                        return diferenca;
                    }
                    return a - b;
                });



                List<String> resultado = new ArrayList<>();
                int count = 0;
                for (Integer ano : anosFilmes) {
                    if (count >= 4){
                        break;
                    }
                    resultado.add(ano + ":" + contarFilmes.get(ano));
                    count++;
                }
                //GET_TOP_4_YEARS_WITH_MOVIES_CONTAINING on
                return new Result(true,null,String.join("\n",resultado));
            }
            //OBG
            case "GET_ACTORS_BY_DIRECTOR" -> {
                //Comando responsável por verificar quais os atores que trabalharam x vezes com y realizador
                //GET_ACTORS_BY_DIRECTOR <num> <full-name>
                //Output = Nome actor : nVezes

                String[] partes = command.split(" ");

                int nVezes = Integer.parseInt(partes[1]);
                String nomeRealizador = command.substring(command.indexOf(partes[2]));

                Set<Integer> diretorEspecifico = new HashSet<>();

                for (Director director : directors) {
                    if (nomeRealizador.equals(director.directorName)){
                        diretorEspecifico.add(director.movieId);
                    }
                }

                Map<String,Integer> contarFilmes = new HashMap<>();

                for (Actor actor : actors) {
                    if (diretorEspecifico.contains(actor.movieId)){
                        contarFilmes.put(actor.actorName,contarFilmes.getOrDefault(actor.actorName,0) +1);
                    }
                }

                List<String> resultadoPresencas = new ArrayList<>();

                for (String nomeActor : contarFilmes.keySet()) {
                    int vezesActorPresente = contarFilmes.get(nomeActor);
                    if (vezesActorPresente >= nVezes){
                        resultadoPresencas.add(nomeActor + ":" + vezesActorPresente);
                    }
                    vezesActorPresente = 0;
                }

                if (resultadoPresencas.isEmpty()) {
                    return new Result(true, null, "No results");
                }

                //GET_ACTORS_BY_DIRECTOR 1 André Hunebelle
                return new Result(true,null,String.join("\n",resultadoPresencas));


            }
            //OBG
            case "TOP_MONTH_MOVIE_COUNT" -> {
                //TOP_MONTH_MOVIE_COUNT <year>
                //Função responsável por saber qual o mês que houve mais filmes num ano especifico
                String[] partes = command.split(" ");
                int anoFilmeInserido = Integer.parseInt(partes[1]);

                Map<Integer,Integer> contarFilmes = new HashMap<>();

                for (Movie movie : movies) {
                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    if (anoMovie == anoFilmeInserido){
                        int mesMovie = Integer.parseInt(partesMovies[1]);
                        contarFilmes.put(mesMovie,contarFilmes.getOrDefault(mesMovie,0) +1);
                    }
                }
                //TOP_MONTH_MOVIE_COUNT 2010

                if (contarFilmes.isEmpty()){
                    return new Result(true, null, "No results");
                }

                List<Integer> mesesOrganizados = new ArrayList<>(contarFilmes.keySet());

                mesesOrganizados.sort((a, b) -> {
                    int diferenca = contarFilmes.get(b) - contarFilmes.get(a);
                    if (diferenca != 0) {
                        return diferenca;
                    }
                    return a - b;
                });

                int melhorMes = mesesOrganizados.get(0);
                int contarMelhorMes = contarFilmes.get(melhorMes);


                return new Result(true,null,melhorMes + ":" + contarMelhorMes);
            }
            case "TOP_VOTED_ACTORS" -> {
                //Todos os atores que participam em filmes de x ano e verificar quais filmes tiveram melhor raking
                //o num é o numero de resultados que queremos obter
                //output : Nome Ator : Rating
                String[] partes = command.split(" ");
                int nResultados = Integer.parseInt(partes[1]);
                int anoInseridoFilme = Integer.parseInt(partes[2]);

                // Map<String,Integer> filmesFiltrados = new HashMap();
                Set<Integer> filmesFiltrados = new HashSet<>();
                for (Movie movie : movies) {
                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    if (anoMovie == anoInseridoFilme){
                        filmesFiltrados.add(movie.movieId);//Guarda o movieId no HashSet
                    }
                }

                Map<Integer,Double> filmesRaking = new HashMap();
                for (MovieVotes movieVotes : movieVotesList) {
                    for (Integer filmesFiltrado : filmesFiltrados) {
                        if (movieVotes.movieId == filmesFiltrado){
                            //Insere ao filmesRaking a key -> MovieId e value -> MovieRating
                            filmesRaking.put(movieVotes.movieId,movieVotes.movieRating);
                        }
                    }
                }

                if (filmesFiltrados.isEmpty()){
                    return new Result(true, null, "No results");
                }

                Map<String, List<Double>> atorRantings = new HashMap<>();
                for (Actor actor : actors) {
                    if (filmesFiltrados.contains(actor.movieId)){
                        double ratingAtual = filmesRaking.getOrDefault(actor.movieId, 0.0);
                        if (!atorRantings.containsKey(actor.actorName)) {
                            atorRantings.put(actor.actorName, new ArrayList<>());
                        }
                        /*
                        Se o ator ainda não estiver no mapa, mete o rating.
                        Se já estiver, só atualiza se o novo rating for maior.
                         */
                        atorRantings.get(actor.actorName).add(ratingAtual);
                    }
                }

                Map<String, Double> atorRaking = new HashMap<>();
                for (String nome : atorRantings.keySet()) {
                    List<Double> ratings = atorRantings.get(nome);
                    double somaMedias = 0.0;
                    for (double rating : ratings) {
                        somaMedias += rating;
                    }
                    double mediaFinal = somaMedias / ratings.size();
                    mediaFinal = Math.round(mediaFinal * 10.0) / 10.0;
                    atorRaking.put(nome, mediaFinal);
                }

                List<String> atoresRakingOrganizados = new ArrayList<>(atorRaking.keySet());

                atoresRakingOrganizados.sort((a, b) -> {
                    int diferenca = Double.compare(atorRaking.get(b),atorRaking.get(a)); // primeiro por nº filmes (desc)
                    if (diferenca != 0) {
                        return diferenca;
                    }
                    return b.compareTo(a);
                });

                List<String> resultadoFinal = new ArrayList<>();
                int contador = 0;
                for (String atoresRakingOrganizado : atoresRakingOrganizados) {
                    if(contador >= nResultados){
                        break;//Sai do for e já n\ao imprime mais
                    }
                    resultadoFinal.add(atoresRakingOrganizado + ":" + atorRaking.get(atoresRakingOrganizado));
                    contador++;
                }

                //TOP_VOTED_ACTORS 2000
                return new Result(true,null,String.join("\n",resultadoFinal));

            }
            //OBG
            case "TOP_MOVIES_WITH_MORE_GENDER" -> {
                //quais os filmes do ano indicado com mais atores do genero indicado limitado pelo num
                //Output nome do filme:numero de atores ou atrizes
                //Quando ha empates esses filmes aparecem por ordem alfabetica
                //TOP_MOVIES_WITH_MORE_GENDER <num> <year> <gender>
                String[] partes = command.split(" ");
                int limitador = Integer.parseInt(partes[1]);
                int anoInserido = Integer.parseInt(partes[2]);
                String genero = partes[3];

                Set<Movie> filmesAnoInserido = new HashSet<>();

                for (Movie movie : movies) {
                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    if (anoMovie == anoInserido){
                        filmesAnoInserido.add(movie);
                    }
                }

                Map<String,Integer> filmesFiltrados = new HashMap<>();
                for (Movie movie : filmesAnoInserido) {
                    int contadorAtores = genero.equals("F") ? movie.nAtrizes : movie.nAtores;
                    filmesFiltrados.put(movie.movieName, contadorAtores);
                }

                if (filmesFiltrados.isEmpty()){
                    return new Result(true, null, "No results");
                }

                List<Map.Entry<String, Integer>> listaOrdenada = new ArrayList<>(filmesFiltrados.entrySet());
                listaOrdenada.sort((a, b) -> {
                    int cmp = b.getValue().compareTo(a.getValue()); // ordenar por número decrescente
                    if (cmp != 0){
                        return cmp;
                    }
                    return a.getKey().compareTo(b.getKey()); // ordem alfabética em caso de empate
                });

                List<String> resultadoFinal = new ArrayList<>();
                int contador = 0;
                for (Map.Entry<String, Integer> entry : listaOrdenada) {
                    if (contador >= limitador){
                        break;
                    }
                    resultadoFinal.add(entry.getKey() + ":" + entry.getValue());
                    contador++;
                }
                //TOP_MOVIES_WITH_MORE_GENDER 2 2010 M
                return new Result(true,null,String.join("\n",resultadoFinal));



            }
            //OBG
            case "TOP_MOVIES_WITH_GENDER_BIAS" -> {
                //Filmes que tem a maior descrepancia percentual entre de um genero e de outro
                //Num limitador de resultados
                //Apenas são considerados filmes com 11 ou mais atores Femininos e masculinos
                //output Nome do filme : Genero com maior percentagem: percentagem
                //Se aparecer varios filmes temos de ordenar consoante a percentagem e não é preciso preocupar com os empates
                //TOP_MOVIES_WITH_GENDER_BIAS <num> <year>
                String[] partes = command.split(" ");
                int limitador = Integer.parseInt(partes[1]);
                int anoInserido = Integer.parseInt(partes[2]);

                List<String[]> filmesAnoInserido = new ArrayList<>();

                for (Movie movie : movies) {
                    String[] partesMovies = movie.movieReleaseDate.split("-");
                    int anoMovie = Integer.parseInt(partesMovies[0]);
                    int contadorAtores = movie.nAtores + movie.nAtrizes;
                    if (anoMovie == anoInserido && contadorAtores >= 11){
                        double percentagemF = (movie.nAtrizes * 100.0) / contadorAtores;
                        double percentagemM = (movie.nAtores * 100.0) / contadorAtores;

                        if (percentagemF > percentagemM){
                            filmesAnoInserido.add(new String[] {
                                    movie.movieName,
                                    "F",
                                    String.valueOf((int) Math.round(percentagemF)),
                            });
                        } else if (percentagemM > percentagemF){
                            filmesAnoInserido.add(new String[] {
                                    movie.movieName,
                                    "M",
                                    String.valueOf((int) Math.round(percentagemM)),
                            });
                        }
                    }
                }

                if (filmesAnoInserido.isEmpty()){
                    return new Result(true, null, "No results");
                }

                //Organiza por percentagem decrescente
                filmesAnoInserido.sort((a, b) -> Integer.compare(
                        Integer.parseInt(b[2]),
                        Integer.parseInt(a[2])
                ));

                List<String> linhas = new ArrayList<>();
                for (int i = 0; i < filmesAnoInserido.size() && i < limitador; i++) {
                    String[] r = filmesAnoInserido.get(i);
                    //r[0] -> nome do filme
                    //r[1] -> Genero
                    //r[2] -> percentagem
                    linhas.add(r[0] + ":" + r[1] + ":" + r[2]);
                }

                return new Result(true, null, String.join("\n", linhas));

            }
            case "TOP_6_DIRECTORS_WITHIN_FAMILY" -> {
                String[] partes = command.split(" ");
                int anoInicio = Integer.parseInt(partes[1]);
                int anoFim = Integer.parseInt(partes[2]);

                Map<Integer, List<Director>> diretoresPorFilme = new HashMap<>();
                for (Director director : directors) {
                    diretoresPorFilme.computeIfAbsent(director.movieId, k -> new ArrayList<>()).add(director);
                }

                Map<String, Integer> contadorColaboracoes = new HashMap<>();

                for (Movie movie : movies) {
                    String[] partesData = movie.movieReleaseDate.split("-");
                    int ano = Integer.parseInt(partesData[0]);
                    if (ano >= anoInicio && ano <= anoFim) {
                        List<Director> diretores = diretoresPorFilme.getOrDefault(movie.movieId, new ArrayList<>());
                        //Se o filme não tiver 2 ou mais realizadores ignora
                        if (diretores.size() < 2){
                            continue;
                        }

                        // Agrupar por último nome
                        Map<String, List<String>> porApelido = new HashMap<>();
                        for (Director d : diretores) {
                            String[] nomePartes = d.directorName.trim().split(" ");
                            String ultimoNome = nomePartes[nomePartes.length - 1];
                            porApelido.computeIfAbsent(ultimoNome, k -> new ArrayList<>()).add(d.directorName);
                        }

                        for (List<String> familia : porApelido.values()) {
                            if (familia.size() >= 2) {
                                for (String nome : familia) {
                                    contadorColaboracoes.put(nome, contadorColaboracoes.getOrDefault(nome, 0) + 1);
                                }
                            }
                        }
                    }
                }

                if (contadorColaboracoes.isEmpty()) {
                    return new Result(true, null, "No results");
                }

                List<Map.Entry<String, Integer>> ordenado = new ArrayList<>(contadorColaboracoes.entrySet());
                ordenado.sort((a, b) -> {
                    int cmp = b.getValue() - a.getValue();
                    if (cmp != 0){
                        return cmp;
                    }
                    return a.getKey().compareTo(b.getKey());
                });

                List<String> resultado = new ArrayList<>();
                for (int i = 0; i < Math.min(6, ordenado.size()); i++) {
                    Map.Entry<String, Integer> entry = ordenado.get(i);
                    resultado.add(entry.getKey() + ":" + entry.getValue());
                }

                return new Result(true, null, String.join("\n", resultado));
            }
            //OBG
            case "INSERT_ACTOR" -> {
                //Recebe o id que queremos que o actor a ser inserido tenha o nome do mesmo e qual o id do filme terá
                //caso exista um id ja existente nos actors.csv manda uma mensagem a dizer erro
                //INSERT_ACTOR <id>;<name>;<gender>;<movie-id>
                String argumentos = command.substring("INSERT_ACTOR".length()).trim();
                String[] partes = argumentos.split(";", 4);
                int idNovo = Integer.parseInt(partes[0]);
                String nomeAtor = partes[1];
                String genero = partes[2];
                int idFilmeNovo = Integer.parseInt(partes[3]);

                for (Actor actor : actors) {
                    if (actor.actorId == idNovo){
                        return new Result(true, null, "Erro");
                    }
                }

                Movie filme  = null;

                for (Movie movie : movies) {
                    if (movie.movieId == idFilmeNovo){
                        filme = movie;
                        break;
                    }
                }

                if (filme == null){
                    return new Result(true, null, "Filme não encontrado");
                }

                //Conta o numero de atores
                int contadorAtores = 0;

                for (Actor actor : actors) {
                    if (actor.movieId == filme.movieId){
                        contadorAtores++;
                    }
                }

                if (contadorAtores >=3){
                    return new Result(true,null,"Filme fechado");
                }

                if (genero.equalsIgnoreCase("M")) {
                    filme.nAtores += 1;
                    genero = "Masculino";
                } else if (genero.equalsIgnoreCase("F")) {
                    filme.nAtrizes += 1;
                    genero = "Feminino";
                }


                Actor actorNovo = new Actor(idNovo,nomeAtor,genero,idFilmeNovo);
                actors.add(actorNovo);

                return new Result(true,null,"OK");

            }
            //OBG
            case "INSERT_DIRECTOR" -> {
                //INSERT_DIRECTOR <id>;<name>;<movie-id>
                String argumentos = command.substring("INSERT_DIRECTOR".length()).trim();
                String[] partes = argumentos.split(";", 3);
                int idNovo = Integer.parseInt(partes[0]);
                String nomeRealizador = partes[1];
                int idFilmeNovo = Integer.parseInt(partes[2]);

                for (Director director : directors) {
                    if (director.directorId == idNovo){
                        return new Result(true,null,"Erro");
                    }
                }

                Movie filme  = null;

                for (Movie movie : movies) {
                    if (movie.movieId == idFilmeNovo){
                        filme = movie;
                        break;
                    }
                }

                if (filme == null){
                    return new Result(true, null, "Filme não encontrado");
                }


                Director directorNovo = new Director(idNovo,nomeRealizador,idFilmeNovo);
                directors.add(directorNovo);
                filme.nRealizadores += 1;


                return new Result(true,null,"OK");
            }
            case "DISTANCE_BETWEEN_ACTORS" -> {
                //DISTANCE_BETWEEN_ACTORS <actor-1>,<actor-2>
                //Conta o grau de separação entre dois atores que varia entre 0 e 1
                //0 quando os mesmos trabalharam juntos no mesmo filme
                //1 quando eles tem um atore em comum dá 1
                //No results quando nao tem atores em comum nem trabalharam em filmes em conjunto

                String[] partes = command.split(" ",2);
                String[] nomes = partes[1].split(",", 2);

                String nomeActor1 = nomes[0].trim();
                String nomeActor2 = nomes[1].trim();

                Actor actor1 = null;
                Actor actor2 = null;

                for (Actor actor : actors) {
                    if (actor.actorName.equals(nomeActor1)){
                        actor1 = actor;
                    }
                    if (actor.actorName.equals(nomeActor2)){
                        actor2 = actor;
                    }
                }


                if (actor1 == null || actor2 == null){
                    return new Result(true,null,"No results");
                }

                HashMap<Integer, HashSet<Integer>> filmeParaAtores = new HashMap<>();

                for (Actor actor : actors) {
                    filmeParaAtores.putIfAbsent(actor.movieId, new HashSet<>());
                    filmeParaAtores.get(actor.movieId).add(actor.actorId);
                }

                for (HashSet<Integer> atoresNoFilme : filmeParaAtores.values()) {
                    if (atoresNoFilme.contains(actor1.actorId) && atoresNoFilme.contains(actor2.actorId)) {
                        return new Result(true, null, "0");
                    }
                }

                // Coletar colegas de ator1 e ator2
                ArrayList<Integer> filmesAtor1 = new ArrayList<>();
                ArrayList<Integer> filmesAtor2 = new ArrayList<>();

                for (Actor a : actors) {
                    if (a.actorId == actor1.actorId) {
                        filmesAtor1.add(a.movieId);
                    } else if (a.actorId == actor2.actorId) {
                        filmesAtor2.add(a.movieId);
                    }
                }

                ArrayList<Integer> colegasAtor1 = new ArrayList<>();
                ArrayList<Integer> colegasAtor2 = new ArrayList<>();

                for (Actor actor : actors) {
                    if (actor.actorId != actor1.actorId && filmesAtor1.contains(actor.movieId)) {
                        colegasAtor1.add(actor.actorId);
                    }
                    if (actor.actorId != actor2.actorId && filmesAtor2.contains(actor.movieId)) {
                        colegasAtor2.add(actor.actorId);
                    }
                }

                for (Integer id : colegasAtor1) {
                    if (colegasAtor2.contains(id)) {
                        return new Result(true, null, "1");
                    }
                }


                return new Result(true,null,"No results");

            }
            //Comando Criativo
            case "TOP_10_MOVIES_WITH_BUDGET_ABOVE" -> {
                // COMANDO CRIATIVO
                // TOP_MOVIES_WITH_BUDGET_ABOVE <minBudget>
                // Devolve os filmes com orçamento superior ao valor indicado, ordenados por orçamento decrescente
                String[] partes = command.split(" ");
                if (partes.length < 2) {
                    return new Result(false, "Falta parâmetro minBudget", null);
                }

                int minBudget = Integer.parseInt(partes[1]);

                List<Movie> filtrados = new ArrayList<>();
                    for (Movie movie : movies) {
                        if (movie.movieBudget > minBudget) {
                            filtrados.add(movie);
                        }
                    }

                if (filtrados.isEmpty()) {
                    return new Result(true, null, "No results");
                }

                filtrados.sort((a, b) -> Integer.compare(b.movieBudget, a.movieBudget));

                List<String> linhas = new ArrayList<>();
                for (int i = 0; i < Math.min(10, filtrados.size()); i++) {
                    Movie m = filtrados.get(i);
                    linhas.add(m.movieName + ":" + m.movieBudget);
                }

                return new Result(true, null, String.join("\n", linhas));
            }
        }
        return result;
    }

    public  static ArrayList getFilmesByGenre(String genre){

        ArrayList<Movie> filmesComGenero = new ArrayList<>();

        for (Genre genre1 : genres) {
            if (genre1.genreName == genre){
                for (GenresMovies genresMovies : genresMoviesList) {
                    if (genresMovies.genreId == genre1.genreId){
                        for (Movie movie : movies) {
                            filmesComGenero.add(movie);
                        }
                    }
                }
            }
        }

        return filmesComGenero;
    }

    public static void main(String[] args) {
        System.out.println("Bem-vindo ao deisiIMDB");

        boolean parseok = parseFiles(new File("test-files"));
        if (!parseok) {
            System.out.println("Erro na leitura dos ficheiros");
            return;
        }

        for (Movie movie : movies) {
            System.out.println(movie);
        }

        Scanner in = new Scanner(System.in);
        String line;

        do {
            System.out.print("> ");
            line = in.nextLine();

            if (line != null && !line.equals("QUIT")){
                Result result = execute(line);
                if (!result.sucess){
                    System.out.println("Erro: " + result.error);
                }else {
                    System.out.println(result.result);
                }
            }

        }while (line != null && !line.equals("QUIT"));

    }
}
