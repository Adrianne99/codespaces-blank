package SchoolSystem.ui;

import java.util.Scanner;
import SchoolSystem.model.RegistrationForm;

public class ConsoleMenu {
    private final Scanner scanner;
    private RegistrationForm registeredStudent;

    public ConsoleMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            System.out.println("\n==============================");
            System.out.println("       WELCOME TO MY SCHOOL");
            System.out.println("==============================");
            System.out.println("[1] Register a Student");
            System.out.println("[2] Go to the Registrar");
            System.out.println("[3] Go to the Cashier");
            System.out.println("[4] Go to the Library");
            System.out.println("[5] Go to the Principals Office");
            System.out.println("[6] Go to the Gymnasium");
            System.out.println("[7] Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> runRegistration();
                case "2" -> System.out.println("\n--- Registrar (Coming Soon) ---");
                case "3" -> System.out.println("\n--- Cashier (Coming Soon) ---");
                case "4" -> System.out.println("\n--- Library (Coming Soon) ---");
                case "5" -> System.out.println("\n--- Principal's Office (Coming Soon) ---");
                case "6" -> System.out.println("\n--- Gymnasium (Coming Soon) ---");
                case "7" -> {
                    System.out.println("Exiting School System. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Please enter a number from 1 to 7.\n");
            }
        }
    }

    private void runRegistration() {
        System.out.println("\n--- Student Registration ---");
        RegistrationForm result = RegistrationForm.fillUpForm(scanner);
        if (result != null) {
            this.registeredStudent = result;
            System.out.println("Registration complete!");
        } else {
            System.out.println("Registration was not completed.");
        }
    }
}