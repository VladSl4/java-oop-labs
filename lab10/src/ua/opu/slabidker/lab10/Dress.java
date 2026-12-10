package ua.opu.slabidker.lab10;

public class Dress {
    private final String title;
    private final Model.Gender gender;
    private final int minHeight;
    private final int maxHeight;
    private final double maxWeight;

    public Dress(String title, Model.Gender gender, int minHeight, int maxHeight, double maxWeight) {
        if (minHeight > maxHeight) throw new IllegalArgumentException("minHeight > maxHeight для " + title);
        this.title = title;
        this.gender = gender;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.maxWeight = maxWeight;
    }

    public String getTitle() { return title; }

    public boolean fits(Model m) {
        return m.getGender() == gender && m.getHeight() >= minHeight && m.getHeight() <= maxHeight
                && m.getWeight() <= maxWeight;
    }

    public String mismatch(Model m) {
        if (m.getGender() != gender) return "не та стать";
        if (m.getHeight() < minHeight || m.getHeight() > maxHeight)
            return "зріст " + m.getHeight() + " см поза [" + minHeight + "; " + maxHeight + "]";
        if (m.getWeight() > maxWeight)
            return String.format("вага %.1f кг > %.1f кг", m.getWeight(), maxWeight);
        return "підходить";
    }

    @Override
    public String toString() {
        return "\"" + title + "\"";
    }
}
