package ua.opu.slabidker.lab2;

import java.util.Scanner;

public class Lab2 {
    private static final String[] DIGIT_NAMES = {
            "zero", "one", "two", "three", "four",
            "five", "six", "seven", "eight", "nine"
    };

    Lab2() {
        System.out.println("Лабораторна робота №2");
        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть рядок: ");
        String source = sc.nextLine();

        String result = replaceDigits(source);
        System.out.println("Результат:     " + result);
        System.out.println("Замінено цифр: " + countDigits(source));
    }

    static String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s.length() * 2);
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                sb.append(DIGIT_NAMES[ch - '0']);
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    static int countDigits(String s) {
        int count = 0;
        for (char ch : s.toCharArray()) {
            if (ch >= '0' && ch <= '9') count++;
        }
        return count;
    }

    public static void main(String[] args) {
        new Lab2();
    }
}
