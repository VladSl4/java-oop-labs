package ua.opu.slabidker.lab9;

import java.util.Arrays;

public class Lab9 {
    Lab9() {
        System.out.println("Лабораторна робота №9");

        Creature[] all = {
                new Human("Людина"),
                new Bird("Лелека", 45, 3000),
                new Bird("Горобець", 35, 100),
                new Beast("Гепард", 110),
                new Beast("Ведмідь", 50),
                new Airplane("Boeing 737", 160, 20),
                new Train("Інтерсіті", 160)
        };

        System.out.println("\n--- Динамічна диспетчеризація через посилання на інтерфейси ---");
        for (Creature c : all) {
            System.out.println(c);
            if (c instanceof Walking w) System.out.println("   " + w.walk(10));
            if (c instanceof Running r) System.out.println("   " + r.run(10));
            if (c instanceof Swimming s) System.out.println("   " + s.swim(1));
            if (c instanceof Flying f) System.out.println("   " + f.fly(100));
        }

        System.out.println("\n--- Статичні методи інтерфейсів ---");
        Walking human = (Walking) all[0];
        System.out.println("Людина за 3 год пройде " + Walking.distance(human, 3) + " км");
        Running cheetah = (Running) all[3], train = (Running) all[6];
        System.out.println("Швидше: " + Running.faster(cheetah, train).name());
        System.out.println("Може пірнати: людина - " + Swimming.canDive((Swimming) all[0])
                + ", ведмідь - " + Swimming.canDive((Swimming) all[4]));
        Flying top = Flying.highest((Flying) all[1], (Flying) all[2], (Flying) all[5]);
        System.out.println("Найвище літає: " + top.name());

        System.out.println("\n--- Comparable: сортування за максимальною швидкістю ---");
        Creature[] sorted = all.clone();
        Arrays.sort(sorted);
        for (Creature c : sorted) System.out.printf("  %-12s %6.1f км/год%n", c.name(), c.maxSpeed());

        System.out.println("\n--- Cloneable ---");
        Airplane plane = (Airplane) all[5];
        Airplane planeCopy = plane.clone();
        planeCopy.rename("Boeing 737 (борт 2)");
        planeCopy.getSeats()[0] = 150;
        System.out.println("оригінал: " + plane.name() + ", місць " + Arrays.toString(plane.getSeats()));
        System.out.println("копія:    " + planeCopy.name() + ", місць " + Arrays.toString(planeCopy.getSeats()));
        Creature bird = all[1].clone();
        System.out.println("клон птаха: " + bird + ", той самий об'єкт? " + (bird == all[1])
                + ", рівні за швидкістю? " + (bird.compareTo(all[1]) == 0));
    }

    public static void main(String[] args) {
        new Lab9();
    }
}
