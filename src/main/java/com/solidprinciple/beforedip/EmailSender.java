package com.solidprinciple.beforedip;

class EmailSender {
    public void send(String to, String body) {
        System.out.println("Sending email to " + to + ": " + body);
    }
}
