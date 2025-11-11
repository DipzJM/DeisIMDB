package pt.ulusofona.aed.deisimdb;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.util.ArrayList;


public class TestMain {

    @BeforeEach
    public void limparDados() {
        Main.movies.clear();
        Main.actors.clear();
        Main.directors.clear();
        Main.genres.clear();
        Main.movieVotesList.clear();
    }

    @Test
    public void testParseFiles_LeituraSucesso() {
        File pastaFicheiros = new File("test-files");
        boolean resultado = Main.parseFiles(pastaFicheiros);

        Assertions.assertTrue(resultado, "parseFiles deveria retornar true para ficheiros válidos");
    }

    @Test
    public void testParseFiles_ValidFilesAndGetObjects() {

        File pastaFicheiros = new File("test-files");

        boolean sucesso = Main.parseFiles(pastaFicheiros);
        Assertions.assertTrue(sucesso, "parseFiles deve retornar true");


        ArrayList<Movie> filmes = Main.getObjects(TipoEntidade.FILME);
        ArrayList<Actor> atores = Main.getObjects(TipoEntidade.ATOR);
        ArrayList<Director> realizadores = Main.getObjects(TipoEntidade.REALIZADOR);
        ArrayList<Genre> generos = Main.getObjects(TipoEntidade.GENERO_CINEMATOGRAFICO);
        ArrayList<MovieVotes> votos = Main.movieVotesList;

        Assertions.assertNotNull(filmes, "A Lista de filmes está nula");
        Assertions.assertNotNull(atores, "A Lista de atores está nula");
        Assertions.assertNotNull(realizadores, "A Lista de realizadores está nula");
        Assertions.assertNotNull(generos, "A Lista de generos está nula");
        Assertions.assertNotNull(votos, "A Lista de votos está nula");


    }

    @Test
    public void testToString_FilmeIdMaiorIgual1000() {
        Movie filme = new Movie(1000, "Grande Filme", 120.0, 1000000, "2023-05-01", 3, 2, 10, 5);
        String esperado = "1000 | Grande Filme | 2023-05-01 | 3 | 2 | 10 | 5";
        Assertions.assertEquals(esperado, filme.toString());
    }

    @Test
    public void testToString_FilmeIdMenor1000() {
        Movie filme = new Movie(999, "Pequeno Filme", 90.0, 500000, "2022-11-11",
                "Action,Drama", "Director1,Director2", 8, 4);
        String esperado = "999 | Pequeno Filme | 2022-11-11 | Action,Drama | Director1,Director2 | 8 | 4";
        Assertions.assertEquals(esperado, filme.toString());
    }

    @Test
    public void testToString_Actor() {
        Actor ator = new Actor(1234, "Maria Silva", "Feminino", 50);
        String esperado = "1234 | Maria Silva | Feminino | 50";
        Assertions.assertEquals(esperado, ator.toString());
    }

    @Test
    public void testToString_Director() {
        Director diretor = new Director(4321, "João Pereira", 100);
        String esperado = "4321 | João Pereira | 100";
        Assertions.assertEquals(esperado, diretor.toString());
    }

    @Test
    public void testToString_Genero() {
        Genre genero = new Genre(10, "Comédia");
        String esperado = "10 | Comédia";
        Assertions.assertEquals(esperado, genero.toString());
    }


    @Test
    public void testCommand_Invalid(){
        String commando = "Comando Invalido";
        String commando2 = "HELP1";
        Result resultado = Main.execute(commando);
        Result resultado2 = Main.execute(commando2);

        Assertions.assertEquals("Comando invalido",resultado.error);
        Assertions.assertEquals("Comando invalido",resultado2.error);
    }

    @Test
    public void testCountMoviesMonthYear(){
        Movie filme1 = new Movie(
                1,
                "Filme Teste",
                100.0,
                50000,
                "2020-01-01",
                "",
                "",
                0,
                0
        );
        Movie filme2 = new Movie(
                2,
                "Filme Teste",
                100.0,
                50000,
                "2020-01-01",
                "",
                "",
                0,
                0
        );
        Main.movies.add(filme1);
        Main.movies.add(filme2);

        String command = "COUNT_MOVIES_MONTH_YEAR 1 2020";
        Result resultado = Main.execute(command);
        Assertions.assertEquals("2",resultado.result);
        Assertions.assertTrue(resultado.sucess,"O resultado deve dar TRUE");
    }

    @Test
    public void testCountMoviesDirector(){
        Director director1 = new Director(1,"Joao Maia",680);
        Director director2 = new Director(2,"Manuel Maia",80);

        Main.directors.add(director1);
        Main.directors.add(director2);

        String command = "COUNT_MOVIES_DIRECTOR Joao Maia";
        Result resultado = Main.execute(command);

        Assertions.assertTrue(resultado.sucess,"O resultado tem de dar TRUE");
        Assertions.assertEquals("1",resultado.result);

        String command2 = "COUNT_MOVIES_DIRECTOR Joao";
        Result resultado2 = Main.execute(command2);

        Assertions.assertTrue(resultado.sucess,"O resultado tem de dar TRUE");
        Assertions.assertEquals("0",resultado2.result);


    }

    @Test
    public void testCountActorsIn2Years(){
        Main.movies.add(new Movie(1, "Movie A", 100.0, 10000, "2020-01-01", "", "", 0, 0));
        Main.movies.add(new Movie(2, "Movie B", 100.0, 10000, "2021-01-01", "", "", 0, 0));
        Actor ator1 = new Actor(1,"John","M",1);
        Actor ator2 = new Actor(1,"John","M",2);

        Main.actors.add(ator1);
        Main.actors.add(ator2);

        Result resultado =Main.execute("COUNT_ACTORS_IN_2_YEARS 1994 2000");
        Result resultado2 =Main.execute("COUNT_ACTORS_IN_2_YEARS 2020 2021");

        Assertions.assertEquals("0",resultado.result);
        Assertions.assertEquals("1",resultado2.result);
    }

    @Test
    public void testCountMoviesBetweenYearsWithNActors(){
        Main.movies.add(new Movie(1, "Movie 2019", 90.0, 10000, "2019-06-01", "", "", 2, 1));
        Main.movies.add(new Movie(1, "Movie 2020", 90.0, 10000, "2020-06-01", "", "", 2, 1));
        Main.movies.add(new Movie(1, "Movie 2021", 90.0, 10000, "2021-06-01", "", "", 2, 4));

        Result result = Main.execute("COUNT_MOVIES_BETWEEN_YEARS_WITH_N_ACTORS 2019 2022 4 7");
        Result result2 = Main.execute("COUNT_MOVIES_BETWEEN_YEARS_WITH_N_ACTORS 2018 2022 2 5");

        Assertions.assertEquals("1",result.result);
        Assertions.assertEquals("2",result2.result);

    }

    @Test
    public void testGetMoviesActorYear(){
        Main.movies.add(new Movie(1, "Alpha", 90.0, 10000, "2019-06-01", "", "", 2, 1));
        Actor ator1 = new Actor(1,"John","M",1);
        Main.actors.add(ator1);

        Result result = Main.execute("GET_MOVIES_ACTOR_YEAR 2019 John");

        Assertions.assertTrue(result.sucess,"Esperado TRUE");
        Assertions.assertEquals("Alpha",result.result);

        Result resultNoResults = Main.execute("GET_MOVIES_ACTOR_YEAR 2020 John");

        Assertions.assertTrue(resultNoResults.sucess,"Esperado False");
        Assertions.assertEquals("No results",resultNoResults.result);
    }

    @Test
    public void testGetMoviesWithActorContaining(){
        Main.movies.add(new Movie(1, "Zebra", 90.0, 8000, "2020-01-01", "", "", 0, 0));
        Main.movies.add(new Movie(2, "Apple", 95.0, 9000, "2021-01-01", "", "", 0, 0));

        Main.actors.add(new Actor(1, "Jackson Smith", "Masculino", 1));
        Main.actors.add(new Actor(2, "Son Smith", "Masculino", 1));

        Result result = Main.execute("GET_MOVIES_WITH_ACTOR_CONTAINING son");

        Assertions.assertEquals("Zebra",result.result);

    }

    @Test
    public void testInsertActress_Sucess(){
        Movie filmeExistente = new Movie(
                1,
                "Filme Teste",
                100.0,
                50000,
                "2020-01-01",
                "",
                "",
                0,
                0
        );
        Main.movies.add(filmeExistente);

        String commando = "INSERT_ACTOR 50;Jane Doe;F;1";

        Result resultado = Main.execute(commando);

        Assertions.assertEquals("OK",
                resultado.result);
        Assertions.assertEquals(0,filmeExistente.nAtores);
        Assertions.assertEquals(1,filmeExistente.nAtrizes);
    }

    @Test
    public void testInsertActor_Sucess(){
        Movie filmeExistente = new Movie(
                1,
                "Filme Teste",
                100.0,
                50000,
                "2020-01-01",
                "",
                "",
                0,
                0
        );
        Main.movies.add(filmeExistente);

        String commando = "INSERT_ACTOR 2;John;M;1";

        Result resultado = Main.execute(commando);

        Assertions.assertEquals("OK",
                resultado.result);
        Assertions.assertEquals(1,filmeExistente.nAtores);
        Assertions.assertEquals(0,filmeExistente.nAtrizes);
    }

    @Test
    public void testGetActorsByDirector(){
        Main.movies.add(new Movie(1, "Film A", 100.0, 10000, "2020-01-01", "", "", 0, 0));
        Main.movies.add(new Movie(2, "Film B", 100.0, 10000, "2021-01-01", "", "", 0, 0));
        Main.movies.add(new Movie(3, "Film C", 100.0, 10000, "2022-01-01", "", "", 0, 0));


        Main.directors.add(new Director(1, "Maria Smith", 1));


        Main.actors.add(new Actor(1, "Ana", "Feminino", 1));
        Main.actors.add(new Actor(2, "Bob", "Masculino", 2));
        Main.actors.add(new Actor(3, "Carla", "Feminino", 3));

        Result result = Main.execute("GET_ACTORS_BY_DIRECTOR 1 Maria Smith");

        Assertions.assertEquals("Ana:1", result.result);

        Result resultaNoResults = Main.execute("GET_ACTORS_BY_DIRECTOR 2 Maria Smith");
        Assertions.assertEquals("No results",resultaNoResults.result);
    }

    @Test
    public void testTopMonthMovieCount(){
        Main.movies.add(new Movie(2, "Movie Jan 2", 90.0, 8000, "2021-01-20", "", "", 0, 0));
        Main.movies.add(new Movie(3, "Movie Mar", 90.0, 8000, "2021-03-05", "", "", 0, 0));
        Main.movies.add(new Movie(4, "Movie Mar 2", 90.0, 8000, "2021-03-15", "", "", 0, 0));
        Main.movies.add(new Movie(5, "Movie Mar 3", 90.0, 8000, "2021-03-25", "", "", 0, 0));

        //Linha na qual vai ser ignorado pelo programa
        Main.movies.add(new Movie(6, "Movie 2020", 90.0, 8000, "2020-01-01", "", "", 0, 0));

        Result result = Main.execute("TOP_MONTH_MOVIE_COUNT 2021");

        Assertions.assertTrue(result.sucess,"Espectável que seja TRUE");
        Assertions.assertEquals("3:3",result.result);

        Result resultNoResults = Main.execute("TOP_MONTH_MOVIE_COUNT 2010");

        Assertions.assertTrue(resultNoResults.sucess,"Espectável que seja TRUE");
        Assertions.assertEquals("No results",resultNoResults.result);

    }


    @Test
    public void testInsertActorID_InvalidFormat(){
        Movie filmeExistente = new Movie(
                1,
                "Filme Teste",
                100.0,
                50000,
                "2020-01-01",
                "",
                "",
                0,
                0
        );

        Main.actors.add(new Actor(3, "Outro Ator", "M", 1));
        Main.movies.add(filmeExistente);

        String commando = "INSERT_ACTOR 3;Jane Doe;F;1";

        Result resultado = Main.execute(commando);

        Assertions.assertEquals("Erro",resultado.result,"Erro pois o id inserido para o ator novo já existe");
    }

    @Test
    public void testInsertDirector_Sucess(){
        Movie filmeExistente = new Movie(
                1,
                "Filme Teste",
                100.0,
                50000,
                "2020-01-01",
                "",
                "",
                0,
                0
        );
        Main.movies.add(filmeExistente);

        String commando = "INSERT_DIRECTOR 1;Jane Doe;1";

        Result resultado = Main.execute(commando);

        String commandoCountMoviesDirector = "COUNT_MOVIES_DIRECTOR Jane Doe";
        Result resultadoCount = Main.execute(commandoCountMoviesDirector);


        Assertions.assertEquals(1,Integer.parseInt(resultadoCount.result));
        Assertions.assertEquals("OK",resultado.result);
    }

    @Test
    public void testInsertDirector_InvalidFormat(){
        Movie filmeExistente = new Movie(
                1,
                "Filme Teste",
                100.0,
                50000,
                "2020-01-01",
                "",
                "",
                0,
                0
        );
        Main.movies.add(filmeExistente);

        String commando = "INSERT_DIRECTOR 3;Jane Doe;1";
        Main.directors.add(new Director(3, "Outro Ator",1));

        Result resultado = Main.execute(commando);

        Assertions.assertEquals("Erro",resultado.result);
    }

    @Test
    public void testCreativeCommand() {
        Main.movies.add(new Movie(1, "War of Worlds", 100.0, 8000, "2020-01-01", "", "", 0, 0));
        Main.movies.add(new Movie(2, "War Dogs", 100.0, 900, "2020-05-01", "", "", 0, 0));
        Main.movies.add(new Movie(3, "Cold War", 100.0, 100000, "2021-03-01", "", "", 0, 0));
        Main.movies.add(new Movie(4, "Love and War", 100.0, 1000, "2022-07-01", "", "", 0, 0));
        Main.movies.add(new Movie(5, "Silent War", 100.0, 1000, "2022-08-01", "", "", 0, 0));

        String comando1 = "TOP_10_MOVIES_WITH_BUDGET_ABOVE 900";
        String comando2 = "TOP_10_MOVIES_WITH_BUDGET_ABOVE 10000";
        Result resultado1 = Main.execute(comando1);
        Result resultado2 = Main.execute(comando2);
        String esperado1 = "Cold War:100000\n" +
                           "War of Worlds:8000\n" +
                           "Love and War:1000\n" +
                           "Silent War:1000";
        String esperado2 = "Cold War:100000";
        Assertions.assertEquals(esperado1,resultado1.result);
        Assertions.assertEquals(esperado2,resultado2.result);
    }

    @Test
    public void testTop6DirectorsWithinFamily(){
        Main.movies.add(new Movie(1, "War of Worlds", 100.0, 8000, "2020-01-01", "", "John Maia", 0, 0));

        Main.directors.add(new Director(1, "John Maia", 1));
        Main.directors.add(new Director(2, "Joao Maia", 1));

        Result resultado = Main.execute( "TOP_6_DIRECTORS_WITHIN_FAMILY 2000 2025");

        Assertions.assertEquals("Joao Maia:1\nJohn Maia:1",resultado.result,"Devia de ser\n Joao Maia:1\nJohn Maia:1 ");
    }



    //TESTES A SEREM FEITOS

    /*
    * testGetTop4YearsWithMoviesContaining
    * testTopVotedActors
    * testTopMoviesWithMoreGender
    * testTopMoviesWithGenderBias
    * testTop6DirectorsWithinFamily
    * testDistanceBetweenActors
    * */




}