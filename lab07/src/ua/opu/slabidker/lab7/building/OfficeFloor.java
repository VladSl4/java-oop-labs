package ua.opu.slabidker.lab7.building;

public class OfficeFloor {
    public static final int DEFAULT_OFFICES = 1;

    private Office[] offices;

    OfficeFloor() {
        this(DEFAULT_OFFICES);
    }

    OfficeFloor(int officesCount) {
        if (officesCount < 0) throw new IllegalArgumentException("Кількість офісів < 0");
        offices = new Office[officesCount];
        for (int i = 0; i < officesCount; i++) offices[i] = new Office();
    }

    OfficeFloor(Office... offices) {
        this.offices = new Office[offices.length];
        for (int i = 0; i < offices.length; i++) this.offices[i] = requireOffice(offices[i]);
    }

    OfficeFloor(OfficeFloor other) {
        this.offices = new Office[other.offices.length];
        for (int i = 0; i < offices.length; i++) this.offices[i] = other.offices[i].copy();
    }

    private Office getElement(int index) {
        checkIndex(index, offices.length);
        return offices[index];
    }

    private void addElement(int index, Office office) {
        checkIndex(index, offices.length + 1);
        Office[] result = new Office[offices.length + 1];
        System.arraycopy(offices, 0, result, 0, index);
        result[index] = office;
        System.arraycopy(offices, index, result, index + 1, offices.length - index);
        offices = result;
    }

    private Office removeElement(int index) {
        checkIndex(index, offices.length);
        Office removed = offices[index];
        Office[] result = new Office[offices.length - 1];
        System.arraycopy(offices, 0, result, 0, index);
        System.arraycopy(offices, index + 1, result, index, offices.length - index - 1);
        offices = result;
        return removed;
    }

    private static void checkIndex(int index, int size) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Номер " + index + " поза межами [0; " + (size - 1) + "]");
        }
    }

    private static Office requireOffice(Office office) {
        if (office == null) throw new IllegalArgumentException("Офіс не може бути null");
        return office;
    }

    public int getOfficesCount() {
        return offices.length;
    }

    public double getTotalArea() {
        double sum = 0;
        for (Office o : offices) sum += o.getArea();
        return sum;
    }

    public int getTotalRooms() {
        int sum = 0;
        for (Office o : offices) sum += o.getRooms();
        return sum;
    }

    public Office[] getOffices() {
        return offices.clone();
    }

    public Office getOffice(int number) {
        return getElement(number);
    }

    public void setOffice(int number, Office office) {
        checkIndex(number, offices.length);
        offices[number] = requireOffice(office);
    }

    public void addOffice(int number, Office office) {
        addElement(number, requireOffice(office));
    }

    public void addOffice(Office office) {
        addOffice(offices.length, office);
    }

    public Office removeOffice(int number) {
        return removeElement(number);
    }

    public Office getBestSpace() {
        Office best = null;
        for (Office o : offices) {
            if (best == null || o.getArea() > best.getArea()) best = o;
        }
        return best;
    }

    public OfficeFloor copy() {
        return new OfficeFloor(this);
    }

    public static boolean isOfficeFloor(Object obj) {
        return obj instanceof OfficeFloor;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Поверх{офісів: " + offices.length + "; ");
        for (int i = 0; i < offices.length; i++) {
            if (i > 0) sb.append(", ");
            sb.append(String.format("%.0f/%d", offices[i].getArea(), offices[i].getRooms()));
        }
        return sb.append('}').toString();
    }
}
