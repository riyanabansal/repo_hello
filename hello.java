import java.util.Scanner;

public class HelloWorld {
    public static void main(String[] args) {
        // Print a welcome message
        System.out.println("Hello, World!");

        // Ask for the user's name
        Scanner scanner = new Scanner(System.in);
        System.out.print("What's your name? ");
        String name = scanner.nextLine();

        // Greet the user
        System.out.println("Nice to meet you, " + name + "!");
        
        scanner.close(); // Always close the scanner
    }
}
