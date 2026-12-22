package model;

public class Screening implements Bookable {
    private Film film;
    private Cinema cinema;
    private String startTime;
    private String screeningDate;
    private int id;
    private int seatsAvailable;

    public Screening(Film film, Cinema cinema, String startTime, String screeningDate, int id, int seatsAvailable) {
        this.film = film;
        this.cinema = cinema;
        this.startTime = startTime;
        this.screeningDate = screeningDate;
        this.id = id;
        this.seatsAvailable = seatsAvailable;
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

    public void setSeatsAvailable(int seatsAvailable) {
        this.seatsAvailable = seatsAvailable;
    }

    public int getSeatsAvailable() {
        return seatsAvailable;
    }

    @Override
    public boolean hasAvailableSeats() {
        if (seatsAvailable > 0) {
            return true;
        } else
            return false;
        }

    }




