package ua.opu.slabidker.lab7.building;

public final class Buildings {
    private Buildings() {
        throw new AssertionError("Створення об'єктів класу Buildings заборонено");
    }

    public static Office office() {
        return new Office();
    }

    public static Office office(double area) {
        return new Office(area);
    }

    public static Office office(double area, int rooms) {
        return new Office(area, rooms);
    }

    public static OfficeFloor floor(int officesCount) {
        return new OfficeFloor(officesCount);
    }

    public static OfficeFloor floor(Office... offices) {
        return new OfficeFloor(offices);
    }

    public static OfficeBuilding detailedBuilding(String name, OfficeFloor... floors) {
        return new OfficeBuilding(name, floors) {
            @Override
            public void printInfo() {
                System.out.println("=== " + getName() + " ===");
                System.out.printf("Поверхів: %d, офісів: %d, кімнат: %d, площа: %.1f м²%n",
                        getFloorsCount(), getOfficesCount(), getTotalRooms(), getTotalArea());
                int number = 0;
                for (int f = 0; f < getFloorsCount(); f++) {
                    OfficeFloor floor = getFloor(f);
                    System.out.printf("  Поверх %d (%d оф., %.1f м²):%n",
                            f, floor.getOfficesCount(), floor.getTotalArea());
                    for (Office o : floor.getOffices()) {
                        System.out.printf("    #%-2d %8.1f м²  кімнат: %d%n", number++, o.getArea(), o.getRooms());
                    }
                }
            }
        };
    }

    public static OfficeBuilding briefBuilding(int floorsCount, int... officesPerFloor) {
        return new OfficeBuilding(floorsCount, officesPerFloor) {
            @Override
            public void printInfo() {
                System.out.println("[коротко] " + this);
            }
        };
    }

    public static OfficeBuilding copyOf(OfficeBuilding source) {
        OfficeBuilding copy = new OfficeBuilding(source) {
            @Override
            public void printInfo() {
                System.out.println("[копія] " + this);
            }
        };
        copy.setName(source.getName() + " (копія)");
        return copy;
    }
}
