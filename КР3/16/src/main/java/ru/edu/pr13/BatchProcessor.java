package ru.edu.pr13;

import java.util.*;
import java.util.concurrent.*;

public class BatchProcessor {
    private final DocumentProcessor processor;
    public BatchProcessor(DocumentProcessor processor) { this.processor = processor; }

    public BatchResult processAll(List<Document> docs,int poolSize) {
        if (docs==null || poolSize<1 || poolSize>8)
            throw new IllegalArgumentException("Expected list and 1..8 threads");
        var result = new BatchResult();
        var pool = Executors.newFixedThreadPool(poolSize);
        try {
            List<Callable<ProcessingResult>> jobs = new ArrayList<>();
            for (Document d : docs) jobs.add(() -> processor.process(d));
            List<Future<ProcessingResult>> futures = pool.invokeAll(jobs);
            for (int i=0;i<futures.size();i++) {
                Document d = docs.get(i);
                try {
                    futures.get(i).get();
                    result.registerSuccess(d);
                } catch (ExecutionException ex) {
                    String id = d==null ? "null" : d.id();
                    result.registerError((i+1)+":"+id,ex.getCause().toString());
                }
            }
            return result;
        } catch (InterruptedException ex) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Batch interrupted",ex);
        } finally {
            pool.shutdown();
        }
    }
}
