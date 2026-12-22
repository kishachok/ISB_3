package ru.edu.pr12;

public class InternalChannel implements NotificationChannel {
    public boolean supports(NotificationRequest r) {
        return r.recipient()!=null && r.recipient().matches("\\S+");
    }

    public NotificationResult send(NotificationRequest r) {
        return new NotificationResult(true,"INTERNAL");
    }
}
