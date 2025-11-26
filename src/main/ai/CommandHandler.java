package ai.voiceassistant;

public class CommandHandler {
    public static String processCommand(String command) {
        command = command.toLowerCase();

        if (command.contains("hello") || command.contains("hi")) {
            return "Hello! How can I assist you today?";
        } else if (command.contains("time")) {
            return "Current time is " + java.time.LocalTime.now().withNano(0).toString();
        } else if (command.contains("exit")) {
            return "Goodbye!";
        } else {
            return "Sorry, I did not understand that.";
        }
    }
}
