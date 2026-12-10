package ua.opu.slabidker.lab10;

public class Model {
    public enum Gender { MALE, FEMALE }

    private final String name;
    private final Gender gender;
    private final int height;
    private double weight;

    public Model(String name, Gender gender, int height, double weight) {
        if (height < 140 || height > 220) throw new IllegalArgumentException("Некоректний зріст моделі: " + height);
        if (weight <= 30 || weight > 150) throw new IllegalArgumentException("Некоректна вага моделі: " + weight);
        this.name = name;
        this.gender = gender;
        this.height = height;
        this.weight = weight;
    }

    public String getName() { return name; }
    public Gender getGender() { return gender; }
    public int getHeight() { return height; }
    public double getWeight() { return weight; }

    public void changeWeight(double delta) {
        weight += delta;
    }

    @Override
    public String toString() {
        return String.format("%s (%s, %d см, %.1f кг)", name, gender == Gender.MALE ? "хлопець" : "дівчина",
                height, weight);
    }
}
