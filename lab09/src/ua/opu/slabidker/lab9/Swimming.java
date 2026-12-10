package ua.opu.slabidker.lab9;

public interface Swimming {
    double swimSpeed();

    String name();

    default double maxDepth() {
        return 0;
    }

    default String swim(double km) {
        return name() + " пливе " + km + " км" + depthInfo();
    }

    static boolean canDive(Swimming s) {
        return s.maxDepth() > 0;
    }

    private String depthInfo() {
        return maxDepth() > 0 ? " і може пірнати на " + maxDepth() + " м" : " по поверхні";
    }
}
