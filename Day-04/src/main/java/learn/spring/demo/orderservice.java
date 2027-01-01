package learn.spring.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class orderservice {

    private paymentservice payservice;

    @Autowired
    public orderservice(paymentservice payservice){
        this.payservice = payservice;
    }
    public void placeorder(){
        payservice.payment();
        System.out.println("Order Placed");
    }
    

}
