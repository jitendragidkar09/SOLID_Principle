package com.solidprinciple.afterocp;

public class SMSNotification implements Notification{
    @Override
    public void send() {
        System.out.println("Sending notification by SMS");
    }
}
