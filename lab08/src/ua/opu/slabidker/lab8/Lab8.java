package ua.opu.slabidker.lab8;

public class Lab8 {
    Lab8() {
        System.out.println("Лабораторна робота №8");

        Flower base = new Flower("Польова квітка", 20);
        Flower[] assortment = {
                base,
                new Rose(),
                new Rose("Троянда Red Naomi", 70),
                new Carnation("Гвоздика", "біла"),
                new Tulip(),
                new Chrysanthemum(),
                new Orchid("Орхідея Phalaenopsis", 7),
                new Cactus(),
                new Rose(base, 40)
        };
        System.out.println("\n--- Асортимент (динамічна диспетчеризація toString() і careTips()) ---");
        for (Flower f : assortment) {
            System.out.println(f);
            System.out.println("     догляд: " + f.careTips());
        }

        System.out.println("\n--- Збираємо 3 букети ---");
        Bouquet b1 = new Bouquet("Класика");
        b1.add(new Rose("Троянда Red Naomi", 70), new Rose("Троянда Red Naomi", 70),
                new Rose("Троянда Red Naomi", 70), new Rose("Троянда Red Naomi", 70),
                new Rose("Троянда Red Naomi", 70));

        Bouquet b2 = new Bouquet("Весняний", 40);
        b2.add(new Tulip("Тюльпан", "Triumph"), new Tulip("Тюльпан", "Triumph"),
                new Tulip("Тюльпан", "Parrot"), new Carnation("Гвоздика", "рожева"),
                new Chrysanthemum("Хризантема кущова", 5));

        Bouquet b3 = new Bouquet("Екзотика", 80);
        b3.add(new Orchid(), new Rose(), new Chrysanthemum(), new Cactus("Кактус Ехінопсис", 12));

        Bouquet[] bouquets = {b1, b2, b3};
        for (Bouquet b : bouquets) b.print();

        System.out.println("\n--- Продаж ---");
        for (Bouquet b : bouquets) b.sell();
        b2.sell();
        new Cactus("Кактус Опунція", 20).sell();
        System.out.println("Усього продано квітів: " + Flower.getSoldCount());

        System.out.println("\n--- equals() і hashCode() ---");
        Rose r1 = new Rose("Троянда Red Naomi", 70);
        Rose r2 = new Rose("Троянда Red Naomi", 70);
        Rose r3 = new Rose("Троянда Red Naomi", 50);
        Flower asFlower = new Flower(r1);
        System.out.println("r1.equals(r2) = " + r1.equals(r2) + ", hash рівні: " + (r1.hashCode() == r2.hashCode()));
        System.out.println("r1.equals(r3) = " + r1.equals(r3));
        System.out.println("r1.equals(new Flower(r1)) = " + r1.equals(asFlower));

        System.out.println("\n--- Видалення об'єктів з пам'яті ---");
        r1 = r2 = r3 = null;
        asFlower = null;
        assortment = null;
        base = null;
        System.gc();
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Збирач сміття викликано");
    }

    public static void main(String[] args) {
        new Lab8();
    }
}
