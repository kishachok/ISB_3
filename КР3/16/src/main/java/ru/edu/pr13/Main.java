package ru.edu.pr13;

import java.util.*;
import java.time.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        var lines = Files.readAllLines(Path.of(args.length>0 ? args[0] : "data/sample.csv"));
        var docs = new ArrayList<Document>();
        for (String line : lines.stream().skip(1).toList()) {
            if (line.isBlank()) continue;
            String[] a = line.split(";",-1);
            try {
                if (a.length!=3) throw new IllegalArgumentException();
                docs.add(new Document(a[0],Integer.parseInt(a[1]),a[2]));
            } catch (IllegalArgumentException ex) { docs.add(new Document(a[0],-1,"")); }
        }
        var batch = new BatchProcessor(new DocumentProcessor());
        for (int n : new int[]{1,4}) {
            long start = System.nanoTime();
            var result = batch.processAll(docs,n);
            System.out.printf("%d threads: %.2f ms %s%n",n,(System.nanoTime()-start)/1e6,result);
        }
    }
}
