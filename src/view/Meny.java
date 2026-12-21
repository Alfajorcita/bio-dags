package view;

import model.Cinema;
import model.Film;
import repository.CinemaRepository;
import repository.FilmRepository;

import java.util.Scanner;

public class Meny {
    private static boolean isRunning = true;
    private static final Scanner scanner = new Scanner(System.in);
    private static FilmRepository filmRepository = new FilmRepository();
    private static CinemaRepository cinemaRepository = new CinemaRepository();


    public static void meny() {
        while(isRunning) {
        System.out.println("✦ ✧ Välkommen till BioDags ✧ ✦");
        System.out.println("1. Sök film");
        System.out.println("2. Sök biografer");
        System.out.println("3. Avsluta");

        int answer = scanner.nextInt();
        scanner.nextLine();


        switch (answer) {
            case 1 -> pickMovie();
            case 2 -> pickCinema();
            case 3 -> isRunning = false;

            }
        }
    }

    static void pickMovie() {
        System.out.println("1. Visa alla filmer");
        System.out.println("2. Sök på titel");
        int answer = scanner.nextInt();
        scanner.nextLine();

        switch (answer) {
            case 1 -> filmRepository.getAllFilms();
            case 2 -> {
                System.out.println("Skriv titel ");
                String titleSearch = scanner.nextLine();
                Film film = filmRepository.search(titleSearch);

                if (film != null) {
                    System.out.println("Filmen hittades!");
                    System.out.println("Titel: " + film.getTitle());
                    System.out.println("1. Se tillgängliga visningar");
                    System.out.println("2. Tillbaka till meny");

                    int val = scanner.nextInt();
                    scanner.nextLine();

                    switch (val){
                        case 1 -> System.out.println("hej");
                        case 2 -> meny();
                    }

                } else {
                    System.out.println("Ingen film hittades.");
                }
            }
            case 3 -> isRunning = false;
        }
    }

    static void pickCinema(){
        System.out.println("1. Visa alla biograf");
        System.out.println("2. Sök på namn");
        int answer = scanner.nextInt();
        scanner.nextLine();

        switch (answer) {
            case 1 -> cinemaRepository.getAllCinemas();
            case 2 -> {
                System.out.println("Skriv namn");
                String titleSearch = scanner.nextLine();
                Cinema cinema = cinemaRepository.search(titleSearch);

                if (cinema != null) {
                    System.out.println("Biografen hittades!");
                    System.out.println("Namn: " + cinema.getName());
                } else {
                    System.out.println("Ingen biograf hittades.");
                }
            }
            case 3 -> isRunning = false;
        }
    }
}
