package ua.opu.slabidker.lab7.building;

public class Office {
    public static final double DEFAULT_AREA = 250;

    public static final int DEFAULT_ROOMS = 1;

    private double area;
    private int rooms;

    Office() {
        this(DEFAULT_AREA, DEFAULT_ROOMS);
    }

    Office(double area) {
        this(area, DEFAULT_ROOMS);
    }

    Office(double area, int rooms) {
        setArea(area);
        setRooms(rooms);
    }

    Office(Office other) {
        this(other.area, other.rooms);
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        if (area <= 0) throw new IllegalArgumentException("Площа офісу має бути додатною: " + area);
        this.area = area;
    }

    public int getRooms() {
        return rooms;
    }

    public void setRooms(int rooms) {
        if (rooms <= 0) throw new IllegalArgumentException("Кількість кімнат має бути додатною: " + rooms);
        this.rooms = rooms;
    }

    public void set(double area) {
        set(area, DEFAULT_ROOMS);
    }

    public void set(double area, int rooms) {
        setArea(area);
        setRooms(rooms);
    }

    public Office withArea(double area) {
        return new Office(area, this.rooms);
    }

    public Office copy() {
        return new Office(this);
    }

    public static boolean isOffice(Object obj) {
        return obj instanceof Office;
    }

    public void print() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format("Офіс[%.1f м², кімнат: %d]", area, rooms);
    }
}
