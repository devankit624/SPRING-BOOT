package com.example.demo.controllers;

import com.example.demo.controllers.notification.emailservice;
import com.example.demo.controllers.notification.notification;
import com.example.demo.controllers.notification.smsnotification;

public class orderservice {

    notification notify;
    

    public orderservice(){
        
    }
    public void placeorder(){
        System.out.println("Order Placed");
        notify.sendnotification();
    }

    public void setnotification(notification notify){
        this.notify = notify;
    }
    
}
