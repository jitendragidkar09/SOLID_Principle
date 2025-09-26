package com.solidprinciple.afterdip;

public class SmsSender implements MessageSender {
    @Override
    public void send(String to, String body) {
        System.out.println("Sending SMS to " + to + ": " + body);
    }
}
