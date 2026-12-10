package ua.opu.slabidker.lab9;

public class Bird extends Creature implements Walking, Flying {
    private final double flySpeed;
    private final double altitude;

    public Bird(String name, double flySpeed, double altitude) {
        super(name);
        this.flySpeed = flySpeed;
        this.altitude = altitude;
    }

    @Override public double walkSpeed() { return 2; }
    @Override public double flySpeed() { return flySpeed; }
    @Override public double maxAltitude() { return altitude; }
    @Override public double maxSpeed() { return flySpeed; }
}
