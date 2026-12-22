package ru.edu.pr12;

public class EmailChannel implements NotificationChannel {
    public boolean supports(NotificationRequest r) {
        return r.recipient()!=null && r.recipient().matches("[^@\\s]+@[^@\\s]+[.][^@\\s]+");
    }

    public NotificationResult send(NotificationRequest r) {
        return new NotificationResult(true,"EMAIL");
    }
}
