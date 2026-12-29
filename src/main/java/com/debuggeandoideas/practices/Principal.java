package com.debuggeandoideas.practices;

public class Principal {
    public static void main(String[] args) {
        CollectorsPractice collectorsPractice = new CollectorsPractice();

        // TAREA 1 — countArtistsByCountry

        System.out.println("TAREA 1 — Cantidad de artistas por país");
        collectorsPractice.countArtistsByCountry()
                .forEach((country, count) -> System.out.println(country + " -> " + count));


        // TAREA 2 — getAlbumsByGenre

        System.out.println(" ");
        System.out.println("TAREA 2 — Títulos de álbumes por género (sin duplicados)");
        collectorsPractice.getAlbumsByGenre()
                .forEach((genre, titles) -> System.out.println(genre + " -> " + titles));


        // TAREA 3 — partitionArtistsByAlbumCount
        
        System.out.println(" ");
        System.out.println("TAREA 3 — Artistas con más de 2 álbumes (true) vs 2 o menos (false)");
        collectorsPractice.partitionArtistsByAlbumCount()
                .forEach((moreThanTwo, names) -> System.out.println(moreThanTwo + " -> " + names));
    }
}