package ua.opu.slabidker.lab9;

public interface Running {
    double runSpeed();

    String name();

    default String run(double km) {
        return name() + " біжить " + km + " км за " + minutes(km) + " хв";
    }

    static Running faster(Running a, Running b) {
        return a.runSpeed() >= b.runSpeed() ? a : b;
    }

    private long minutes(double km) {
        return Math.round(km / runSpeed() * 60);
    }
}
