import java.util.ArrayList;

public class MusicLibrary {

    private ArrayList<Song> songs;

    public MusicLibrary() {
        songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public void displaySongs() {
        if (songs.isEmpty()) {
            System.out.println("No songs in the library.");
            return;
        }

        System.out.println("\n----- Music Library -----");
        for (int i = 0; i < songs.size(); i++) {
            System.out.println((i + 1) + ". " + songs.get(i));
        }
    }
         public void searchSong(String keyword) {

    boolean found = false;

    for (Song song : songs) {

        if (song.getTitle().toLowerCase().contains(keyword.toLowerCase())
                || song.getArtist().toLowerCase().contains(keyword.toLowerCase())) {

            System.out.println(song);
            found = true;
        }
    }

    if (!found) {
        System.out.println("No matching song found.");
    }
}
    public Song getSong(int index) {
        if (index >= 0 && index < songs.size()) {
            return songs.get(index);
        }
        return null;
    }

    public int getSongCount() {
        return songs.size();
    }
}