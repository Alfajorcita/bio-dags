package controller;

import model.*;
import view.CinemaView;

import java.util.ArrayList;

public class CinemaController {

    private ArrayList<Cinema> cinemaList = new ArrayList<>();
    private ArrayList<Film> filmList = new ArrayList<>();
    private ArrayList<Screening> screeningList = new ArrayList<>();
    private ArrayList<Booking> bookingList = new ArrayList<>();
    private CinemaView view = new CinemaView();

    public CinemaController() {
        Film film1 = new Film("Harry Potter", 220, 15, "English", "Chris Columbus", Genre.FANTASY, 1);
        Film film2 = new Film("Titanic", 260, 7, "English", "James Cameron", Genre.ROMANCE, 2);

        Cinema cinema1 = new Cinema("Bio Rio", "Hornstulls strand 3, 117 39 Stockholm", 8, 22, 1);
        Cinema cinema2 = new Cinema("Zita Folkets Bio", "Birger Jarlsgatan 37, 111 45 Stockholm", 9, 23, 2);

        filmList.add(film1);
        filmList.add(film2);

        cinemaList.add(cinema1);
        cinemaList.add(cinema2);

        screeningList.add(new Screening(film1, cinema1, "12:00", "2 December", 1, 50));
        screeningList.add(new Screening(film2, cinema1, "18:00", "16 December", 2, 40));
        screeningList.add(new Screening(film1, cinema2, "22:00", "10 December", 3, 60));
        screeningList.add(new Screening(film2, cinema2, "10:00", "10 December", 4, 30));

    }

    public void start() {
        boolean isRunning = true;
        while (isRunning) {
            view.showMenu();

            int answer = view.getChoice();

            switch (answer) {
                case 1 -> showAllFilms();
                case 2 -> showAllCinemas();
                case 3 -> showAllScreenings();
                case 4 -> bookScreening();
                case 5 -> isRunning = false;
                default -> view.showMessage("Välj en siffra mellan 1-5");
            }
        }
    }

    public void showAllFilms() {
        for (Film film : filmList) {
            System.out.println(film.getTitle());
        }
    }

    public void showAllCinemas() {
        for (Cinema cinema : cinemaList) {
            System.out.println(cinema.getName());
        }
    }

    public void showAllScreenings() {
        for (Screening screening : screeningList) {
            if (screening.hasAvailableSeats()) {
                System.out.println(screening.getId() + ". " + "Film: " + screening.getFilm().getTitle() + "\nBiograf: " + screening.getCinema().getName() + "\nTid: " + screening.getStartTime() + "\nDatum: " + screening.getScreeningDate() + "\n\n");
            }
        }
    }

    public void bookScreening() {
        showAllScreenings();

        view.showMessage("Välj filmvisningens nummer");
        int id = view.getChoice();

        Screening pickedScreening = findScreeningById(id);

        if (pickedScreening == null) {
            view.showMessage("Tyvärr finns det ingen filmvisning för ditt val!");
            return;
        }

        view.showMessage("Visningen har: " + pickedScreening.getAvailableSeats() + " lediga platser");

        view.showMessage("Hur många vill du boka?");
        int seats = view.getChoice();

        if (pickedScreening.getAvailableSeats() >= seats && seats > 0) {
            int availableSeats = pickedScreening.getAvailableSeats();
            pickedScreening.setAvailableSets(availableSeats - seats);
        } else {
            view.showMessage("Finns inte tillräckligt med platser tyvärr!");
            return;
        }

        Booking booking = new Booking(pickedScreening);
        view.showMessage("Bokningen är genomförd");
        view.showMessage(booking.toString());

    }

    public Screening findScreeningById(int id) {
        for (Screening screening : screeningList) {
            if (screening.getId() == id) {
                return screening;
            }
        }
        return null;
    }
}
