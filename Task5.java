import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.println("Enter second number: ");
        int num2 = scanner.nextInt();

        System.out.println("Enter third number: ");
        int num3 = scanner.nextInt();

        // if num1 is equals to num2 and num2 is equals to num3 it will be true if not
        // if 5 is equals to 8 and 8 is equal to 7 first if is false so lets proceed to
        // next condition
        // check if num1 is greater than or equal to num2 and if num1 is greater than or
        // equal to num3 if not
        // if 5 is greater than or equal to 8 ( false ) proceed to next condition
        // check if num2 is greater than or equal to num1 and if num2 is greater than
        // num3 if that's true
        // if 8 is greater than or equal to 5 ( true ) and 8 is greater than or equal to
        // 7 which is both true, therefore the largest number is 8
        // otherwise num3 is the largest number
        if (num1 == num2 && num2 == num3) {
            System.out.println("All numbers are equal.");
        } else if (num1 >= num2 && num1 >= num3) {
            System.out.println("The largest number is: " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("The largest number is: " + num2);
        } else {
            System.out.println("The largest number is: " + num3);
        }

        scanner.close();

    }

}
