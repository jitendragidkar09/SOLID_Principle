package com.solidprinciple.afterocp;

public class Test {
    public static void main(String[] args) {
        SMSNotification smsNotification = new SMSNotification();
        smsNotification.send();
        EmailNotification emailNotification=new EmailNotification();
        emailNotification.send();
    }
}
