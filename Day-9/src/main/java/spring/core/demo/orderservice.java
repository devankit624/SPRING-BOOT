package spring.core.demo;

import org.springframework.stereotype.Component;

@Component
public class orderservice {
    paymentservice payment;

    orderservice(paymentservice payment){
        this.payment = payment;
    }

    public void placeorder(){
        payment.pay();
        System.out.println("Order Placed");
    }
}
