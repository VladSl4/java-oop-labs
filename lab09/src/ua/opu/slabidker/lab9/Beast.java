package ua.opu.slabidker.lab9;

public class Beast extends Creature implements Walking, Running, Swimming {
    private final double runSpeed;

    public Beast(String name, double runSpeed) {
        super(name);
        this.runSpeed = runSpeed;
    }

    @Override public double walkSpeed() { return 6; }
    @Override public double runSpeed() { return runSpeed; }
    @Override public double swimSpeed() { return 4; }
    @Override public double maxSpeed() { return runSpeed; }
}
