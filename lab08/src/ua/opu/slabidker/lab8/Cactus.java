package ua.opu.slabidker.lab8;

public final class Cactus extends Flower {
    private int height;

    public Cactus() {
        this("Кактус", 15);
    }

    public Cactus(String name, int height) {
        super(name, "Мексика", "Desert Garden", 365, 90);
        this.height = height;
    }

    public Cactus(Flower base, int height) {
        super(base);
        this.height = height;
    }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    @Override
    public boolean canBeInBouquet() {
        return false;
    }

    @Override
    public String careTips() {
        return "поливати раз на місяць";
    }

    @Override
    public String toString() {
        return super.toString() + ", висота " + height + " см";
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && height == ((Cactus) o).height;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + height;
    }
}
