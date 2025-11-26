package ai.voiceassistant;

import org.vosk.Model;
import org.vosk.Recognizer;
import org.vosk.LibVosk;
import org.vosk.LogLevel;
import javax.sound.sampled.*;
import java.io.IOException;

public class VoiceAssistant {

    public static void main(String[] args) throws Exception {
        LibVosk.setLogLevel(LogLevel.INFO);

        // Load Vosk model from "model" directory - download from Vosk website beforehand
        Model model = new Model("model");
        Recognizer recognizer = new Recognizer(model, 16000.0f);

        AudioFormat format = new AudioFormat(16000.0f, 16, 1, true, false);
        TargetDataLine microphone = MicrophoneHelper.getMicLine(format);

        byte[] buffer = new byte[4096];
        System.out.println("Say something...");

        while (true) {
            int bytesRead = microphone.read(buffer, 0, buffer.length);
            if (recognizer.acceptWaveForm(buffer, bytesRead)) {
                String resultJson = recognizer.getResult();
                String text = parseTextFromResult(resultJson);
                System.out.println("You said: " + text);

                String response = CommandHandler.processCommand(text);
                if (response != null && !response.isEmpty()) {
                    SpeechOutput.speak(response);
                }

                if ("exit".equalsIgnoreCase(text)) {
                    System.out.println("Exiting...");
                    break;
                }
            } else {
                System.out.println(recognizer.getPartialResult());
            }
        }

        microphone.stop();
        microphone.close();
        recognizer.close();
        model.close();
    }

    private static String parseTextFromResult(String jsonResult) {
        // Simple JSON parse, in real use parse properly with JSON lib
        // Example: {"text" : "hello world"}
        int idx = jsonResult.indexOf("\"text\" : ");
        if (idx == -1) return "";
        int start = jsonResult.indexOf("\"", idx + 8) + 1;
        int end = jsonResult.indexOf("\"", start);
        return jsonResult.substring(start, end);
    }
}
