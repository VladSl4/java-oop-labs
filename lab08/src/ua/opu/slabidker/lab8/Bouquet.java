package ua.opu.slabidker.lab8;

import java.util.Arrays;

public class Bouquet {
    public static final double DEFAULT_WRAPPING = 50;

    private final String title;
    private Flower[] flowers = new Flower[0];
    private final double wrapping;
    private boolean sold;

    public Bouquet(String title) {
        this(title, DEFAULT_WRAPPING);
    }

    public Bouquet(String title, double wrapping) {
        this.title = title;
        this.wrapping = wrapping;
    }

    public boolean add(Flower flower) {
        if (!flower.canBeInBouquet()) {
            System.out.println("  ! \"" + flower.getName() + "\" не можна додати до букета \"" + title
                    + "\" - продається лише окремо");
            return false;
        }
        flowers = Arrays.copyOf(flowers, flowers.length + 1);
        flowers[flowers.length - 1] = flower;
        return true;
    }

    public void add(Flower... several) {
        for (Flower f : several) add(f);
    }

    public int size() {
        return flowers.length;
    }

    public double getCost() {
        double sum = wrapping;
        for (Flower f : flowers) sum += f.getPrice();
        return sum;
    }

    public int getShelfLife() {
        int min = Integer.MAX_VALUE;
        for (Flower f : flowers) min = Math.min(min, f.getStorageDays());
        return flowers.length == 0 ? 0 : min;
    }

    public void sell() {
        if (sold) {
            System.out.println("Букет \"" + title + "\" вже продано");
            return;
        }
        sold = true;
        Flower.registerSale(flowers.length);
        System.out.printf("Продано букет \"%s\" (%d квітів) за %.2f грн%n", title, flowers.length, getCost());
    }

    public void print() {
        System.out.printf("Букет \"%s\": %d квітів, оформлення %.2f грн, вартість %.2f грн, свіжий %d дн.%n",
                title, flowers.length, wrapping, getCost(), getShelfLife());
        for (Flower f : flowers) System.out.println("   - " + f);
    }
}
