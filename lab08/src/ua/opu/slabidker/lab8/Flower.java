package ua.opu.slabidker.lab8;

import java.lang.ref.Cleaner;
import java.util.Objects;

public class Flower extends Plant {
    private static int soldCount = 0;

    private static int createdCount = 0;

    private static final Cleaner CLEANER = Cleaner.create();

    public static final String DEFAULT_COUNTRY = "Україна";
    public static final String DEFAULT_PRODUCER = "Одеська оранжерея";

    private String country;
    private String producer;
    private int storageDays;
    private double price;
    private final int id;

    public Flower() {
        this("Квітка");
    }

    public Flower(String name) {
        this(name, DEFAULT_COUNTRY, DEFAULT_PRODUCER, 7, 30);
    }

    public Flower(String name, double price) {
        this(name, DEFAULT_COUNTRY, DEFAULT_PRODUCER, 7, price);
    }

    public Flower(String name, String country, String producer, int storageDays, double price) {
        super(name);
        this.country = country;
        this.producer = producer;
        setStorageDays(storageDays);
        setPrice(price);
        this.id = ++createdCount;
        String label = getClass().getSimpleName() + " #" + id;
        CLEANER.register(this, () -> System.out.println("  [GC] об'єкт " + label + " видалено з пам'яті"));
    }

    public Flower(Flower other) {
        this(other.name, other.country, other.producer, other.storageDays, other.price);
    }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getProducer() { return producer; }
    public void setProducer(String producer) { this.producer = producer; }

    public int getStorageDays() { return storageDays; }

    public void setStorageDays(int storageDays) {
        if (storageDays <= 0) throw new IllegalArgumentException("Термін зберігання має бути додатним");
        this.storageDays = storageDays;
    }

    public final double getPrice() { return price; }

    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Ціна не може бути від'ємною");
        this.price = price;
    }

    public int getId() { return id; }

    public static int getSoldCount() { return soldCount; }

    protected static void registerSale(int count) {
        soldCount += count;
    }

    public boolean canBeInBouquet() {
        return true;
    }

    public void sell() {
        registerSale(1);
        System.out.printf("Продано окремо: %s за %.2f грн%n", name, price);
    }

    @Override
    public String careTips() {
        return "міняти воду щодня";
    }

    @Override
    public String toString() {
        return String.format("%s \"%s\" (%s, %s, %d дн., %.2f грн)",
                getClass().getSimpleName(), name, country, producer, storageDays, price);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flower f = (Flower) o;
        return storageDays == f.storageDays && Double.compare(price, f.price) == 0
                && Objects.equals(name, f.name) && Objects.equals(country, f.country)
                && Objects.equals(producer, f.producer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, country, producer, storageDays, price);
    }
}
