package ua.opu.slabidker.lab9;

public interface Walking {
    double walkSpeed();

    default String walk(double km) {
        return name() + " іде " + km + " км за " + formatHours(km / walkSpeed());
    }

    String name();

    static double distance(Walking w, double hours) {
        return w.walkSpeed() * hours;
    }

    private String formatHours(double h) {
        long minutes = Math.round(h * 60);
        return (minutes / 60) + " год " + (minutes % 60) + " хв";
    }
}
