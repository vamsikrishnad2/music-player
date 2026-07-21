import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;


public class Playlist {

    private String name;
    private ArrayList<Song> songs;

    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public int getSongCount() {
    return songs.size();
}
    public void savePlaylist() {
    try {
        FileWriter writer = new FileWriter("playlist.txt");

        for (Song song : songs) {
            writer.write(song.getTitle() + " - " + song.getArtist() + "\n");
        }

        writer.close();
        System.out.println("Playlist saved successfully.");

    } catch (IOException e) {
        System.out.println("Error saving playlist.");
    }
}
    public void addSong(Song song) {
        songs.add(song);
        System.out.println(song.getTitle() + " added to playlist.");
    }

    public void displaySongs() {

        if (songs.isEmpty()) {
            System.out.println("Playlist is empty.");
            return;
        }

        System.out.println("\nPlaylist: " + name);

        for (int i = 0; i < songs.size(); i++) {
            System.out.println((i + 1) + ". " + songs.get(i));
        }
    }

    public Song getSong(int index) {

        if (index >= 0 && index < songs.size()) {
            return songs.get(index);
        }

        return null;
    }

    public int size() {
        return songs.size();
    }
}