package ru.edu.pr12;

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
        var service = new NotificationService(new ChannelFactory());
        String phone = "+79990000000";
        check("35",service.notify(new NotificationRequest(ChannelType.SMS,phone,"x".repeat(35))).details().equals("SMS"));
        check("36",service.notify(new NotificationRequest(ChannelType.SMS,phone,"x".repeat(36))).details().equals("INTERNAL"));
        check("bad phone",!service.notify(new NotificationRequest(ChannelType.SMS,"00","x")).success());
        check("bad mail",!service.notify(new NotificationRequest(ChannelType.EMAIL,"a@","x")).success());
        check("email",service.notify(new NotificationRequest(ChannelType.EMAIL,"a@b.ru","x")).success());
        check("push",service.notify(new NotificationRequest(ChannelType.PUSH,"dev-42","x")).success());
        check("missing",!service.notify(null).success());
        check("blank",!service.notify(new NotificationRequest(ChannelType.INTERNAL,"u"," ")).success());
    }
}
