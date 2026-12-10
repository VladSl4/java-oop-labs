package ua.opu.slabidker.lab9;

public interface Flying {
    double CLOUD_LEVEL = 2000;

    double flySpeed();

    double maxAltitude();

    String name();

    default String fly(double km) {
        return name() + " летить " + km + " км на висоті до " + maxAltitude() + " м" + cloudsInfo();
    }

    static Flying highest(Flying... fliers) {
        Flying best = null;
        for (Flying f : fliers) if (best == null || f.maxAltitude() > best.maxAltitude()) best = f;
        return best;
    }

    private String cloudsInfo() {
        return maxAltitude() > CLOUD_LEVEL ? " (вище хмар)" : "";
    }
}
