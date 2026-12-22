package model;

public class Booking {
    private Screening movieScreening;
    private int id;
    private static int count = 1;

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
