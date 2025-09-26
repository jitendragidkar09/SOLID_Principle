package com.solidprinciple.beforedip;

class NotificationService {
    private EmailSender emailSender = new EmailSender(); // direct dependency

    public void notifyUser(String user, String message) {
        emailSender.send(user, message);
    }
}
