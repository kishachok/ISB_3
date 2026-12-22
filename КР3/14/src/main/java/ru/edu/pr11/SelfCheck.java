package ru.edu.pr11;

import java.util.*;
import java.time.*;
import java.nio.file.*;

public class SelfCheck {
    static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS " + name);
    }
    static void rejects(String name, Runnable action) {
        try { action.run(); }
        catch (IllegalArgumentException ex) { check(name,true); return; }
        throw new AssertionError(name);
    }
    public static void main(String[] args) {
        var calc = new BonusCalculator();
        check("79.99",calc.calculate(new EmployeePerformance(100000,79.99,4,2))==5000);
        check("80",calc.calculate(new EmployeePerformance(100000,80,4,2))==15000);
        check("cap",calc.calculate(new EmployeePerformance(800000,0,4,2))==35000);
        rejects("negative",()->calc.calculate(new EmployeePerformance(1,-1,4,2)));
        rejects("missing",()->calc.calculate(null));
    }
}
