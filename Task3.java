public class Task3 {
    public static void main(String[] args) {
        String a = "Wow";
        String b = "Wow";
        String c = "Hello";
        String d = b + "!"; // Wow!

        boolean b1 = a == b; // true
        boolean b2 = d.equals(b + "!"); // if d is the same as b which is Wow + ! which is Wow! therefore d = Wow! is equals or the same with b + "!" which is "Wow!" as well. so this will be true
        boolean b3 = !c.equals(a); // not c which is should be not "Hello" is equals to a whcih is "Wow" which is false because they are not equals or the same, but we have the ! operator which flips the boolean from false to true, therefore we have true on this part.

        if (b1 && b2 && b3) {
            System.out.println("Success!");
        }
    }
}