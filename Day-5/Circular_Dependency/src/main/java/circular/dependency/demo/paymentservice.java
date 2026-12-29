package circular.dependency.demo;

import org.springframework.stereotype.Component;

@Component
public class paymentservice {

    orderservice order;

    paymentservice(orderservice order){
        this.order = order;

        
    }
    public static void pay(){
        System.out.println("Payment done");

        // orderservice.getorderdetails();
    }
}
