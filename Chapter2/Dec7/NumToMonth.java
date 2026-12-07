package Chapter2.Dec7;

import java.util.Scanner;

public class NumToMonth {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the month number (1-12): ");
        int month = scanner.nextInt();

        switch (month) {
            case 1:
                System.out.println("The name of the month is: January");
                System.out.println("The number of days in the month is: 31");
                break;
            case 2:
                System.out.println("The name of the month is: February");
                System.out.println("The number of days in the month is: 28");
                break;
            case 3:
                System.out.println("The name of the month is: March");
                System.out.println("The number of days in the month is: 31");
                break;
            case 4:
                System.out.println("The name of the month is: April");
                System.out.println("The number of days in the month is: 30");
                break;
            case 5:
                System.out.println("The name of the month is: May");
                System.out.println("The number of days in the month is: 31");
                break;
            case 6:
                System.out.println("The name of the month is: June");
                System.out.println("The number of days in the month is: 30");
                break;
            case 7:
                System.out.println("The name of the month is: July");
                System.out.println("The number of days in the month is: 31");
                break;
            case 8:
                System.out.println("The name of the month is: August");
                System.out.println("The number of days in the month is: 31");
                break;
            case 9:
                System.out.println("The name of the month is: September");
                System.out.println("The number of days in the month is: 30");
                break;
            case 10:
                System.out.println("The name of the month is: October");
                System.out.println("The number of days in the month is: 31");
                break;
            case 11:
                System.out.println("The name of the month is: November");
                System.out.println("The number of days in the month is: 30");
                break;
            case 12:
                System.out.println("The name of the month is: December");
                System.out.println("The number of days in the month is: 31");
                break;
            default:
                System.out.println("Invalid Month");
                System.out.println("Invalid Days");
        }
    }
}
