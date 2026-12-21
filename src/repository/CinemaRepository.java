package repository;

import model.Cinema;
import model.Film;
import model.Genre;
import model.Search;

import java.util.ArrayList;

public class CinemaRepository implements Search {
    private ArrayList<Cinema> cinemaList = new ArrayList<Cinema>();

    public void createCinema(String name, String address, int openTime, int closeTime){
        Cinema cinema = new Cinema(name, address, openTime, closeTime);
        cinemaList.add(cinema);
    }

    public void getAllCinemas() {
        for(Cinema cinema: cinemaList){
            System.out.println(cinema.getName());
        }

    }

    @Override
    public Cinema search(String name){
        for(Cinema cinema: cinemaList){
            if(cinema.getName().equalsIgnoreCase(name)){
                return cinema;
            }
        }
        return null;
    }

}
