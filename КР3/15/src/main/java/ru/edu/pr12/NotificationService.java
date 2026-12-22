package ru.edu.pr12;

public class NotificationService {
    private final ChannelFactory factory;
    private static final ChannelType BACKUP = ChannelType.INTERNAL;
    public NotificationService(ChannelFactory factory) { this.factory = factory; }

    public NotificationResult notify(NotificationRequest r) {
        if (r==null || r.type()==null || r.message()==null || r.message().isBlank())
            return new NotificationResult(false,"Invalid request");
        var channel = factory.get(r.type());
        if (!channel.supports(r)) return new NotificationResult(false,"Invalid recipient");
        var result = channel.send(r);
        if (result.success() || r.type()==BACKUP) return result;
        var reserve = factory.get(BACKUP);
        var retry = new NotificationRequest(BACKUP,r.recipient(),r.message());
        if (!reserve.supports(retry)) return result;
        return reserve.send(retry);
    }
}
