package ru.edu.pr02;

import java.util.Scanner;

public class TimesheetAnalyzer {
    public static final int DAYS = 5;          // рабочих дней в неделе
    public static final int MIN_HOURS = 0;
    public static final int MAX_HOURS = 16;
    // вариант 4: норма часов в день больше на 25% (8 * 1.25 = 10)
    public static final int DAY_NORM = 10;
    public static final int WEEK_NORM = 40;

    public static int[] parseHours(String line) {
        if (line == null || line.trim().isEmpty()) {
            throw new IllegalArgumentException("строка пустая, нужно " + DAYS + " значений");
        }
        String[] parts = line.split(";", -1);
        if (parts.length != DAYS) {
            throw new IllegalArgumentException("нужно " + DAYS + " значений, получено " + parts.length);
        }
        int[] hours = new int[DAYS];
        for (int i = 0; i < DAYS; i++) {
            hours[i] = parseOne(parts[i], i + 1);
        }
        return hours;
    }

    // перевод одного элемента в число и проверка диапазона
    private static int parseOne(String part, int position) {
        String value = part.trim();
        if (value.isEmpty()) {
            throw new IllegalArgumentException("позиция " + position + ": пустое значение");
        }
        int hours;
        try {
            hours = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("позиция " + position + ": \"" + value + "\" не целое число");
        }
        if (hours < MIN_HOURS || hours > MAX_HOURS) {
            throw new IllegalArgumentException("позиция " + position + ": значение " + hours + " вне диапазона " + MIN_HOURS + ".." + MAX_HOURS);
        }
        return hours;
    }

    public static int total(int[] hours) {
        int sum = 0;
        for (int i = 0; i < hours.length; i++) {
            sum = sum + hours[i];
        }
        return sum;
    }

    public static double average(int[] hours) {
        if (hours.length == 0) {
            return 0.0;
        }
        return (double) total(hours) / hours.length;
    }

    public static int overtimeDays(int[] hours) {
        int count = 0;
        for (int i = 0; i < hours.length; i++) {
            if (hours[i] > DAY_NORM) {
                count++;
            }
        }
        return count;
    }

    public static int weeklyOvertime(int[] hours) {
        int over = total(hours) - WEEK_NORM;
        if (over < 0) {
            return 0;
        }
        return over;
    }

    // отчёт по строке табеля или сообщение об ошибке
    public static String report(String line) {
        try {
            int[] hours = parseHours(line);
            String text = "Часы по дням:";
            for (int i = 0; i < hours.length; i++) {
                text = text + " " + hours[i];
            }
            text = text + "\nСумма часов: " + total(hours);
            text = text + "\nСреднее в день: " + average(hours);
            text = text + "\nДней с переработкой: " + overtimeDays(hours);
            text = text + "\nНедельная переработка: " + weeklyOvertime(hours);
            return text;
        } catch (IllegalArgumentException e) {
            return "Табель некорректен: " + e.getMessage();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите часы за 5 дней через точку с запятой:");
        String line = scanner.nextLine();
        System.out.println(report(line));
    }
}
