package Chapter1.Dec1;

public class Toy {
    public String name;
    public int quantity;
    public double price;

     public void setPricePerPogs(double price) {
        this.price = price;
    }

    public void buyMorePogs(int addedQuantity) {
        if (addedQuantity > 0) {
            this.quantity += addedQuantity;
        }
    }

    public int sellPogs(int removedQuantity) {
        if (removedQuantity > 0 && removedQuantity <= this.quantity) {
            this.quantity -= removedQuantity;
            return removedQuantity;
        }

        System.out.println("Pogs is not enough");
        return 0;
    }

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

