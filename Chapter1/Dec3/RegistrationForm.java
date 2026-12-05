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

        studentInformation.firstName = requiredValidator(scanner, "Enter your first name: ");
        if (studentInformation.firstName == null)
            return;
        System.out.print("Enter your middle name (leave blank if none): ");
        studentInformation.middleName = scanner.nextLine().trim();

        studentInformation.lastName = requiredValidator(scanner, "Enter your last name: ");
        if (studentInformation.lastName == null)
            return;

        System.out.println("Enter your age: ");
        studentInformation.age = scanner.nextInt();
        scanner.nextLine();
        if (studentInformation.age < 18) {
            System.out.println("You are not Eligible to enroll for now you need to be atleast 18 years old.");
            return;
        }
        System.out.println("Did you finish K-12? (yes / no): ");
        studentInformation.shsGrad = scanner.nextLine().trim().equalsIgnoreCase("yes");
        System.out.println("Enter your desired course: ");
        studentInformation.course = scanner.nextLine();

        System.out.println("Congratulations you are Accepted! Please complete your requirements.");
    }

    static String requiredValidator(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        if (input.isBlank()) {
            System.out.println("Please fill out the forms properly.");
            return null;

        }
        return input;
    }
}