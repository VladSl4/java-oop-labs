package ua.opu.slabidker.lab7;

import ua.opu.slabidker.lab7.building.Buildings;
import ua.opu.slabidker.lab7.building.Office;
import ua.opu.slabidker.lab7.building.OfficeBuilding;
import ua.opu.slabidker.lab7.building.OfficeFloor;

public class Lab7 {
    Lab7() {
        System.out.println("Лабораторна робота №7");

        OfficeBuilding bc = Buildings.detailedBuilding("БЦ \"Морський\"",
                Buildings.floor(Buildings.office(120, 3), Buildings.office(80, 2)),
                Buildings.floor(Buildings.office(200, 5), Buildings.office(), Buildings.office(60)),
                Buildings.floor(Buildings.office(310, 6)));
        bc.printInfo();

        section("Константи класів (доступні без створення об'єктів)");
        System.out.println("Office.DEFAULT_AREA = " + Office.DEFAULT_AREA
                + ", Office.DEFAULT_ROOMS = " + Office.DEFAULT_ROOMS
                + ", OfficeFloor.DEFAULT_OFFICES = " + OfficeFloor.DEFAULT_OFFICES);

        section("Отримання поверху та офісу за номером");
        System.out.println("getFloor(1)   -> " + bc.getFloor(1));
        System.out.println("getOffice(3)  -> " + bc.getOffice(3) + "  (наскрізна нумерація з нуля)");
        System.out.println("getBestSpace()-> " + bc.getBestSpace());

        section("Зміна, додавання та видалення офісів");
        bc.setOffice(3, Buildings.office(95, 2));
        System.out.println("setOffice(3, 95 м²/2)     -> " + bc.getOffice(3));
        bc.addOffice(5, Buildings.office(150, 4));
        System.out.println("addOffice(5, 150 м²/4)    -> офісів: " + bc.getOfficesCount());
        Office removed = bc.removeOffice(0);
        System.out.println("removeOffice(0)           -> видалено " + removed);
        bc.setFloor(0, Buildings.floor(Buildings.office(45, 1), Buildings.office(55, 1)));
        System.out.println("setFloor(0, новий поверх) -> " + bc.getFloor(0));
        bc.printInfo();

        section("Офіси, відсортовані за спаданням площі");
        for (Office o : bc.getSortedOffices()) System.out.println("  " + o);

        section("Методи, що повертають об'єкти свого класу");
        Office base = bc.getOffice(0);
        Office bigger = base.withArea(base.getArea() * 2);
        System.out.println("base = " + base + ", base.withArea(x2) = " + bigger);
        Office copy = base.copy();
        copy.set(77);
        System.out.println("copy.set(77): copy = " + copy + ", base без змін = " + base);

        section("Будівля з кількості поверхів і масиву кількості офісів");
        OfficeBuilding small = Buildings.briefBuilding(3, 2, 1, 4);
        small.printInfo();
        OfficeBuilding copyOfBc = Buildings.copyOf(bc);
        copyOfBc.removeOffice(0);
        copyOfBc.printInfo();
        System.out.println("[оригінал] " + bc);

        section("Статичні методи перевірки типу");
        Object[] objects = {bc, bc.getFloor(0), bc.getOffice(0), "рядок"};
        for (Object o : objects) {
            System.out.printf("%-14s isOfficeBuilding=%-5b isOfficeFloor=%-5b isOffice=%b%n",
                    o.getClass().getSimpleName().isEmpty() ? "(анонімний)" : o.getClass().getSimpleName(),
                    OfficeBuilding.isOfficeBuilding(o), OfficeFloor.isOfficeFloor(o), Office.isOffice(o));
        }

        section("Обробка помилок");
        try {
            bc.getOffice(100);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
        try {
            Buildings.office(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
        try {
            Buildings.briefBuilding(2, 1, 2, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void section(String title) {
        System.out.println("\n--- " + title + " ---");
    }

    public static void main(String[] args) {
        new Lab7();
    }
}
