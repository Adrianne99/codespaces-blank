
public class Task9 {

    public static int add(int a, int b) {

        int result = Math.addExact(a, b);
        System.out.println(result);
        return result;
    }

    public static int subtract(int a, int b) {
        int result = Math.subtractExact(a, b);
        System.out.println(result);
        return result;
    }

    public static int multiply(int a, int b) {
        int result = Math.multiplyExact(a, b);
        System.out.println(result);
        return result;
    }

    public static float divide(int a, int b) {
        int result = Math.floorDiv(a, b);
        System.out.println(result);
        return result;
    }

    public static void main(String[] args) {
        add(4, 5);
        subtract(10, 4);
        multiply(3, 5);
        divide(10, 3);

    }
}
