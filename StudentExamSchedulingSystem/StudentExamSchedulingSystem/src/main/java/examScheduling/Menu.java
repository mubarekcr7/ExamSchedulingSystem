
package examScheduling;
import java.util.Scanner;
public abstract class Menu {

public abstract void DisplayMenu(Scanner input);

public void handleInput(Scanner input) {
    int choice = -1;
    boolean valid = false;

    while (!valid) {
        System.out.print("Enter your choice: ");
        if (input.hasNextInt()) {
            choice = input.nextInt();
            valid = true;
        } else {
            System.out.println("Invalid input. Please enter a number.");
            input.next(); // consume invalid token
        }
    }

    choiceOptionProcessing(input, choice);
}

public abstract void choiceOptionProcessing(Scanner input,int choice);

}
