package com.debuggeandoideas;

import com.debuggeandoideas.excerices.CollectorsExercise;

public class Main {
    public static void main(String[] args) {
        CollectorsExercise collectorsExercise = new CollectorsExercise();

        // EJERCICIO 1 — groupingBy

        System.out.println("EJERCICIO 1 — groupingBy: Artistas agrupados por género y ordenados por nombre");
        collectorsExercise.groupArtistsByGenreSorted()
                .forEach((genre, artists) -> System.out.println(genre + " -> " + artists));


        // EJERCICIO 2 — groupingBy + counting

        System.out.println(" ");
        System.out.println("EJERCICIO 2 — groupingBy + counting: Total de canciones por género");
        collectorsExercise.countSongsByGenre()
                .forEach((genre, count) -> System.out.println(genre + " -> " + count));


        // EJERCICIO 3 — groupingBy + mapping

        System.out.println(" ");
        System.out.println("EJERCICIO 3 — groupingBy + mapping: Títulos de álbumes por género (sin duplicados)");
        collectorsExercise.getAlbumTitlesByGenre()
                .forEach((genre, titles) -> System.out.println(genre + " -> " + titles));


        // EJERCICIO 4 — groupingBy + summarizingLong

        System.out.println(" ");
        System.out.println("EJERCICIO 4 — groupingBy + summarizingLong: Estadísticas de reproducciones por género (artistas con > 2 álbumes)");
        collectorsExercise.getReproductionStatsByGenre()
                .forEach((genre, stats) -> System.out.println(genre + " -> " + stats));


        // EJERCICIO 5 — partitioningBy

        System.out.println(" ");
        System.out.println("EJERCICIO 5 — partitioningBy: Artistas de UK (true) vs resto (false)");
        collectorsExercise.partitionArtistsByUK()
                .forEach((isUK, count) -> System.out.println(isUK + " -> " + count));


        // EJERCICIO 6 — toMap

        System.out.println(" ");
        System.out.println("EJERCICIO 6 — toMap: Total de canciones por artista");
        collectorsExercise.getArtistSongCount()
                .forEach((artistName, count) -> System.out.println(artistName + " -> " + count));


        // EJERCICIO 7 — joining

        System.out.println(" ");
        System.out.println("EJERCICIO 7 — joining: Títulos de álbumes por género separados por \" | \"");
        collectorsExercise.getAlbumTitlesJoinedByGenre()
                .forEach((genre, titlesJoined) -> System.out.println(genre + " -> " + titlesJoined));


        // EJERCICIO 8 — collectingAndThen

        System.out.println(" ");
        System.out.println("EJERCICIO 8 — collectingAndThen: Mensaje con el total de artistas");
        System.out.println(collectorsExercise.getTotalArtistsMessage());
    }
}