package Main;

import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

public class Sound {
    Clip clip;
    URL[] soundURL = new URL[9];
    FloatControl fc;
    public int volumeScale = 3;
    float volume;

    public Sound() {
        soundURL[0] = getClass().getResource("/rsc/sounds/clickSE.wav");
        soundURL[1] = getClass().getResource("/rsc/sounds/menuTheme.wav");
        soundURL[2] = getClass().getResource("/rsc/sounds/playing.wav");
        soundURL[3] = getClass().getResource("/rsc/sounds/GameOver.wav");
        soundURL[4] = getClass().getResource("/rsc/sounds/bricksBrake.wav");
        soundURL[5] = getClass().getResource("/rsc/sounds/paddleHit.wav");
        soundURL[6] = getClass().getResource("/rsc/sounds/healthLose.wav");
        soundURL[7] = getClass().getResource("/rsc/sounds/powerUp.wav");
        soundURL[8] = getClass().getResource("/rsc/sounds/victory.wav");
    }

    public void setFile(int index) {
        try {
            AudioInputStream audio = AudioSystem.getAudioInputStream(soundURL[index]);
            clip = AudioSystem.getClip();
            clip.open(audio);
            fc = (FloatControl)clip.getControl(FloatControl.Type.MASTER_GAIN);
            checkVolume();
        } catch (UnsupportedAudioFileException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (LineUnavailableException e) {
            throw new RuntimeException(e);
        }
    }

    public void play() {
        clip.start();
    }

    public void loop() {
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop() {
        clip.stop();
    }

    public void checkVolume() {
        switch (volumeScale) {
            case 0:
                volume = -80f;
                break;
            case 1:
                volume = -20f;
                break;
            case 2:
                volume = -12f;
                break;
            case 3:
                volume = -5f;
                break;
            case 4:
                volume = 1f;
                break;
            case 5:
                volume = 6f;
                break;
        }
        fc.setValue(volume);
    }
}
