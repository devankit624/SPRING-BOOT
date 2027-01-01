package circular.dependency.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class orderservice {

    @Autowired
  private paymentservice payment;


    // orderservice(paymentservice payment){
    //     this.payment = payment;
    // }

    public void placeorder(){
        payment.pay();

        getorderdetails();

        System.out.println("Order Placed");
    }

    public static void getorderdetails(){
        System.out.println("Order 5895 done");
    }

}
