public class Auditorium {
    private int theaterNumber;
    private int rows;
    private int seat;
    private int amountOfSeats;
    private boolean isVip;
    private boolean isSeatAvailable;
    private boolean wheelChairAccess;

    public Auditorium(int theaterNumber, int rows, int seat, int amountOfSeats, boolean isVip, boolean wheelChairAccess) {
        this.theaterNumber = theaterNumber;
        this.rows = rows;
        this.seat = seat;
        this.amountOfSeats = amountOfSeats;
        this.isVip = isVip;
        this.isSeatAvailable = true;
        this.wheelChairAccess = wheelChairAccess;
    }
}
