package ru.edu.pr02;
public class SelfCheck {
    public static void main(String[] args) {
        boolean ok = false;
        // вариант 4: норма дня DAY_NORM, поэтому в строке переработка на 1 и 2 часа больше нормы
        try { ok = (TimesheetAnalyzer.total(new int[]{8,8,8,8,8}) == 40 && TimesheetAnalyzer.overtimeDays(new int[]{TimesheetAnalyzer.DAY_NORM + 1,8,7,TimesheetAnalyzer.DAY_NORM + 2,8}) == 2); } catch (Exception e) { System.out.println("FAIL exception " + e.getMessage()); }
        System.out.println(ok ? "PASS" : "FAIL  complete TODO methods");
    }
}
