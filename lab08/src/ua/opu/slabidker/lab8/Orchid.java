package ua.opu.slabidker.lab8;

public class Orchid extends Flower {
    private int blossoms;

    public Orchid() {
        this("Орхідея", 5);
    }

    public Orchid(String name, int blossoms) {
        super(name, "Таїланд", "Thai Orchids", 12, 120);
        this.blossoms = blossoms;
    }

    public Orchid(Flower base, int blossoms) {
        super(base);
        this.blossoms = blossoms;
    }

    public int getBlossoms() { return blossoms; }
    public void setBlossoms(int blossoms) { this.blossoms = blossoms; }

    @Override
    public String careTips() {
        return "розсіяне світло, обприскувати";
    }

    @Override
    public String toString() {
        return super.toString() + ", квіток на гілці: " + blossoms;
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && blossoms == ((Orchid) o).blossoms;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + blossoms;
    }
}
