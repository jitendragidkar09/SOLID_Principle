package com.solidprinciple.afterdip;

public class EmailSender implements MessageSender {
    @Override
    public void send(String to, String body) {
        System.out.println("Sending email to " + to + ": " + body);
    }
}