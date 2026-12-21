package repository;

import model.Cinema;
import model.Film;
import model.Genre;
import model.Search;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class FilmRepository implements Search {
    private ArrayList<Film> filmList = new ArrayList<Film>();

    public void createFilm(String title, int durationTime, int ageLimit, String langugage, String director, Genre genre){
        Film film = new Film(title, durationTime, ageLimit,langugage, director, genre);
        filmList.add(film);
    }

    public void getAllFilms(){
        for(Film film: filmList){
            System.out.println("✧ " + "Titel: " + film.getTitle() + "\n" + "Regissör: " + film.getDirector() + "\n" + "Åldersgräns: " + film.getAgeLimit() + "✧" );
        }
    }

    public ArrayList<Film> getFilmList() {
        return filmList;
    }

    @Override
    public Film search(String title){
        for (Film film : filmList) {
            if (film.getTitle().equalsIgnoreCase(title)) {
                return film;
            }
        }
        return null;
    }
}
