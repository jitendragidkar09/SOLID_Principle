package com.solidprinciple.afterdip;

public class NotificationService {
    private final MessageSender sender;

    // Constructor injection: inject the abstraction
    public NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String user, String message) {
        sender.send(user, message);
    }
}