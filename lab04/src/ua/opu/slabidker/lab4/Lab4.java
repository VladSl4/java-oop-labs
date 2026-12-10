package ua.opu.slabidker.lab4;

public class Lab4 {
    static final int FIRST = 1;
    static final int LAST = 50_000;
    static final int BAD_DIGIT = 2;

    Lab4() {
        System.out.println("Лабораторна робота №4");

        int defective = 0;
        for (int number = FIRST; number <= LAST; number++) {
            if (containsDigit(number, BAD_DIGIT)) defective++;
        }

        int good = 0;
        int number = FIRST;
        do {
            if (!containsDigit(number, BAD_DIGIT)) good++;
            number++;
        } while (number <= LAST);

        System.out.println("Усього табличок:                  " + (LAST - FIRST + 1));
        System.out.println("Бракованих (містять цифру 2):     " + defective);
        System.out.println("Правильно надрукованих:           " + good);
        System.out.println("Перевірка (брак + норма = всього): "
                + (defective + good == LAST - FIRST + 1 ? "так" : "ні"));

        System.out.print("Перші 10 бракованих табличок: ");
        int shown = 0;
        for (int n = FIRST; n <= LAST && shown < 10; n++) {
            if (!containsDigit(n, BAD_DIGIT)) continue;
            System.out.printf("%05d ", n);
            shown++;
        }
        System.out.println();
    }

    static boolean containsDigit(int number, int digit) {
        while (number > 0) {
            if (number % 10 == digit) return true;
            number /= 10;
        }
        return false;
    }

    public static void main(String[] args) {
        new Lab4();
    }
}
