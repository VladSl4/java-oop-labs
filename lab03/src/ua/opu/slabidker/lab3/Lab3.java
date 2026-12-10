package ua.opu.slabidker.lab3;

import java.util.Scanner;

public class Lab3 {
    Lab3() {
        System.out.println("Лабораторна робота №3");
        Scanner sc = new Scanner(System.in);
        char direction = 'N';
        System.out.println("Початкова орієнтація локатора: " + direction + " (" + directionName(direction) + ")");

        for (int i = 1; i <= 2; i++) {
            System.out.print("Введіть команду N" + i + " (1, -1 або 2): ");
            if (!sc.hasNextInt()) {
                System.out.println("Помилка: команда має бути цілим числом.");
                return;
            }
            int command = sc.nextInt();
            char next = execute(direction, command);
            if (next == '?') {
                System.out.println("Помилка: невідома команда " + command + ".");
                return;
            }
            System.out.println("  " + direction + " -> " + next + "  (" + commandName(command) + ")");
            direction = next;
        }
        System.out.println("Кінцева орієнтація локатора: " + direction + " (" + directionName(direction) + ")");
    }

    static char execute(char direction, int command) {
        switch (command) {
            case 1:  return turnRight(direction);
            case -1: return turnLeft(direction);
            case 2:  return turnRight(turnRight(direction));
            default: return '?';
        }
    }

    static char turnRight(char d) {
        switch (d) {
            case 'N': return 'E';
            case 'E': return 'S';
            case 'S': return 'W';
            default:  return 'N';
        }
    }

    static char turnLeft(char d) {
        if (d == 'N') return 'W';
        else if (d == 'W') return 'S';
        else if (d == 'S') return 'E';
        else return 'N';
    }

    static String directionName(char d) {
        return d == 'N' ? "північ" : d == 'E' ? "схід" : d == 'S' ? "південь" : "захід";
    }

    static String commandName(int c) {
        return switch (c) {
            case 1 -> "поворот праворуч";
            case -1 -> "поворот ліворуч";
            default -> "поворот у зворотний бік";
        };
    }

    public static void main(String[] args) {
        new Lab3();
    }
}
