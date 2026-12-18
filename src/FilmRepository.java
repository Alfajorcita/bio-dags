import java.util.ArrayList;

public class FilmRepository {
    private ArrayList<Film> filmList = new ArrayList<Film>();

    Film film1 = new Film("Harry Potter", 220, 12, "English", "Chris Columbus", Genre.FANTASY);
    Film film2 = new Film("AVANGERS", 220, 15, "English", "Chris Columbus", Genre.SCI_FI);

    public FilmRepository() {
        filmList.add(film1);
        filmList.add(film2);
    }

    public Film searchFilm(String title){
        for (Film film : filmList) {
            if (film.getTitle().equalsIgnoreCase(title)) {
                return film;
            }
        }
        return null;
    }
}
