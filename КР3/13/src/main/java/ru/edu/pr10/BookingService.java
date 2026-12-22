package ru.edu.pr10;

import java.time.*;

public class BookingService {
    static final Duration BUFFER = Duration.ofMinutes(35);
    static final Duration MIN = Duration.ofMinutes(15), MAX = Duration.ofHours(8);
    private final BookingRepository repo;
    public BookingService(BookingRepository repo) { this.repo = repo; }

    public Booking book(String id, String room, LocalDateTime start, LocalDateTime end, LocalDateTime now) {
        if (id==null || id.isBlank() || now==null || start==null || start.isBefore(now))
            throw new IllegalArgumentException("Invalid id or time in the past");
        if (!isAvailable(room,start,end)) throw new IllegalArgumentException("Room busy or buffer too short");
        Booking b = new Booking(id,room,start,end);
        repo.save(b);
        return b;
    }

    public boolean isAvailable(String room, LocalDateTime start, LocalDateTime end) {
        if (room==null || room.isBlank() || start==null || end==null)
            throw new IllegalArgumentException("Missing room or date");
        Duration d = Duration.between(start,end);
        if (d.compareTo(MIN)<0 || d.compareTo(MAX)>0)
            throw new IllegalArgumentException("Duration outside 15..480 min");
        return repo.findByRoom(room).stream().noneMatch(b -> overlaps(b,start,end));
    }

    boolean overlaps(Booking b, LocalDateTime start, LocalDateTime end) {
        return Duration.between(b.end(),start).compareTo(BUFFER)<0
            && Duration.between(end,b.start()).compareTo(BUFFER)<0;
    }
}
