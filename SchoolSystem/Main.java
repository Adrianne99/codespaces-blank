package SchoolSystem;

import java.util.Scanner;
import SchoolSystem.ui.ConsoleMenu;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleMenu menu = new ConsoleMenu(scanner);
            menu.start();
        }
    }
}