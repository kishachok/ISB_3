package ru.edu.pr10;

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
        var repo = new BookingRepository();
        var s = new BookingService(repo);
        var t = LocalDate.of(2026,10,1).atTime(23,50);
        var e = t.plusMinutes(15);
        check("midnight and minimum",s.book("1","A",t,e,t).duration().toMinutes()==15);
        check("touch",!s.isAvailable("A",e,e.plusHours(1)));
        check("overlap",!s.isAvailable("A",t,e));
        check("34 min",!s.isAvailable("A",e.plusMinutes(34),e.plusHours(1)));
        check("35 min",s.isAvailable("A",e.plusMinutes(35),e.plusHours(1)));
        check("earlier",s.isAvailable("A",t.minusHours(1),t.minusMinutes(35)));
        check("other room 8h",s.isAvailable("B",t,t.plusHours(8)));
        rejects("14 min",()->s.isAvailable("A",t,t.plusMinutes(14)));
        rejects("481 min",()->s.isAvailable("A",t,t.plusMinutes(481)));
        rejects("past",()->s.book("2","A",t,e,e));
        rejects("null",()->s.isAvailable(null,t,e));
        check("no side effects",repo.findByRoom("A").size()==1);
    }
}
