import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random r = new Random();

        System.out.println("Random number between 0 and 100: " + r.nextInt(100));
    }
}
