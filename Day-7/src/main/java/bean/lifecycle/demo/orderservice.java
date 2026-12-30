package bean.lifecycle.demo;

import org.springframework.stereotype.Component;

@Component
public class orderservice {

    payment pay;

    orderservice(payment  pay){
        this.pay = pay;
    }

    public void placeeorder(){
        System.out.println("Order Placed");

        pay.makepayment();
    }
    
}
