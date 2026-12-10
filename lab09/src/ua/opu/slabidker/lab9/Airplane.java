package ua.opu.slabidker.lab9;

public class Airplane extends Creature implements Flying {
    private int[] seats;

    public Airplane(String name, int economy, int business) {
        super(name);
        seats = new int[]{economy, business};
    }

    @Override public double flySpeed() { return 850; }
    @Override public double maxAltitude() { return 11000; }
    @Override public double maxSpeed() { return flySpeed(); }

    public int[] getSeats() { return seats; }

    @Override
    public Airplane clone() {
        Airplane copy = (Airplane) super.clone();
        copy.seats = seats.clone();
        return copy;
    }
}
