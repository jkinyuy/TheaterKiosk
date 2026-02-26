import java.util.Scanner;

public class TheaterKiosk {
    public static void main(String[] args) {

        // PSEUDOCODE
        // Create Scanner object
        // Declare variables age and trash
        // Prompt user to enter their age
        // If input is a valid integer
        //      Read age
        //      Clear input buffer
        // Else
        //      Read trash input as String
        //      Display error message
        //      Stop program
        // If age >= 21
        //      Display wrist band message
        // End program (do nothing if under 21)

        // JAVA CODE
        Scanner in = new Scanner(System.in);

        int age = 0;
        String trash = "";

        System.out.print("Enter your age: ");

        if (in.hasNextInt()) {
            age = in.nextInt();
            in.nextLine(); // clear buffer
        }
        else {
            trash = in.nextLine();
            System.out.println("\nYou entered an invalid age: " + trash);
            System.out.println("Run the program again and enter a valid age.");
            return;
        }

        if (age >= 21) {
            System.out.println("\nYou get a paper wrist band.");
        }

    }
}