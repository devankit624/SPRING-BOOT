package spring.core.demo;

import org.springframework.stereotype.Component;

@Component
public class paymentservice {
    public void pay(){
        System.out.println("Payment Done");
    }
}
