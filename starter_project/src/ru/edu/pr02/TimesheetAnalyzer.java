package ru.edu.pr02;

public class TimesheetAnalyzer {
    public static int[] parseHours(String line) {
        // TODO 1  Ровно 5 значений, каждое 0..16
        if (line == null) {
            return null;
        }
        String[] parts = line.split(";");
        if (parts.length != 5) {
            return null;
        }
        int[] hours = new int[5];
        for (int i = 0; i < parts.length; i++) {
            int value;
            try {
                value = Integer.parseInt(parts[i].trim());
            } catch (NumberFormatException e) {
                return null;
            }
            if (value < 0 || value > 16) {
                return null;
            }
            hours[i] = value;
        }
        return hours;
    }

    public static int total(int[] hours) { // TODO 2
        int sum = 0;
        for (int i = 0; i < hours.length; i++) {
            sum = sum + hours[i];
        }
        return sum;
    }

    public static double average(int[] hours) { // TODO 3
        if (hours.length == 0) {
            return 0.0;
        }
        return (double) total(hours) / hours.length;
    }

    public static int overtimeDays(int[] hours) { // TODO 4
        int count = 0;
        for (int i = 0; i < hours.length; i++) {
            if (hours[i] > 8) {
                count++;
            }
        }
        return count;
    }

    public static int weeklyOvertime(int[] hours) { // TODO 5
        // норма недели 5 * 8 = 40 часов
        int over = total(hours) - 40;
        if (over < 0) {
            return 0;
        }
        return over;
    }
}
