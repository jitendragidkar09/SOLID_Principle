package com.solidprinciple.afterdip;

public class Main {
    public static void main(String[] args) {
        MessageSender email = new EmailSender();
        NotificationService emailService = new NotificationService(email);
        emailService.notifyUser("alice@example.com", "Welcome!");

        MessageSender sms = new SmsSender();
        NotificationService smsService = new NotificationService(sms);
        smsService.notifyUser("+15551234567", "Welcome via SMS!");
    }
}
