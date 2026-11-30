package inheritence.example13;

import java.util.Objects;

public class Song {

    public String title;
    public String artist;
    public String songwriter;

    public Song(String title, String artist, String songwriter) {
        this.title = title;
        this.artist = artist;
        this.songwriter = songwriter;

    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;// проверяем рефлексивность ✅
        if (object == null) return false; // проверяем на неравенство пустой ссылке ✅
        if (this.getClass() != object.getClass()) return false; // // проверяем на правильное сравнение объектов одного класса
        Song song = (Song) object;
        return Objects.equals(title, song.title) && Objects.equals(artist, song.artist) && Objects.equals(songwriter, song.songwriter);
    }
}
