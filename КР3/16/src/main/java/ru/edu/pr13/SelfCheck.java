package ru.edu.pr13;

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
        var batch = new BatchProcessor(new DocumentProcessor());
        var docs = List.of(new Document("A",35,"PDF"),new Document("B",-1,"TXT"),
                new Document("C",36,"TXT"),new Document("B",-1,"TXT"));
        for (int n : new int[]{1,8}) {
            var r = batch.processAll(docs,n);
            check(n+" success",r.successCount()==2);
            check(n+" 35/36",r.largeCount()==1);
            check(n+" duplicate errors",r.errors().size()==2);
        }
        rejects("pool 0",()->batch.processAll(docs,0));
        rejects("pool 9",()->batch.processAll(docs,9));
        check("empty",batch.processAll(List.of(),2).successCount()==0);
    }
}
