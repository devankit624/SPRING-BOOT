package bean.scope.demo;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")

public class orderservice {

    pymentservice payment;

    orderservice(@Lazy pymentservice  payment){
        this.payment = payment;

        payment.pay();
    }

    public void placeorder(){
         payment.pay();
        System.out.println("Order Placed");
    }

    orderservice(){
        System.out.println("Order Service Created");

    }
    
}
