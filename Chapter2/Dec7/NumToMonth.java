package Chapter2.Dec7;
import java.util.Scanner;

public class NumToMonth {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the month number (1-12): ");
        int month = scanner.nextInt();
        int Regulardays = 31;
        int Leapdays = 28;
        int Thirtydays = 30;
        String monthName;
        String monthDays = null;

        switch (month) {
            case 1:
                monthName = "January";
                monthDays = String.valueOf(Regulardays);
                break;
            case 2:
                monthName = "February";
                monthDays = String.valueOf(Leapdays);
                break;
            case 3:
                monthName = "March";
                monthDays = String.valueOf(Regulardays);
                break;
            case 4:
                monthName = "April";
                monthDays = String.valueOf(Thirtydays);
                break;
            case 5:
                monthName = "May";
                monthDays = String.valueOf(Regulardays);
                break;
            case 6:
                monthName = "June";
                monthDays = String.valueOf(Thirtydays);
                break;
            case 7:
                monthName = "July";
                monthDays = String.valueOf(Regulardays);
                break;
            case 8:
                monthName = "August";
                break;
            case 9:
                monthName = "September";
                monthDays = String.valueOf(Thirtydays);
                break;
            case 10:
                monthName = "October";
                monthDays = String.valueOf(Regulardays);
                break;
            case 11:
                monthName = "November";
                monthDays = String.valueOf(Thirtydays);
                break;
            case 12:
                monthName = "December";
                monthDays = String.valueOf(Regulardays);
                break;
            default:
                monthName = "Invalid Month";
                monthDays = "Invalid Days";
        }

        System.out.println("The name of the month is: " + monthName);
        System.out.println("The number of days in the month is: " + monthDays);
    }
}
