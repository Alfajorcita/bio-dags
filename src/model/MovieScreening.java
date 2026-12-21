package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class MovieScreening {
    private Film film;
    private Cinema cinema;
    private LocalTime startTime;
    private LocalDate screeningDate;

    public MovieScreening(Film film, Cinema cinema, LocalTime startTime, LocalDate screeningDate) {
        this.film = film;
        this.startTime = startTime;
        this.screeningDate = screeningDate;
    }
}
