package controller;

import model.*;
import view.CinemaView;

import java.util.ArrayList;
import java.util.InputMismatchException;

public class CinemaController {

    private ArrayList<Cinema> cinemaList = new ArrayList<>();
    private ArrayList<Film> filmList = new ArrayList<>();
    private ArrayList<Screening> screeningList = new ArrayList<>();
    private ArrayList<Booking> bookingList = new ArrayList<>();
    private CinemaView view = new CinemaView();

    public void start() {
        boolean isRunning = true;
        while(isRunning){
            view.meny();

                int answer = view.getChoice();

            switch(answer) {
                case 1 -> showAllFilms();
                case 2 -> showAllCinemas();
                case 3 -> showAllScreenings();
                case 4 -> bookScreening();
                case 5 -> isRunning = false;
                default -> view.showMessage("Välj en siffra mellan 1-5");
            }
        }
    }

    public CinemaController(){
        Film film1 = new Film("Harry Potter", 220, 15, "English", "Pelle", Genre.FANTASY, 1 );
        Film film2 = new Film("Titanic", 260, 7, "English", "Pelle", Genre.ROMANCE , 2);

        Cinema cinema1 = new Cinema("Bio rio", "Bioriovägen 1, 123123 Stockholm", 8, 22, 1);
        Cinema cinema2 = new Cinema("Bio Zeta", "Zetavägen 1, 123123 Stockholm", 9, 23, 2);

        filmList.add(film1);
        filmList.add(film2);

        cinemaList.add(cinema1);
        cinemaList.add(cinema2);

        screeningList.add(new Screening(film1, cinema1, "12:00", "2 December", 1, 50));
        screeningList.add(new Screening(film2, cinema1, "18:00", "16 December", 2, 40));
        screeningList.add(new Screening(film1, cinema2, "22:00", "10 December", 3, 60));
        screeningList.add(new Screening(film2, cinema2, "10:00", "10 December", 4, 30));

    }

    public void showAllFilms(){
        for(Film film: filmList){
            System.out.println(film.getTitle());
        }
    }

    public void showAllCinemas(){
        for(Cinema cinema: cinemaList){
            System.out.println(cinema.getName());
        }
    }

    public void showAllScreenings(){
        for(Screening screening: screeningList) {
            if (screening.hasAvailableSeats()) {
                System.out.println(screening.getId() + ". " + "Film: " + screening.getFilm().getTitle() + "\nBiograf: " + screening.getCinema().getName() + "\nTid: " + screening.getStartTime() + "\nDatum: " + screening.getScreeningDate() + "\n\n");
            }
        }
    }

    public void bookSeats(int seats, Screening screening){
        if(screening.getSeatsAvailable() >= seats && seats > 0) {
            int availableSeats = screening.getSeatsAvailable();
            screening.setSeatsAvailable(availableSeats - seats);
        } else {
                view.showMessage("Finns inte tillräckligt med platser");
            }
    }

    public void bookScreening(){
        showAllScreenings();

        view.showMessage("Välj filmvisningens nummer");
        int id = view.getChoice();

        for(Screening screening : screeningList){
            if(screening.getId() == id){
                view.showMessage("Hur många biljetter vill du boka? ");
                int seats = view.getChoice();
                bookSeats(seats, screening);
                    Booking newBooking  = new Booking(screening);
                    bookingList.add(newBooking);

                    view.showMessage("Bokningen är genomförd");
                    view.showMessage(newBooking.toString());

                    System.out.println(screening.getSeatsAvailable());

                    return;
            } else {
                view.showMessage("Fanns ingen filmvisining för valet!");
            }
        }
        view.showMessage("Bokningen gick inte att genomföra");
    }
}
