import java.util.Scanner;

public class Meny {
    private static boolean isRunning = true;
    private static final Scanner scanner = new Scanner(System.in);
    private static Auditorium auditorium1 = new Auditorium(2, 15, 1, 50, false, true);
    private static Auditorium auditorium2 = new Auditorium(5, 25, 5, 80, false, true);
    private static FilmRepository filmRepository = new FilmRepository();


    static void meny() {
        while(isRunning) {
        System.out.println("✦ ✧ Välkommen till BioDags ✧ ✦");
        System.out.println("1. Sök film");
        System.out.println("2. Sök biografer");
        System.out.println("3. Avsluta");

        int answer = scanner.nextInt();
        scanner.nextLine();

        //test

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
            case 1 -> System.out.println();
            case 2 -> {
                System.out.println("Skriv titel ");
                String titleSearch = scanner.nextLine();
                Film film = filmRepository.searchFilm(titleSearch);

                if (film != null) {
                    System.out.println("Filmen hittades!");
                    System.out.println("Titel: " + film.getTitle());
                } else {
                    System.out.println("Ingen film hittades.");
                }
            }
            case 3 -> isRunning = false;
        }
    }

    static void pickCinema(){
        System.out.println("hjjhjjj");
    }
}
