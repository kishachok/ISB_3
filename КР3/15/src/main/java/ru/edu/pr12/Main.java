package ru.edu.pr12;

import java.util.*;
import java.time.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var lines = Files.readAllLines(Path.of(args.length>0 ? args[0] : "data/sample.csv"));
        var service = new NotificationService(new ChannelFactory());
        for (String line : lines.stream().skip(1).toList()) {
            if (line.isBlank()) continue;
            try {
                String[] a = line.split(";",3);
                if (a.length!=3) throw new IllegalArgumentException("Expected 3 fields");
                var r = new NotificationRequest(ChannelType.valueOf(a[0]),a[1],a[2]);
                System.out.println(a[0]+" -> "+service.notify(r));
            } catch (IllegalArgumentException ex) { System.out.println(ex.getMessage()); }
        }
    }
}
