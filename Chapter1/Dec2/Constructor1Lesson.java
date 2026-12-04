package Chapter1.Dec2;

import Chapter1.Dec1.Toy;

public class Constructor1Lesson {
    public static void main(String[] args) {
        Toy pogs = new Toy();
        pogs.name = "Dragonball";
        pogs.quantity = 2000;
        pogs.price = 2;
        pogs.setPricePerPogs(pogs.price);
        System.out.println(pogs.price);
        pogs.buyMorePogs(50);
        System.out.println(pogs.quantity);
        int soldPogs = pogs.sellPogs(2049);
        System.out.printf("You Sold: %.2f%s%n", soldPogs * pogs.price, " Paldooooooo");
        System.out.printf("Your Pogs Remaining is: %d%n", pogs.quantity);
    }
}
