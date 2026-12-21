package model;

public class Booking {
    private Screening movieScreening;
    private int id;
    private static int count = 0;

    public Booking(Screening movieScreening) {
        this.movieScreening = movieScreening;
        this.id = count++;
    }

    public int getId() {
        return id;
    }
}
