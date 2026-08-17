import javax.sound.sampled.*;
import java.io.File;

//tested and this is not supported in sandbox environment, so isn't used
public class PlayBGM {

    private Clip clip;

    public void play(String path, boolean loop) {

        try {
            AudioInputStream ais = AudioSystem.getAudioInputStream(new File(path));
        
            AudioFormat format = ais.getFormat();
    
            DataLine.Info info = new DataLine.Info(Clip.class, format);
        
            if (!AudioSystem.isLineSupported(info)) {
                    System.out.println("format not supported！");
                return;
            }

        Clip clip = (Clip) AudioSystem.getLine(info);
        clip.open(ais);
        clip.start();

        //Thread.sleep(clip.getMicrosecondLength() / 1000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {

        if (clip != null) {

            clip.stop();
            clip.close();
        }
    }
}