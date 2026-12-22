package ru.edu.pr11;

public class BonusCalculator {
    static final double MAX_BONUS = 35000;
    static final double KPI_THRESHOLD = 80;

    public double calculate(EmployeePerformance p) {
        if (p == null || !Double.isFinite(p.salary()) || !Double.isFinite(p.kpiPercent())
                || p.salary() < 0 || p.kpiPercent() < 0 || p.rating() < 0
                || p.rating() > 5 || p.years() < 0)
            throw new IllegalArgumentException("Invalid performance data");
        double rate = p.kpiPercent() >= KPI_THRESHOLD ? 0.15 : 0.05;
        if (p.rating() == 5) rate += 0.05;
        if (p.years() > 5) rate += 0.02;
        return Math.min(MAX_BONUS,p.salary() * rate);
    }
}
