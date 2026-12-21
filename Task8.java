
public class Task8 {

    public static void main(String[] args) {
        int totalSum = process(4, 5, 10);
        System.out.println("Sum of all parameters: " + totalSum);
    }

    public static int process(int... numbers) {
        int totalSum = 0;

        for (int i = 0; i < numbers.length; i++) {
            totalSum += numbers[i];

            int cumulativeSum = 0;
            for (int j = 0; j < numbers[i]; j++) {
                cumulativeSum += j;
            }

            System.out.println("Cumulative sum for " + numbers[i] + " = " + cumulativeSum);

        }

        return totalSum;
    }
}
