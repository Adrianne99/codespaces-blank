import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = scanner.nextLine().toLowerCase(); // added .toLowerCase() to have more accurate result if no
                                                         // .toLowerCase() because i input Racecar the result is not a
                                                         // Palindrome.
        String reversedWord = new StringBuilder(input).reverse().toString();

        // System.out.println(reversedWord);

        boolean isPalindrome = input.equals(reversedWord);
        // System.out.println(isPalindrome);

        if (isPalindrome) {
            System.out.println("The input string is a palindrome.");
        } else {
            System.out.println("The input string is not a palindrome.");
        }

    }
}
