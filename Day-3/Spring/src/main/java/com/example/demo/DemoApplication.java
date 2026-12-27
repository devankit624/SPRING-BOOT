// In DemoApplication.java (NO CHANGES NEEDED)
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.controllers.orderservice;
import com.example.demo.controllers.notification.notification;
import com.example.demo.controllers.notification.smsnotification;


// to start Spring Server
// mvnw.cmd spring-boot:run 


@SpringBootApplication
public class DemoApplication {

	// Agar koi class ko kuch chaiye to extends karo na ki same build karo

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);

        notification notificationserive = new smsnotification();

        orderservice order = new orderservice();
        order.setnotification(notificationserive);
    }
}
