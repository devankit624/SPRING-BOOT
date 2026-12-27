package com.example.demo.controllers.notification;

public class emailservice implements notification {
    @Override
    public void sendnotification(){
        System.out.println("Email notification sent");
    }
}
