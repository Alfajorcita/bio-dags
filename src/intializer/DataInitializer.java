package intializer;

import model.Film;
import repository.CinemaRepository;
import repository.FilmRepository;
import repository.ScreeningRepository;

public class DataInitializer {
    private FilmRepository filmRepository;
    private CinemaRepository cinemaRepository;
    private ScreeningRepository screeningRepository;

    public DataInitializer(FilmRepository filmRepository, CinemaRepository cinemaRepository, ScreeningRepository screeningRepository){
        this.filmRepository = filmRepository;
        this.cinemaRepository = cinemaRepository;
        this.screeningRepository = screeningRepository;
    }

    public void initialize(){

    }
}
