package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Screening {
    private Film film;
    private Cinema cinema;
    private String startTime;
    private String screeningDate;
    private int id;

    public Screening(Film film, Cinema cinema, String startTime, String screeningDate, int id) {
        this.film = film;
        this.cinema = cinema;
        this.startTime = startTime;
        this.screeningDate = screeningDate;
        this.id = id;
    }

    public Film getFilm() {
        return film;
    }

    public Cinema getCinema() {
        return cinema;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getScreeningDate() {
        return screeningDate;
    }

    public int getId() {
        return id;
    }
}
