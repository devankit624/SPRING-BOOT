package xml.config.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);

        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("bean.xml")) {
            orderservice order = context.getBean("orderService", orderservice.class);
            order.placeorder();
        }
    }

}
