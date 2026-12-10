package ua.opu.slabidker.lab9;

public class Train extends Creature implements Running {
    private final double speed;

    public Train(String name, double speed) {
        super(name);
        this.speed = speed;
    }

    @Override public double runSpeed() { return speed; }
    @Override public double maxSpeed() { return speed; }

    @Override
    public String run(double km) {
        return name() + " проходить " + km + " км по рейках за " + Math.round(km / speed * 60) + " хв";
    }
}
