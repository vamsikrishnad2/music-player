import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class AudioPlayer {

    private Clip clip;
    private long currentFrame = 0;
    private String currentFile;
    private FloatControl volumeControl;
    

    public void play(String filePath) {
        try {
            if (clip != null && clip.isOpen()) {
                clip.stop();
                clip.close();
            }

            currentFile = filePath;

            AudioInputStream audioStream =
                    AudioSystem.getAudioInputStream(new File(filePath));

            clip = AudioSystem.getClip();
            clip.open(audioStream);
            if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
    volumeControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
}
            clip.start();             
            

            System.out.println("Playing: " + filePath);

        } catch (UnsupportedAudioFileException |
                 IOException |
                 LineUnavailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public void setVolume(int value) {

    if (volumeControl != null) {

        float min = volumeControl.getMinimum();
        float max = volumeControl.getMaximum();

        float volume = min + (max - min) * value / 100.0f;

        volumeControl.setValue(volume);
    }
}

    public void pause() {
        if (clip != null && clip.isRunning()) {
            currentFrame = clip.getMicrosecondPosition();
            clip.stop();
            System.out.println("Song Paused.");
        }
    }

    public void resume() {
        if (clip != null) {
            clip.setMicrosecondPosition(currentFrame);
            clip.start();
            System.out.println("Song Resumed.");
        }
    }

    public void stop() {
        if (clip != null) {
            clip.stop();
            clip.close();
            currentFrame = 0;
            System.out.println("Song Stopped.");
        }
    }
}