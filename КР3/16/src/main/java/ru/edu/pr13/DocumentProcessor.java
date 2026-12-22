package ru.edu.pr13;

public class DocumentProcessor {
    public ProcessingResult process(Document d) {
        if (d==null || d.id()==null || d.id().isBlank() || d.sizeKb()<0
                || d.type()==null || d.type().isBlank())
            throw new IllegalArgumentException("Invalid document");
        try { Thread.sleep(25); } // имитация задержки чтения
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
        long x = (long)d.id().hashCode()*31+d.sizeKb();
        return new ProcessingResult(d.id(),x);
    }
}
