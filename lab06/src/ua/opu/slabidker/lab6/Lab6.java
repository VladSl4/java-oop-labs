package ua.opu.slabidker.lab6;

import java.time.LocalDate;
import java.time.MonthDay;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Lab6 {
    static final DateTimeFormatter DATE = DateTimeFormatter.ofPattern("dd.MM.uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private final Scanner sc = new Scanner(System.in);
    private final Map<String, String> options;
    private final LocalDate today;

    Lab6(String[] args) {
        this(args, LocalDate.now());
    }

    Lab6(String[] args, LocalDate today) {
        this.today = today;
        System.out.println("Лабораторна робота №6");
        options = parseArgs(args);
        if (options == null) return;
        if (options.containsKey("help")) {
            printUsage();
            return;
        }

        String name = valueOrAsk("name", "Введіть ім'я: ");
        String surname = valueOrAsk("surname", "Введіть прізвище: ");
        System.out.println(greeting(name, surname));

        LocalDate birthday = null;
        String raw = options.get("birthday");
        while (birthday == null) {
            if (raw == null) {
                System.out.print("Введіть дату народження (ДД.ММ.РРРР): ");
                raw = sc.nextLine().trim();
            }
            try {
                birthday = LocalDate.parse(raw, DATE);
                if (birthday.isAfter(today)) {
                    System.out.println("Дата народження не може бути в майбутньому.");
                    birthday = null;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Некоректна дата: \"" + raw + "\"");
            }
            raw = null;
        }
        System.out.println(birthdayMessage(name, birthday, today));

        String text = valueOrAsk("text", "Введіть довільний рядок: ");
        System.out.println("Коди Unicode (dec): " + join(unicodeCodes(text)));
        System.out.println("Коди Unicode (hex): " + toHex(unicodeCodes(text)));
    }

    static Map<String, String> parseArgs(String... args) {
        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if (!arg.startsWith("--")) {
                System.out.println("Невідомий аргумент: " + arg);
                printUsage();
                return null;
            }
            String key = arg.substring(2);
            switch (key) {
                case "help" -> map.put(key, "");
                case "name", "surname", "birthday", "text" -> {
                    if (i + 1 >= args.length) {
                        System.out.println("Для ключа --" + key + " не задано значення");
                        return null;
                    }
                    map.put(key, args[++i]);
                }
                default -> {
                    System.out.println("Невідомий ключ: --" + key);
                    printUsage();
                    return null;
                }
            }
        }
        return map;
    }

    private String valueOrAsk(String key, String prompt) {
        String v = options.get(key);
        while (v == null || v.isBlank()) {
            System.out.print(prompt);
            v = sc.nextLine().trim();
        }
        return v;
    }

    static String greeting(String name, String surname) {
        return "Вітаю, " + name + " " + surname + "!";
    }

    static String birthdayMessage(String name, LocalDate birthday, LocalDate today) {
        if (MonthDay.from(birthday).equals(MonthDay.from(today))) {
            return "З днем народження, " + name + "!";
        }
        if (birthday.getMonth() == today.getMonth()) {
            return name + ", вітаю з днем народження в цьому місяці!";
        }
        LocalDate next = nextBirthday(birthday, today);
        long days = ChronoUnit.DAYS.between(today, next);
        return "До дня народження залишилося " + days + " днів";
    }

    static LocalDate nextBirthday(LocalDate birthday, LocalDate today) {
        LocalDate next = birthday.withYear(today.getYear());
        if (next.isBefore(today)) next = birthday.withYear(today.getYear() + 1);
        return next;
    }

    static int[] unicodeCodes(String s) {
        return s.codePoints().toArray();
    }

    static String join(int... codes) {
        StringBuilder sb = new StringBuilder();
        for (int c : codes) {
            if (!sb.isEmpty()) sb.append(' ');
            sb.append(c);
        }
        return sb.toString();
    }

    static String toHex(int... codes) {
        StringBuilder sb = new StringBuilder();
        for (int c : codes) {
            if (!sb.isEmpty()) sb.append(' ');
            sb.append(String.format("U+%04X", c));
        }
        return sb.toString();
    }

    static void printUsage() {
        System.out.println("""
                Використання: Lab6 [--name ІМ'Я] [--surname ПРІЗВИЩЕ]
                                   [--birthday ДД.ММ.РРРР] [--text РЯДОК] [--help]""");
    }

    public static void main(String[] args) {
        new Lab6(args);
    }
}
