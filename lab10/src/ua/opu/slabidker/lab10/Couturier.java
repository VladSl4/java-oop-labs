package ua.opu.slabidker.lab10;

public class Couturier {
    private final String name;
    private final Collection collection;

    public Couturier(String name, Collection collection) {
        this.name = name;
        this.collection = collection;
    }

    public String getName() { return name; }
    public Collection getCollection() { return collection; }
}
