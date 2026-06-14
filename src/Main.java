//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Display menu
        // Read party letter
        // Use cascaded if structure
        // Display corresponding response

        Scanner in = new Scanner(System.in);

        String party;

        System.out.println("Party Affiliation");
        System.out.println("D - Democrat");
        System.out.println("R - Republican");
        System.out.println("I - Independent");
        System.out.print("Enter choice: ");

        party = in.nextLine();

        if (party.equalsIgnoreCase("D")) {
            System.out.println("You get a Democratic Donkey.");
        }
        else if (party.equalsIgnoreCase("R")) {
            System.out.println("You get a Republican Elephant.");
        }
        else if (party.equalsIgnoreCase("I")) {
            System.out.println("You get an Independent Person.");
        }
        else {
            System.out.println("You get Other.");
        }
    }
}
