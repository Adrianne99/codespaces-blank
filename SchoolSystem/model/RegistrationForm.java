package SchoolSystem.model;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class RegistrationForm {
    public String firstName;
    public String middleName;
    public String lastName;
    public LocalDate dateOfBirth;
    public String course;
    public Boolean shsGrad;

    public static class DateConverter {
        public static String convertDate(String inputDate) {
            DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy", Locale.ENGLISH);
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);

            LocalDate date = LocalDate.parse(inputDate, inputFormatter);
            return date.format(outputFormatter);
        }
    }

    public static RegistrationForm fillUpForm(Scanner scanner) {
        RegistrationForm studentInformation = new RegistrationForm();
        String[] listOfCourses = { "BSIT", "ECE", "BSCS", "BSCE", "BSBA" };
        DateTimeFormatter dobFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        while (true) {
            studentInformation.firstName = requiredValidator(scanner, "Enter your first name: ", "First Name");

            if (studentInformation.firstName == null) {
                continue;
            } else if (studentInformation.firstName.matches("[a-zA-Z\\s]+")) {
                break;
            } else {
                System.out.println("First name only accepts Letters");
            }
        }

        while (true) {
            System.out.print("Enter your middle name (leave blank if none): ");
            studentInformation.middleName = scanner.nextLine().trim();

            if (studentInformation.middleName.isEmpty() || studentInformation.middleName.matches("[a-zA-Z\\s]+")) {
                break;
            } else {
                System.out.println("Middle name only accepts Letters");
            }
        }

        while (true) {
            studentInformation.lastName = requiredValidator(scanner, "Enter your last name: ", "Last Name");

            if (studentInformation.lastName == null) {
                continue;
            } else if (studentInformation.lastName.matches("[a-zA-Z\\s]+")) {
                break;
            } else {
                System.out.println("Last name only accepts letters");
            }
        }

        int calculatedAge;
        while (true) {
            System.out.println("Enter your date of birth (MM/DD/YYYY)");
            String dobInput = scanner.nextLine().trim();

            if (dobInput.isEmpty()) {
                System.out.println("Date of birth cannot be blank. use MM/DD/YYYY.");
                continue;
            }

            try {
                LocalDate dob = LocalDate.parse(dobInput, dobFormatter);
                LocalDate today = LocalDate.now();

                if (dob.isAfter(today)) {
                    System.out.println("Date of birth cannot be in the future.");
                    continue;
                }

                calculatedAge = Period.between(dob, today).getYears();

                if (calculatedAge < 18) {
                    System.out.println("You are not eligible to enroll for now. You need to be at least 18 years old.");
                    return null;
                }

                studentInformation.dateOfBirth = dob;
                break;
            } catch (Exception e) {
                System.out.println("Invalid date or format. Please enter a real date as MM/DD/YYYY.");
            }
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
                    System.out.println("You must finish Senior Highschool first.");
                    return null;
                default:
                    System.out.println("Invalid choice. Please enter 1 or 2 only.\n");
                    continue;
            }
            break;
        }

        while (true) {
            System.out.println("Choose your course / Program:");
            System.out.println("[1] BSIT, [2] ECE, [3] BSCS, [4] BSCE, [5] BSBA");
            System.out.print("Pick course / Program (1-5): ");

            String choice = scanner.nextLine().trim();

            int index;
            switch (choice) {
                case "1" -> index = 0;
                case "2" -> index = 1;
                case "3" -> index = 2;
                case "4" -> index = 3;
                case "5" -> index = 4;
                default -> {
                    System.out.println("Invalid Choice. Please enter 1-5 only.\n");
                    continue;
                }
            }
            studentInformation.course = listOfCourses[index];
            System.out.println("You chose " + studentInformation.course + ".");
            break;
        }

        System.out.println("\nCongratulations, you are accepted! Please complete your requirements.");
        System.out.println("Name: " + studentInformation.firstName + " "
                + (studentInformation.middleName.isEmpty() ? "" : studentInformation.middleName + " ")
                + studentInformation.lastName);
        System.out.println("Age " + calculatedAge);
        System.out.println("Course: " + studentInformation.course);
        return studentInformation;
    }

    public static String requiredValidator(Scanner scanner, String prompt, String info) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        if (input.isBlank()) {
            System.out.printf("Please fill out the %s%n", info);
            return null;
        }
        return input;
    }
}