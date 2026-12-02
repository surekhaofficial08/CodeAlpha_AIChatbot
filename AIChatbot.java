package CodeAlpha_AIChatbot;
import java.util.Scanner;

public class AIChatbot {

    static String getResponse(String message) {

        message = message.toLowerCase();

        if (message.contains("hello") ||
            message.contains("hi")) {

            return "Hello! Welcome to Java AI Chatbot.";

        } else if (message.contains("your name")) {

            return "I am CodeAlpha AI Chatbot.";

        } else if (message.contains("java")) {

            return "Java is an object-oriented programming language.";

        } else if (message.contains("oops")) {

            return "OOP means Object-Oriented Programming. "
                 + "Its four pillars are Encapsulation, "
                 + "Inheritance, Polymorphism and Abstraction.";

        } else if (message.contains("internship")) {

            return "This is a Java programming internship project.";

        } else if (message.contains("help")) {

            return "You can ask me about Java, OOP, "
                 + "internships and programming.";

        } else if (message.contains("thank")) {

            return "You're welcome! Happy learning.";

        } else if (message.contains("bye")) {

            return "Goodbye! Have a great day.";

        } else {

            return "Sorry, I don't understand that yet. "
                 + "Please try asking another question.";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("       CODEALPHA AI CHATBOT");
        System.out.println("=================================");

        System.out.println("Bot: Hello! How can I help you?");
        System.out.println("Bot: Type 'bye' to exit.");

        while (true) {

            System.out.print("\nYou: ");

            String message = sc.nextLine();

            String response = getResponse(message);

            System.out.println("Bot: " + response);

            if (message.toLowerCase().contains("bye")) {
                break;
            }
        }

        System.out.println("\nChat ended. Thank you!");

        sc.close();
    }
}
