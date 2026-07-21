import java.util.Scanner;
public class MusicPlayer {
    private Playlist playlist;
    private int currentSongIndex = -1;

    private MusicLibrary library;
    private AudioPlayer player;
    private Scanner scanner;

    public MusicPlayer() {
        playlist = new Playlist("My Favorites");
        library = new MusicLibrary();
        player = new AudioPlayer();
        scanner = new Scanner(System.in);

        library.addSong(new Song("Song 1", "Artist 1", "songs/song1.wav"));
        library.addSong(new Song("Song 2", "Artist 2", "songs/song2.wav"));
        library.addSong(new Song("Song 3", "Artist 3", "songs/song3.wav"));
    }

    public void start() {

        while (true) {

            System.out.println("1. Show Songs");
System.out.println("2. Play Song");
System.out.println("3. Pause Song");
System.out.println("4. Resume Song");
System.out.println("5. Stop Song");
System.out.println("6. Next Song");
System.out.println("7. Previous Song");
System.out.println("8. Add Song to Playlist");
System.out.println("9. View Playlist");
System.out.println("10. Play Song from Playlist");
System.out.println("11. Search Song");
System.out.println("12. Save Playlist");
System.out.println("13. Exit");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    library.displaySongs();
                    break;

                case 2:
                    library.displaySongs();
                    System.out.print("Enter song number: ");
                    int num = scanner.nextInt();

                    currentSongIndex = num - 1;

                    Song song = library.getSong(currentSongIndex);

                    if (song != null) {
                    player.play(song.getFilePath());
                 } else {
                 System.out.println("Invalid Song!");
                 }
                 break;

                case 3:
                    player.pause();
                    break;

                case 4:
                    player.resume();
                    break;

                case 5:
                    player.stop();
                    break;
                   case 6:

    if (currentSongIndex < library.getSongCount() - 1) {

        currentSongIndex++;

        Song nextSong = library.getSong(currentSongIndex);

        player.play(nextSong.getFilePath());

    } else {

        System.out.println("This is the last song.");

    }

    break;
             case 7:

    if (currentSongIndex > 0) {

        currentSongIndex--;

        Song previousSong = library.getSong(currentSongIndex);

        player.play(previousSong.getFilePath());

    } else {

        System.out.println("This is the first song.");

    }

    break;

case 8:
    library.displaySongs();
    System.out.print("Enter song number to add to playlist: ");
    int songNumber = scanner.nextInt();

    Song playlistSong = library.getSong(songNumber - 1);

    if (playlistSong != null) {
        playlist.addSong(playlistSong);
    } else {
        System.out.println("Invalid song!");
    }
    break;

case 9:
    playlist.displaySongs();
    break;

case 10:
    playlist.displaySongs();

    System.out.print("Enter playlist song number: ");
    int playlistChoice = scanner.nextInt();

    Song selectedSong = playlist.getSong(playlistChoice - 1);

    if (selectedSong != null) {
        player.play(selectedSong.getFilePath());
    } else {
        System.out.println("Invalid song!");
    }
    break;
case 11:
    scanner.nextLine(); // Clear input buffer

    System.out.print("Enter song title or artist: ");
    String keyword = scanner.nextLine();

    library.searchSong(keyword);
    break;
case 12:
    playlist.savePlaylist();
    break;

case 13:
    player.stop();
    System.out.println("Thank you for using My Player!");
    return;
        
            }
        }
    }
}