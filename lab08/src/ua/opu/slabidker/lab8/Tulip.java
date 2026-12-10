package ua.opu.slabidker.lab8;

import java.util.Objects;

public class Tulip extends Flower {
    private String variety;

    public Tulip() {
        this("Тюльпан", "Darwin");
    }

    public Tulip(String name, String variety) {
        super(name, "Нідерланди", "Royal FloraHolland", 6, 40);
        this.variety = variety;
    }

    public Tulip(Flower base, String variety) {
        super(base);
        this.variety = variety;
    }

    public String getVariety() { return variety; }
    public void setVariety(String variety) { this.variety = variety; }

    @Override
    public String careTips() {
        return "мало води, подалі від фруктів";
    }

    @Override
    public String toString() {
        return super.toString() + ", сорт: " + variety;
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Objects.equals(variety, ((Tulip) o).variety);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), variety);
    }
}
