package ru.edu.pr10;

import java.util.*;
import java.time.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var lines = Files.readAllLines(Path.of(args.length>0 ? args[0] : "data/sample.csv"));
        var service = new BookingService(new BookingRepository());
        var now = LocalDateTime.parse(args.length>1 ? args[1] : "2026-10-01T00:00");
        for (int i=1;i<lines.size();i++) {
            try {
                String[] a = lines.get(i).split(";",-1);
                if (a.length!=3) throw new IllegalArgumentException("Expected 3 fields");
                var b = service.book("B"+i,a[0],LocalDateTime.parse(a[1]),LocalDateTime.parse(a[2]),now);
                System.out.println(b.id()+" accepted "+b.duration());
            } catch (DateTimeException | IllegalArgumentException e) { System.out.println("B"+i+" "+e.getMessage()); }
        }
    }
}
