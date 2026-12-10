package ua.opu.slabidker.lab9;

public class Human extends Creature implements Walking, Running, Swimming {
    public Human(String name) {
        super(name);
    }

    @Override public double walkSpeed() { return 5; }
    @Override public double runSpeed() { return 12; }
    @Override public double swimSpeed() { return 3; }
    @Override public double maxDepth() { return 10; }
    @Override public double maxSpeed() { return runSpeed(); }
}
