package ru.edu.pr12;

public class PushChannel implements NotificationChannel {
    public boolean supports(NotificationRequest r) {
        return r.recipient()!=null && r.recipient().matches("dev-[a-zA-Z0-9]+");
    }

    public NotificationResult send(NotificationRequest r) {
        return new NotificationResult(true,"PUSH");
    }
}
