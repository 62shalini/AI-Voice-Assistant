package ai.voiceassistant;

import javax.sound.sampled.*;

public class MicrophoneHelper {

    public static TargetDataLine getMicLine(AudioFormat format) throws LineUnavailableException {
        DataLine.Info info = new DataLine.Info(TargetDataLine.class, format);
        TargetDataLine microphone = (TargetDataLine) AudioSystem.getLine(info);
        microphone.open(format);
        microphone.start();
        return microphone;
    }
}
