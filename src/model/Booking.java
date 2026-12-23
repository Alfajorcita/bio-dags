package model;

public class Booking {
    private static int count = 1;
    private Screening movieScreening;
    private int id;

    public Booking(Screening movieScreening) {
        this.movieScreening = movieScreening;
        this.id = count++;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Bokningsnummer: " + id +
                "\n" + movieScreening.getFilm().toString();
    }
}
