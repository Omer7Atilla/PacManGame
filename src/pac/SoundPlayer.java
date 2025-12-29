package pac;

import javax.sound.sampled.*;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

class SoundPlayer {
    
    private static Map<String, Clip> activeClips = new HashMap<>();

    public static void play(String soundFileName) {
        play(soundFileName, false); 
    }

    public static void play(String soundFileName, boolean loop) {
        try {
            if (loop && activeClips.containsKey(soundFileName)) {
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(
                SoundPlayer.class.getResource("/res/" + soundFileName) 
            );
            
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);

            if (loop) {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
                activeClips.put(soundFileName, clip);
            } else {
                clip.start();
                
                clip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) {
                        clip.close();
                    }
                });
            }

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            System.err.println("Hata: Ses dosyası yüklenemedi: " + soundFileName);
        }
    }
    
    public static void stop(String soundFileName) {
        Clip clip = activeClips.remove(soundFileName);
        if (clip != null) {
            clip.stop(); 
            clip.close(); 
        }
    }
}