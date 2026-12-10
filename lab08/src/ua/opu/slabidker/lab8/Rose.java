package ua.opu.slabidker.lab8;

import java.util.Objects;

public class Rose extends Flower {
    private int stemLength;
    private boolean thorns;

    public Rose() {
        this("Троянда", 60);
    }

    public Rose(String name, int stemLength) {
        this(name, "Еквадор", "Rosaprima", 10, 65, stemLength, true);
    }

    public Rose(String name, String country, String producer, int storageDays, double price,
                int stemLength, boolean thorns) {
        super(name, country, producer, storageDays, price);
        this.stemLength = stemLength;
        this.thorns = thorns;
    }

    public Rose(Flower base, int stemLength) {
        super(base);
        this.stemLength = stemLength;
        this.thorns = true;
    }

    public int getStemLength() { return stemLength; }
    public void setStemLength(int stemLength) { this.stemLength = stemLength; }
    public boolean hasThorns() { return thorns; }
    public void setThorns(boolean thorns) { this.thorns = thorns; }

    @Override
    public String careTips() {
        return super.careTips() + ", підрізати стебло під кутом";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" стебло %d см%s", stemLength, thorns ? ", з шипами" : "");
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && stemLength == ((Rose) o).stemLength && thorns == ((Rose) o).thorns;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), stemLength, thorns);
    }
}
