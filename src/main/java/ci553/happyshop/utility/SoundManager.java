package ci553.happyshop.utility;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import java.net.URL;

public class SoundManager {

    private static MediaPlayer backgroundPlayer;
    private static final String BACKGROUND_MUSIC_FILE = "/sounds/background.mp3";
    private static final String KACHING_SOUND_FILE = "/sounds/kaching.mp3";

    public static void playBackgroundMusic() {
        try {
            if (backgroundPlayer == null) {
                URL resource = SoundManager.class.getResource(BACKGROUND_MUSIC_FILE);
                if (resource != null) {
                    Media sound = new Media(resource.toString());
                    backgroundPlayer = new MediaPlayer(sound);
                    backgroundPlayer.setCycleCount(MediaPlayer.INDEFINITE);
                    backgroundPlayer.play();
                } else {
                    System.out.println("Background music file not found: " + BACKGROUND_MUSIC_FILE);
                }
            } else {
                if (backgroundPlayer.getStatus() != MediaPlayer.Status.PLAYING) {
                    backgroundPlayer.play();
                }
            }
        } catch (Exception e) {
            System.err.println("Error playing background music: " + e.getMessage());
        }
    }

    public static void stopBackgroundMusic() {
        if (backgroundPlayer != null) {
            backgroundPlayer.stop();
        }
    }

    public static void playKaching() {
        try {
            URL resource = SoundManager.class.getResource(KACHING_SOUND_FILE);
            if (resource != null) {
                AudioClip clip = new AudioClip(resource.toString());
                clip.play();
            } else {
                System.out.println("Kaching sound file not found: " + KACHING_SOUND_FILE);
            }
        } catch (Exception e) {
             System.err.println("Error playing kaching sound: " + e.getMessage());
        }
    }
}
