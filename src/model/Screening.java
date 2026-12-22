package model;

public class Screening implements Bookable {
    private Film film;
    private Cinema cinema;
    private String startTime;
    private String screeningDate;
    private int id;
    private int availableSeats;

    public Screening(Film film, Cinema cinema, String startTime, String screeningDate, int id, int availableSeats) {
        this.film = film;
        this.cinema = cinema;
        this.startTime = startTime;
        this.screeningDate = screeningDate;
        this.id = id;
        this.availableSeats = availableSeats;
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

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSets(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    @Override
    public boolean hasAvailableSeats() {
        if (availableSeats > 0) {
            return true;
        } else
            return false;
    }
}

