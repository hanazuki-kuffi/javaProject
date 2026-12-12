package inheritence.example22;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Song {

    final String artist;
    final String title;
    final String genre;

    public Song(String artist, String title, String genre) {
        this.artist = artist;
        this.title = title;
        this.genre = genre;
    }

    public static void main(String[] args) {

        List<Song> goldenHitsCollection = new ArrayList<>();
        goldenHitsCollection.add(new Song("Tame Impala", "Let it Happen", "Psychedelic pop, Synth-pop, Progressive rock and disco"));
        System.out.println(goldenHitsCollection);
    }

}
