package ua.opu.slabidker.lab10;

import static ua.opu.slabidker.lab10.Model.Gender.FEMALE;
import static ua.opu.slabidker.lab10.Model.Gender.MALE;

public class Lab10 {
    Lab10() {
        System.out.println("Лабораторна робота №10");

        Dress evening = new Dress("Вечірня сукня", FEMALE, 172, 182, 58);
        Dress cocktail = new Dress("Коктейльна сукня", FEMALE, 168, 180, 55);
        Dress wedding = new Dress("Весільна сукня", FEMALE, 175, 185, 57);
        Dress suit = new Dress("Класичний костюм", MALE, 182, 192, 80);
        Couturier couturier = new Couturier("Ольга Вітрило",
                new Collection("Чорноморський бриз", evening, cocktail, wedding, suit));

        Model anna = new Model("Анна", FEMALE, 176, 54);
        Model kateryna = new Model("Катерина", FEMALE, 179, 54);
        Model sofia = new Model("Софія", FEMALE, 180, 52);
        Model maksym = new Model("Максим", MALE, 186, 76);
        Model iryna = new Model("Ірина", FEMALE, 174, 53);
        Model oleh = new Model("Олег", MALE, 179, 72);

        try (Podium podium = new Podium(couturier)) {
            podium.assign(evening, anna);
            podium.assign(cocktail, kateryna);
            podium.assign(wedding, sofia);
            podium.assign(suit, maksym);
            podium.addReserve(iryna, oleh);
            podium.show();

            System.out.println("\nУ день показу: Анна і Максим набрали вагу.");
            anna.changeWeight(+5);
            maksym.changeWeight(+6);

            podium.prepare();
            podium.show();
        } catch (ModelNotFitException e) {
            System.out.println("Помилка складання програми: " + e.getMessage());
        } finally {
            System.out.println("Показ завершено.");
        }

        System.out.println("\n--- Інші виняткові ситуації ---");

        try (Podium p = new Podium(couturier)) {
            p.assign(suit, sofia);
        } catch (ModelNotFitException e) {
            System.out.println("Перехоплено ModelNotFitException: " + e.getMessage());
        }

        Object[][] cases = {{"чужий образ"}, {"зріст 250"}};
        for (Object[] c : cases) {
            try (Podium p = new Podium(couturier)) {
                if (c[0].equals("чужий образ")) {
                    p.assign(new Dress("Піжама", MALE, 150, 200, 100), maksym);
                } else {
                    new Model("Велетень", MALE, 250, 90);
                }
            } catch (IllegalArgumentException | ModelNotFitException e) {
                System.out.println("Перехоплено " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        new Lab10();
    }
}
