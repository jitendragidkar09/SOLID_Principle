package com.solidprinciple.afterocp;

public class EmailNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Sending Notification by an E-mail..");
    }
}
