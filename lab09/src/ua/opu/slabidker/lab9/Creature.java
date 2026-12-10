package ua.opu.slabidker.lab9;

public abstract class Creature implements Comparable<Creature>, Cloneable {
    private String name;

    protected Creature(String name) {
        this.name = name;
    }

    public String name() {
        return name;
    }

    public void rename(String name) {
        this.name = name;
    }

    public abstract double maxSpeed();

    @Override
    public int compareTo(Creature other) {
        return Double.compare(maxSpeed(), other.maxSpeed());
    }

    @Override
    public Creature clone() {
        try {
            return (Creature) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + name + ", до " + maxSpeed() + " км/год)";
    }
}
