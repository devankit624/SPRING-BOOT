package bean.lifecycle.demo;

import org.springframework.stereotype.Component;

@Component
public class payment {

    public static void makepayment(){
        System.out.println("Payment Done");
    }
    
}
