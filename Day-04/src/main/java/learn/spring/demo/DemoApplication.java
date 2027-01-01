package learn.spring.demo;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Example: Retrieve a bean from the context
        // MyService service = context.getBean(MyService.class);
        // service.doSomething();


		orderservice order = context.getBean(orderservice.class);
		paymentservice pay = context.getBean(paymentservice.class);
		order.placeorder();
		pay.payment();

        paymentservice makepayment = context.getBean(paymentservice.class);
            makepayment.payment();
        
    }
}
