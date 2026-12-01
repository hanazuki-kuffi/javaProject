package inheritence.example14;

import java.util.Objects;

public class Movie {

    String title;
    int releaseYear;

    public Movie(String title, int releaseYear) {
        this.title = title;
        this.releaseYear = releaseYear;
    }

    public String description() {
        return '"' + title + "\" (" + releaseYear + " год)";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null) return false;
        if (this.getClass() != object.getClass()) return false;
        Movie movie = (Movie) object;
        return Objects.equals(title, movie.title) && Objects.equals(releaseYear, movie.releaseYear);

    }

    @Override
    public int hashCode() {
        return Objects.hash(title, releaseYear);
    }
}
