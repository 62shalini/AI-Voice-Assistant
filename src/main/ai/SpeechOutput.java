// package ai.voiceassistant;

import marytts.modules.synthesis.VoiceManager;
import marytts.modules.synthesis.MarySynthesizer;

public class SpeechOutput {
    private static MarySynthesizer synth;

    static {
        try {
            synth = VoiceManager.getInstance().getSynthesizer("dfki-poppy-hsmm");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void speak(String text) {
        try {
            if (synth != null) {
                synth.speak(text, null);
            } else {
                System.out.println("Synthesizer not initialized!");
            }
        } catch (Exception e) {
            System.out.println("Error during speech synthesis: " + e.getMessage());
        }
    }
}
