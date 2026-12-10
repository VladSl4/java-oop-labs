package ua.opu.slabidker.lab7.building;

public abstract class OfficeBuilding {
    public static final String DEFAULT_NAME = "Офісна будівля";

    private String name;
    private OfficeFloor[] floors;

    OfficeBuilding() {
        this(1);
    }

    OfficeBuilding(int floorsCount) {
        this(DEFAULT_NAME, createFloors(floorsCount, null));
    }

    OfficeBuilding(int floorsCount, int... officesPerFloor) {
        this(DEFAULT_NAME, createFloors(floorsCount, officesPerFloor));
    }

    OfficeBuilding(String name, OfficeFloor... floors) {
        setName(name);
        this.floors = new OfficeFloor[floors.length];
        for (int i = 0; i < floors.length; i++) this.floors[i] = requireFloor(floors[i]);
    }

    OfficeBuilding(OfficeBuilding other) {
        this.name = other.name;
        this.floors = new OfficeFloor[other.floors.length];
        for (int i = 0; i < floors.length; i++) this.floors[i] = other.floors[i].copy();
    }

    private static OfficeFloor[] createFloors(int floorsCount, int[] officesPerFloor) {
        if (floorsCount <= 0) throw new IllegalArgumentException("Кількість поверхів має бути додатною");
        if (officesPerFloor != null && officesPerFloor.length != floorsCount) {
            throw new IllegalArgumentException("Масив кількості офісів має містити " + floorsCount + " значень");
        }
        OfficeFloor[] result = new OfficeFloor[floorsCount];
        for (int i = 0; i < floorsCount; i++) {
            result[i] = officesPerFloor == null ? new OfficeFloor() : new OfficeFloor(officesPerFloor[i]);
        }
        return result;
    }

    public abstract void printInfo();

    private OfficeFloor getFloorElement(int index) {
        checkIndex(index, floors.length);
        return floors[index];
    }

    private void addFloorElement(int index, OfficeFloor floor) {
        checkIndex(index, floors.length + 1);
        OfficeFloor[] result = new OfficeFloor[floors.length + 1];
        System.arraycopy(floors, 0, result, 0, index);
        result[index] = floor;
        System.arraycopy(floors, index, result, index + 1, floors.length - index);
        floors = result;
    }

    private OfficeFloor removeFloorElement(int index) {
        checkIndex(index, floors.length);
        OfficeFloor removed = floors[index];
        OfficeFloor[] result = new OfficeFloor[floors.length - 1];
        System.arraycopy(floors, 0, result, 0, index);
        System.arraycopy(floors, index + 1, result, index, floors.length - index - 1);
        floors = result;
        return removed;
    }

    private static void checkIndex(int index, int size) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Номер " + index + " поза межами [0; " + (size - 1) + "]");
        }
    }

    private static OfficeFloor requireFloor(OfficeFloor floor) {
        if (floor == null) throw new IllegalArgumentException("Поверх не може бути null");
        return floor;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = (name == null || name.isBlank()) ? DEFAULT_NAME : name;
    }

    public int getFloorsCount() {
        return floors.length;
    }

    public OfficeFloor[] getFloors() {
        return floors.clone();
    }

    public OfficeFloor getFloor(int number) {
        return getFloorElement(number);
    }

    public void setFloor(int number, OfficeFloor floor) {
        checkIndex(number, floors.length);
        floors[number] = requireFloor(floor);
    }

    public void addFloor(int number, OfficeFloor floor) {
        addFloorElement(number, requireFloor(floor));
    }

    public OfficeFloor removeFloor(int number) {
        return removeFloorElement(number);
    }

    public int getOfficesCount() {
        int sum = 0;
        for (OfficeFloor f : floors) sum += f.getOfficesCount();
        return sum;
    }

    public double getTotalArea() {
        double sum = 0;
        for (OfficeFloor f : floors) sum += f.getTotalArea();
        return sum;
    }

    public int getTotalRooms() {
        int sum = 0;
        for (OfficeFloor f : floors) sum += f.getTotalRooms();
        return sum;
    }

    public Office getOffice(int number) {
        int[] pos = locate(number);
        return floors[pos[0]].getOffice(pos[1]);
    }

    public void setOffice(int number, Office office) {
        int[] pos = locate(number);
        floors[pos[0]].setOffice(pos[1], office);
    }

    public void addOffice(int number, Office office) {
        if (number < 0 || number > getOfficesCount()) {
            throw new IndexOutOfBoundsException("Номер " + number + " поза межами [0; " + getOfficesCount() + "]");
        }
        for (OfficeFloor f : floors) {
            if (number <= f.getOfficesCount()) {
                f.addOffice(number, office);
                return;
            }
            number -= f.getOfficesCount();
        }
        throw new IllegalStateException("У будівлі немає поверхів");
    }

    public Office removeOffice(int number) {
        int[] pos = locate(number);
        return floors[pos[0]].removeOffice(pos[1]);
    }

    public Office getBestSpace() {
        Office best = null;
        for (OfficeFloor f : floors) {
            Office candidate = f.getBestSpace();
            if (candidate != null && (best == null || candidate.getArea() > best.getArea())) best = candidate;
        }
        return best;
    }

    public Office[] getOffices() {
        Office[] all = new Office[getOfficesCount()];
        int k = 0;
        for (OfficeFloor f : floors) {
            for (Office o : f.getOffices()) all[k++] = o;
        }
        return all;
    }

    public Office[] getSortedOffices() {
        Office[] a = getOffices();
        for (int i = 1; i < a.length; i++) {
            Office key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j].getArea() < key.getArea()) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
        return a;
    }

    private int[] locate(int number) {
        if (number < 0) throw new IndexOutOfBoundsException("Номер офісу < 0: " + number);
        int rest = number;
        for (int i = 0; i < floors.length; i++) {
            int count = floors[i].getOfficesCount();
            if (rest < count) return new int[]{i, rest};
            rest -= count;
        }
        throw new IndexOutOfBoundsException("Офісу з номером " + number + " немає (усього " + getOfficesCount() + ")");
    }

    public static boolean isOfficeBuilding(Object obj) {
        return obj instanceof OfficeBuilding;
    }

    @Override
    public String toString() {
        return String.format("%s: поверхів %d, офісів %d, площа %.1f м², кімнат %d",
                name, getFloorsCount(), getOfficesCount(), getTotalArea(), getTotalRooms());
    }
}
