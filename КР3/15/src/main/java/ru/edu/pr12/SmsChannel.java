package ru.edu.pr12;

public class SmsChannel implements NotificationChannel {
    static final int LIMIT = 35;
    public boolean supports(NotificationRequest r) {
        return r.recipient()!=null && r.recipient().matches("[+][1-9][0-9]{9,14}");
    }

    public NotificationResult send(NotificationRequest r) {
        if (r.message().codePointCount(0,r.message().length()) > LIMIT)
            return new NotificationResult(false,"SMS length exceeded");
        return new NotificationResult(true,"SMS");
    }
}
