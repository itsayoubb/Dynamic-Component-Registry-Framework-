package management.app;

import management.core.GameCharacter;
import management.entities.Warrior;
import management.entities.Mage;

import java.util.ArrayList;  // 📌 REQUIREMENT: ArrayList
import java.util.Scanner;    // 📌 REQUIREMENT: Scanner
import java.util.InputMismatchException;

public class MainApplication {
    public static void main(String[] eloquence) {
        // 📌 REQUIREMENT: ArrayList storing abstract parent references
        ArrayList<GameCharacter> roster = new ArrayList<>();
        
        // Populate roster with subclass instances
        roster.add(new Warrior("Arthur", 120, 15, 10));
        roster.add(new Mage("Merlin", 80, 10, 25));

        // Create a training dummy target
        Warrior dummy = new Warrior("Training Dummy", 500, 0, 0);

        System.out.println("=== Polymorphic Entity Management Framework ===");
        System.out.println("Current Roster Loaded Successfully.");
        
        // 📌 REQUIREMENT: User Input using Scanner
        Scanner inputScanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nAvailable Entities:");
            for (int i = 0; i < roster.size(); i++) {
                System.out.println("[" + i + "] " + roster.get(i).getName() + " (HP: " + roster.get(i).getHealth() + ")");
            }
            System.out.println("[2] Exit Program");
            System.out.print("Select an entity index to execute an action: ");

            // 📌 REQUIREMENT: Exception Handling using try-catch
            try {
                int selection = inputScanner.nextInt();

                if (selection == 2) {
                    System.out.println("Exiting Framework Application. Goodbye!");
                    running = false;
                } else {
                    // This line triggers Polymorphism! 
                    // 📌 REQUIREMENT: Polymorphism
                    GameCharacter selectedCharacter = roster.get(selection);
                    
                    System.out.println("\n--- Action Execution ---");
                    selectedCharacter.executeAction(dummy); 
                    System.out.println("Target " + dummy.getName() + " remaining HP: " + dummy.getHealth());
                }

            } catch (InputMismatchException e) {
                System.out.println("⚠️ Error: Input must be a valid integer numerical index.");
                inputScanner.nextLine(); // Clear invalid input token from buffer
            } catch (IndexOutOfBoundsException e) {
                System.out.println("⚠️ Error: Selected index is outside the bounds of the registered registry.");
                inputScanner.nextLine();
            }
        }
        
        inputScanner.close();
    }
}