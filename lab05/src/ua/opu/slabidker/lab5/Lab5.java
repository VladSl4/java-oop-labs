package ua.opu.slabidker.lab5;

import java.util.Locale;
import java.util.Scanner;

public class Lab5 {
    static final int K = 7;

    Lab5() {
        System.out.println("Лабораторна робота №5");
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Введіть координати центру вхідного кола x0 y0: ");
        double x0 = sc.nextDouble(), y0 = sc.nextDouble();
        System.out.print("Введіть радіус вхідного кола R: ");
        double radius = sc.nextDouble();
        if (radius <= 0) {
            System.out.println("Помилка: радіус має бути додатним.");
            return;
        }

        double[][] level1 = innerCenters(x0, y0, radius);
        double r1 = radius / 3;
        double[][][] fractal = new double[K][][];
        for (int i = 0; i < K; i++) {
            fractal[i] = innerCenters(level1[i][0], level1[i][1], r1);
        }

        System.out.printf("%nРадіус кіл 1-го рівня: %.4f, радіус кіл 2-го рівня: %.4f%n", r1, r1 / 3);
        System.out.println("Центри кіл 1-го рівня:");
        for (int i = 0; i < K; i++) {
            System.out.printf("  C%d = (%8.3f; %8.3f)%n", i, level1[i][0], level1[i][1]);
        }
        System.out.println("\nМатриця 7 x 7 центрів кіл 2-го рівня (рядок i - коло C_i):");
        printMatrix(fractal);
    }

    static double[][] innerCenters(double cx, double cy, double r) {
        double[][] c = new double[K][2];
        c[0][0] = cx;
        c[0][1] = cy;
        double dist = 2 * r / 3;
        for (int k = 1; k < K; k++) {
            double angle = Math.toRadians(60 * (k - 1));
            c[k][0] = round(cx + dist * Math.cos(angle));
            c[k][1] = round(cy + dist * Math.sin(angle));
        }
        return c;
    }

    private static double round(double v) {
        double r = Math.round(v * 1e9) / 1e9;
        return r == 0 ? 0 : r;
    }

    static void printMatrix(double[][][] m) {
        for (double[][] row : m) {
            StringBuilder sb = new StringBuilder();
            for (double[] p : row) {
                sb.append(String.format("(%6.2f;%6.2f) ", p[0], p[1]));
            }
            System.out.println(sb.toString().stripTrailing());
        }
    }

    public static void main(String[] args) {
        new Lab5();
    }
}
