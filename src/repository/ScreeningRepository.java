package repository;

import model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class ScreeningRepository implements Search {
    private ArrayList<MovieScreening> movieScreeningList = new ArrayList<MovieScreening>();

    public void createScreening(Film film, Cinema cinema, LocalTime startTime, LocalDate screeningDate){
        MovieScreening screening = new MovieScreening(film, cinema, startTime, screeningDate);

        movieScreeningList.add(screening);
    }


    @Override
    public MovieScreening search(String title){
        System.out.println("hej");
    }
}
