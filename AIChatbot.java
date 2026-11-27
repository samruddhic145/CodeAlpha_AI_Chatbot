import java.util.Locale;
import java.util.Scanner;

public class AIChatbot {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("       NOVA - JAVA CHATBOT");
        System.out.println("====================================");
        System.out.println("Hello! I'm Nova, a simple rule-based chatbot.");
        System.out.println("Ask me about Java, programming, internship, or motivation.");
        System.out.println("Type 'help' to see topics or 'bye' to exit.");
        while (true) {
            System.out.print("\nYou: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Nova: Please type a message so I can respond.");
                continue;
            }
            String response = getResponse(input);
            System.out.println("Nova: " + response);
            if (isExit(input)) break;
        }
        scanner.close();
        System.out.println("Chat ended. Have a great day!");
    }

    // Basic rule-based intent detection: normalize text and match keywords.
    private static String getResponse(String input) {
        String text = input.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9\\s]", " ").trim();
        if (isExit(text)) return "Goodbye! Keep learning and building.";
        if (containsAny(text, "help", "what can you do", "topics"))
            return "I can answer simple questions about Java, programming, internships, motivation, and my purpose. Try asking 'What is Java?'";
        if (containsAny(text, "your name", "who are you", "name"))
            return "I'm Nova, a beginner-friendly Java chatbot built with rule-based responses.";
        if (containsAny(text, "hello", "hi", "hey", "good morning", "good afternoon", "good evening"))
            return "Hello! How can I help you today?";
        if (containsAny(text, "java", "jdk", "jvm"))
            return "Java is an object-oriented programming language. The JDK provides tools to develop and compile Java programs.";
        if (containsAny(text, "programming", "coding", "code"))
            return "Programming means giving instructions to a computer. Practise a small problem every day to improve.";
        if (containsAny(text, "internship", "codealpha", "intern"))
            return "An internship helps you practise skills in real tasks. Keep your code understandable, test it, and document your work.";
        if (containsAny(text, "motivation", "motivated", "difficult", "hard", "confused"))
            return "Learning takes time. Break the problem into small steps, practise, and don't be afraid to make mistakes.";
        if (containsAny(text, "thank", "thanks")) return "You're welcome! Happy coding.";
        if (containsAny(text, "time", "date"))
            return "I don't access a live clock or calendar. You can check your device for the current date and time.";
        return "I'm not sure I understand. Try asking about Java, programming, internships, motivation, or type 'help'.";
    }

    private static boolean containsAny(String text, String... keywords) {
        for (String keyword : keywords) if (text.contains(keyword)) return true;
        return false;
    }

    private static boolean isExit(String text) {
        String normalized = text.toLowerCase(Locale.ROOT).trim();
        return normalized.equals("bye") || normalized.equals("exit") || normalized.equals("quit") || normalized.equals("goodbye");
    }
}
