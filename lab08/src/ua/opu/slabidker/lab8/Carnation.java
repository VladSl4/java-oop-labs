package ua.opu.slabidker.lab8;

import java.util.Objects;

public class Carnation extends Flower {
    private String color;

    public Carnation() {
        this("Гвоздика", "червона");
    }

    public Carnation(String name, String color) {
        super(name, "Колумбія", "Flores del Sol", 14, 35);
        this.color = color;
    }

    public Carnation(Flower base, String color) {
        super(base);
        this.color = color;
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    @Override
    public String careTips() {
        return "тримати в прохолоді, вода кімнатної температури";
    }

    @Override
    public String toString() {
        return super.toString() + ", колір: " + color;
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Objects.equals(color, ((Carnation) o).color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), color);
    }
}
