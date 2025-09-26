package com.solidprinciple.beforeocp;

public class Test {
    public static void main(String[] args) {
        NotificationBeforeOCP notificationBeforeOCP = new NotificationBeforeOCP();
        notificationBeforeOCP.send("SMS");
        notificationBeforeOCP.send("EMAIL");
    }
}
