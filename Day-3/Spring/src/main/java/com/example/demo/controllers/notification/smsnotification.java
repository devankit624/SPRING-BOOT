package com.example.demo.controllers.notification;

public class smsnotification implements notification {
    @Override
    public void sendnotification(){
        System.out.println("Sms notification sent");
    }
}
