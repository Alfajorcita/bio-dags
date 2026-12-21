package model;

public class Film {
    private String title;
    private int durationTime;
    private int ageLimit;
    private String language;
    private String director;
    private Genre genre;

    public Film(String title, int durationTime, int ageLimit, String language, String director, Genre genre) {
        this.title = title;
        this.durationTime = durationTime;
        this.ageLimit = ageLimit;
        this.language = language;
        this.director = director;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationTime() {
        return durationTime;
    }

    public int getAgeLimit() {
        return ageLimit;
    }

    public String getLanguage() {
        return language;
    }

    public String getDirector() {
        return director;
    }

    public Genre getGenre() {
        return genre;
    }
}
