package ru.edu.pr13;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class BatchResult {
    static final int LARGE_KB = 35;
    private final AtomicInteger success = new AtomicInteger();
    private final AtomicInteger large = new AtomicInteger();
    private final ConcurrentMap<String,String> errors = new ConcurrentHashMap<>();

    public void registerSuccess(Document d) {
        success.incrementAndGet();
        if (d.sizeKb()>LARGE_KB) large.incrementAndGet();
    }
    public void registerError(String id,String msg) { errors.put(id,msg); }
    public int successCount() { return success.get(); }
    public int largeCount() { return large.get(); }
    public ConcurrentMap<String,String> errors() { return new ConcurrentHashMap<>(errors); }
    public String toString() {
        return "ok="+successCount()+" large="+largeCount()+" errors="+errors;
    }
}
