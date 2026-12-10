package ua.opu.slabidker.lab1;

import java.util.Locale;
import java.util.Scanner;

public class Lab1 {
    private final Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    Lab1() {
        System.out.println("Лабораторна робота №1");
        task1();
        task2();
    }

    /*Завдання 1.*/
    void task1() {
        System.out.println("\n---=ЗАВДАННЯ 1=---");
        double x = 1.5, y = 0.8, m = 2, alpha = 0.6, beta = 0.4;

        double k1 = m * m + 2.8 * m + 0.355;
        double k2 = Math.pow(Math.cos(alpha), m) + Math.pow(Math.sin(beta), m);
        double k3 = m * m * m + 3.1 * m * m - 0.5 * m + 1;
        double k4 = Math.cos(m * alpha) + Math.sin(m * beta);
        double n = Math.pow(x, k1 / k2) / Math.pow(y, k3 / k4);

        System.out.printf("x=%.2f, y=%.2f, m=%.0f, alpha=%.2f, beta=%.2f%n", x, y, m, alpha, beta);
        System.out.printf("K1=%.6f, K2=%.6f, K3=%.6f, K4=%.6f%n", k1, k2, k3, k4);
        System.out.printf("N=%.6f%n", n);
    }

    /*Завдання 2.*/
    void task2() {
        System.out.println("\n---=ЗАВДАННЯ 2=---");
        System.out.print("Введіть сторони a, b, c внутрішнього трикутника: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        System.out.print("Введіть сторони d, e, f зовнішнього трикутника: ");
        double d = sc.nextDouble(), e = sc.nextDouble(), f = sc.nextDouble();

        double r = circumradius(a, b, c);
        double bigR = circumradius(d, e, f);
        if (Double.isNaN(r) || Double.isNaN(bigR)) {
            System.out.println("Помилка: зі сторін неможливо побудувати трикутник.");
            return;
        }
        System.out.printf("Радіус внутрішнього кола r = %.4f%n", r);
        System.out.printf("Радіус зовнішнього кола R = %.4f%n", bigR);
        if (bigR <= r) {
            System.out.println("Помилка: зовнішнє коло має бути більшим за внутрішнє.");
            return;
        }
        double ring = Math.PI * (bigR * bigR - r * r);
        System.out.printf("Площа кільця S = %.4f%n", ring);
    }

    static double circumradius(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
            return Double.NaN;
        }
        double p = (a + b + c) / 2;
        double s = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        double sinBeta = 2 * s / (b * c);
        return a / (2 * sinBeta);
    }

    public static void main(String[] args) {
        new Lab1();
    }
}
