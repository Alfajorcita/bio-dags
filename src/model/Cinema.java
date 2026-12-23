package model;

public class Cinema {
    private String name;
    private String address;
    private int openTime;
    private int closeTime;


    public Cinema(String name, String address, int openTime, int closeTime) {
        this.name = name;
        this.address = address;
        this.openTime = openTime;
        this.closeTime = closeTime;
    }

    public String getName() {
        return name;
    }
}
