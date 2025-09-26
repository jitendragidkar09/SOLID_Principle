package com.solidprinciple.beforeocp;

public class NotificationBeforeOCP {
    public void send(String type){
        if(type.equals("SMS")){
            System.out.println("Sending notification by SMS..");
        }else if(type.equals("EMAIL")){
            System.out.println("Sending notication by E-MAIL");
        }
    }
}
