package ua.opu.slabidker.lab8;

public class Chrysanthemum extends Flower {
    private double headDiameter;

    public Chrysanthemum() {
        this("Хризантема", 8);
    }

    public Chrysanthemum(String name, double headDiameter) {
        super(name, "Україна", "Квіти Поділля", 20, 45);
        this.headDiameter = headDiameter;
    }

    public Chrysanthemum(Flower base, double headDiameter) {
        super(base);
        this.headDiameter = headDiameter;
    }

    public double getHeadDiameter() { return headDiameter; }
    public void setHeadDiameter(double headDiameter) { this.headDiameter = headDiameter; }

    @Override
    public String careTips() {
        return "обірвати нижнє листя, міняти воду раз на 2 дні";
    }

    @Override
    public String toString() {
        return super.toString() + String.format(", суцвіття %.0f см", headDiameter);
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Double.compare(headDiameter, ((Chrysanthemum) o).headDiameter) == 0;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + Double.hashCode(headDiameter);
    }
}
