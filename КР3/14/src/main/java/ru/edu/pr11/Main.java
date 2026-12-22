package ru.edu.pr11;

import java.util.*;
import java.time.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var lines = Files.readAllLines(Path.of(args.length>0 ? args[0] : "data/sample.csv"));
        var calc = new BonusCalculator();
        for (String line : lines.stream().skip(1).toList()) {
            try {
                String[] a = line.split(";",-1);
                if (a.length!=4) throw new IllegalArgumentException("Expected 4 fields");
                var p = new EmployeePerformance(Double.parseDouble(a[0]), Double.parseDouble(a[1]),
                        Integer.parseInt(a[2]), Integer.parseInt(a[3]));
                System.out.printf("%s -> %.2f%n",line,calc.calculate(p));
            } catch (IllegalArgumentException e) { System.out.println(line+" -> "+e.getMessage()); }
        }
    }
}
