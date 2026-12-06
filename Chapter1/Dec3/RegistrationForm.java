import java.util.Scanner;

public class RegistrationForm {
    String firstName;
    String middleName;
    String lastName;
    int age;
    String course;
    Boolean shsGrad;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RegistrationForm studentInformation = new RegistrationForm();

        studentInformation.firstName = requiredValidator(scanner, "Enter your first name: ", "First Name");
        if (studentInformation.firstName == null)
            return;
        System.out.print("Enter your middle name (leave blank if none): ");
        studentInformation.middleName = scanner.nextLine().trim();

        studentInformation.lastName = requiredValidator(scanner, "Enter your last name: ", "Last Name");
        if (studentInformation.lastName == null)
            return;

        System.out.println("Enter your age: ");
        studentInformation.age = scanner.nextInt();
        scanner.nextLine();
        if (studentInformation.age < 18) {
            System.out.println("You are not Eligible to enroll for now you need to be atleast 18 years old.");
            return;
        }

        while (true) {
            System.out.println("Are you a Senior High School graduate?");
            System.out.println("[1] Yes [2] No");
            System.out.print("Enter your choice (1 or 2): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    studentInformation.shsGrad = true;
                    break;
                case "2":
                    studentInformation.shsGrad = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 or 2 only.\n");
                    continue; // Restarts the loop to ask again
            }
            break;
        }
        ;

        while (true) {
            System.out.println("Choose your course / Program:");
            System.out.println("[1] BSIT, [2] ECE, [3] BSCS, [4] BSCE, [5] BSCS");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("You Chose BSIT");
                    break;
                case "2":
                    System.out.println("You Chose ECE");
                    break;
                case "3":
                    System.out.println("You Chose BSCS");
                    break;
                case "4":
                    System.out.println("You Chose BSCE");
                    break;
                case "5":
                    System.out.println("You Chose BSCS");
                    break;
                default:
                    break;
            }
            break;
        }

        studentInformation.course = scanner.nextLine();

        System.out.println("Congratulations you are Accepted! Please complete your requirements.");
    }

    static String requiredValidator(Scanner scanner, String prompt, String info) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        if (input.isBlank()) {
            System.out.println(String.format("Please fill out the %s properly.", info));
            return null;
        }
        return input;
    }
}