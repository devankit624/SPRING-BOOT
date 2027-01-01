package bean.scope.demo;

import org.springframework.context.annotation.Lazy;

@Lazy
public class pymentservice {
    

    public void pay(){
        System.out.println("Payment Done");
    }
}
