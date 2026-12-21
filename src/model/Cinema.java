package model;

public class Cinema {
    private String name;
    private String address;
    private int openTime;
    private int closeTime;
    private int id;


    public Cinema(String name, String address, int openTime, int closeTime, int id) {
        this.name = name;
        this.address = address;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.id = id;
    }

    public String getName() {
        return name;
    }
}
