
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // PSEUDO CODE (outline as single-line comments)
        // Declare variables: age, trash
        // Prompt user to enter their age
        // If input is a valid int:
        //      Read age
        //      Clear scanner buffer
        //      If age is 21 or older:
        //          Output message: they get a paper wrist band
        //      Otherwise:
        //          Do nothing (no output)
        // Else:
        //      Read bad input as trash string
        //      Output error message and stop

        Scanner in = new Scanner(System.in);

        int age = 0;
        String trash = "";

        System.out.print("Enter your age: ");

        if (in.hasNextInt()) {
            age = in.nextInt();
            in.nextLine(); // clear buffer

            if (age >= 21) {
                System.out.println("You get a paper wrist band.");
            }
            // else: do nothing

        } else {
            trash = in.nextLine();
            System.out.println("\nYou entered: " + trash);
            System.out.println("Run the program again and enter a valid whole number for age!");
        }


    }
}