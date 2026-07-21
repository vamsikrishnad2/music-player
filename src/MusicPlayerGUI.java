import javax.swing.*;
import java.awt.*;
import java.util.Collections;


public class MusicPlayerGUI extends JFrame {
    private int currentSongIndex = -1;
    private MusicLibrary library;
private AudioPlayer player;
private JList<String> songList;
private DefaultListModel<String> model;
private Playlist playlist;
private Playlist favorites;

    public MusicPlayerGUI() {
library = new MusicLibrary();
player = new AudioPlayer();
playlist = new Playlist("My Playlist");
favorites = new Playlist("Favorites");

library.addSong(new Song("Song 1", "Artist 1", "songs/song1.wav"));
library.addSong(new Song("Song 2", "Artist 2", "songs/song2.wav"));
library.addSong(new Song("Song 3", "Artist 3", "songs/song3.wav"));
        setTitle("My Player");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30, 30, 30));


        // Title
        JLabel title = new JLabel("🎵 MY PLAYER 🎵", JLabel.CENTER);
title.setFont(new Font("Arial", Font.BOLD, 28));
title.setForeground(Color.WHITE);
title.setOpaque(true);
title.setBackground(new Color(40, 40, 40));
add(title, BorderLayout.NORTH);

        // Song List
        // Song List
model = new DefaultListModel<>();
model.addElement("Song 1 - Artist 1");
model.addElement("Song 2 - Artist 2");
model.addElement("Song 3 - Artist 3");

songList = new JList<>(model);
JScrollPane scrollPane = new JScrollPane(songList);
add(scrollPane, BorderLayout.CENTER);
songList.setFont(new Font("Segoe UI", Font.PLAIN, 16));
songList.setBackground(new Color(50, 50, 50));
songList.setForeground(Color.WHITE);
songList.setSelectionBackground(new Color(0, 120, 215));
songList.setSelectionForeground(Color.WHITE);
JPanel buttonPanel = new JPanel();
buttonPanel.setBackground(new Color(40, 40, 40));

        // Buttons
        // Buttons
        
JButton play = new JButton("▶ Play");
JButton pause = new JButton("⏸ Pause");
JButton resume = new JButton("⏯ Resume");
JButton stop = new JButton("⏹ Stop");
JButton next = new JButton("⏭ Next");
JButton previous = new JButton("⏮ Previous");
JButton openButton = new JButton("📂 Open");
JButton addPlaylist = new JButton("➕ Playlist");
JButton viewPlaylist = new JButton("📃 Playlist");
JButton playPlaylist = new JButton("🎵 Play List");
JButton shuffle = new JButton("🔀 Shuffle");

Color buttonColor = new Color(0, 120, 215);


play.setBackground(buttonColor);
pause.setBackground(buttonColor);
resume.setBackground(buttonColor);
stop.setBackground(buttonColor);
next.setBackground(buttonColor);
previous.setBackground(buttonColor);

play.setForeground(Color.WHITE);
pause.setForeground(Color.WHITE);
resume.setForeground(Color.WHITE);
stop.setForeground(Color.WHITE);
next.setForeground(Color.WHITE);
previous.setForeground(Color.WHITE);
addPlaylist.setBackground(buttonColor);
viewPlaylist.setBackground(buttonColor);
playPlaylist.setBackground(buttonColor);


addPlaylist.setForeground(Color.WHITE);
viewPlaylist.setForeground(Color.WHITE);
playPlaylist.setForeground(Color.WHITE);
shuffle.setBackground(buttonColor);
shuffle.setForeground(Color.WHITE);




// Play button action

play.addActionListener(e -> {
    

    

    currentSongIndex = songList.getSelectedIndex();

if (currentSongIndex != -1) {

    Song song = library.getSong(currentSongIndex);
    player.play(song.getFilePath());

} else {

    JOptionPane.showMessageDialog(this,
            "Please select a song.");


    }
});
JButton favoriteButton = new JButton("❤️ Favorite");

favoriteButton.setBackground(buttonColor);
favoriteButton.setForeground(Color.WHITE);

pause.addActionListener(e -> player.pause());
resume.addActionListener(e -> player.resume());
stop.addActionListener(e -> player.stop());
next.addActionListener(e -> {
    

    if (currentSongIndex < library.getSongCount() - 1) {

        currentSongIndex++;

        songList.setSelectedIndex(currentSongIndex);

        Song song = library.getSong(currentSongIndex);
        player.play(song.getFilePath());
        

    } else {

        JOptionPane.showMessageDialog(this,
                "This is the last song.");

    }
    

});

previous.addActionListener(e -> {
    

    if (currentSongIndex > 0) {

        currentSongIndex--;

        songList.setSelectedIndex(currentSongIndex);

        Song song = library.getSong(currentSongIndex);
        player.play(song.getFilePath());

    } else {

        JOptionPane.showMessageDialog(this,
                "This is the first song.");

    }

});

buttonPanel.add(previous);
buttonPanel.add(play);
buttonPanel.add(pause);
buttonPanel.add(resume);
buttonPanel.add(stop);
buttonPanel.add(next);
buttonPanel.add(shuffle);
buttonPanel.add(addPlaylist);
buttonPanel.add(addPlaylist);
buttonPanel.add(favoriteButton);
buttonPanel.add(viewPlaylist);
buttonPanel.add(playPlaylist);
buttonPanel.add(viewPlaylist);
buttonPanel.add(playPlaylist);
openButton.setBackground(buttonColor);
openButton.setForeground(Color.WHITE);
buttonPanel.add(openButton);
add(buttonPanel, BorderLayout.SOUTH);
JPanel searchPanel = new JPanel();
searchPanel.setBackground(new Color(40, 40, 40));
JTextField searchField = new JTextField(15);
JButton searchButton = new JButton("Search");
searchButton.setBackground(buttonColor);
searchButton.setForeground(Color.WHITE); 
JButton viewFavorites = new JButton("💖 Favorites");

viewFavorites.setBackground(buttonColor);
viewFavorites.setForeground(Color.WHITE);

buttonPanel.add(viewFavorites);
searchButton.addActionListener(e -> {

    String keyword = searchField.getText().trim();

    System.out.println("You searched: " + keyword);

    for (int i = 0; i < library.getSongCount(); i++) {

        Song song = library.getSong(i);

        System.out.println(song.getTitle() + " | " + song.getArtist());

        if (song.getTitle().equalsIgnoreCase(keyword)
                || song.getArtist().equalsIgnoreCase(keyword)) {

            JOptionPane.showMessageDialog(this, "Found: " + song);
            songList.setSelectedIndex(i);
            return;
        }
    }

    JOptionPane.showMessageDialog(this, "No matching song found.");

});
shuffle.addActionListener(e -> {

    if (library.getSongCount() == 0) {
        JOptionPane.showMessageDialog(this,
                "No songs available.");
        return;
    }

    currentSongIndex = (int)(Math.random() * library.getSongCount());

    songList.setSelectedIndex(currentSongIndex);

    Song song = library.getSong(currentSongIndex);

    player.play(song.getFilePath());

});
openButton.addActionListener(e -> {

    JFileChooser chooser = new JFileChooser();

    int result = chooser.showOpenDialog(this);

    if (result == JFileChooser.APPROVE_OPTION) {

        java.io.File file = chooser.getSelectedFile();

        Song song = new Song(
                file.getName(),
                "Unknown Artist",
                file.getAbsolutePath());

        library.addSong(song);
        model.addElement(song.toString());

        JOptionPane.showMessageDialog(this,
                "Song added successfully!");

    }
});
favoriteButton.addActionListener(e -> {

    int index = songList.getSelectedIndex();

    if (index != -1) {

        Song song = library.getSong(index);

        favorites.addSong(song);

        JOptionPane.showMessageDialog(
                this,
                "❤️ Added to Favorites!");

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Please select a song.");

    }
});
JLabel searchLabel = new JLabel("🔍 Search:");
searchLabel.setForeground(Color.WHITE);

searchPanel.add(searchLabel);
searchPanel.add(searchField);
searchPanel.add(searchButton);


// Volume Slider
JSlider volumeSlider = new JSlider(0, 100, 80);
volumeSlider.setBackground(new Color(40, 40, 40));
volumeSlider.setForeground(Color.WHITE);

volumeSlider.addChangeListener(e -> {
    player.setVolume(volumeSlider.getValue());
});

searchPanel.add(new JLabel("🔊"));
searchPanel.add(volumeSlider);

add(searchPanel, BorderLayout.WEST);
addPlaylist.addActionListener(e -> {

    int index = songList.getSelectedIndex();

    if (index != -1) {

        Song song = library.getSong(index);

        playlist.addSong(song);

        JOptionPane.showMessageDialog(this,
                "Song added to Playlist.");

    } else {

        JOptionPane.showMessageDialog(this,
                "Please select a song.");

    }

});
viewPlaylist.addActionListener(e -> {

    if (playlist.getSongCount() == 0) {

        JOptionPane.showMessageDialog(this,
                "Playlist is empty.");
        return;
    }

    StringBuilder list = new StringBuilder();

    for (int i = 0; i < playlist.getSongCount(); i++) {

        list.append(i + 1)
            .append(". ")
            .append(playlist.getSong(i))
            .append("\n");
    }

    JOptionPane.showMessageDialog(this,
            list.toString(),
            "My Playlist",
            JOptionPane.INFORMATION_MESSAGE);

});playPlaylist.addActionListener(e -> {

    if (playlist.getSongCount() == 0) {

        JOptionPane.showMessageDialog(this,
                "Playlist is empty.");
        return;
    }

    String[] songs = new String[playlist.getSongCount()];

    for (int i = 0; i < playlist.getSongCount(); i++) {
        songs[i] = playlist.getSong(i).toString();
    }

    String selected = (String) JOptionPane.showInputDialog(
            this,
            "Select a song to play:",
            "Playlist",
            JOptionPane.PLAIN_MESSAGE,
            null,
            songs,
            songs[0]);

    if (selected != null) {

        for (int i = 0; i < playlist.getSongCount(); i++) {

            if (playlist.getSong(i).toString().equals(selected)) {

                player.play(playlist.getSong(i).getFilePath());
                break;

            }
        }
    }

});
viewFavorites.addActionListener(e -> {

    if (favorites.getSongCount() == 0) {

        JOptionPane.showMessageDialog(
                this,
                "No favorite songs.");
        return;
    }

    StringBuilder list = new StringBuilder();

    for (int i = 0; i < favorites.getSongCount(); i++) {

        list.append(i + 1)
            .append(". ")
            .append(favorites.getSong(i))
            .append("\n");
    }

    JOptionPane.showMessageDialog(
            this,
            list.toString(),
            "❤️ Favorite Songs",
            JOptionPane.INFORMATION_MESSAGE);
});
        setVisible(true);

    }
}