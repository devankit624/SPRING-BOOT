package bean.lifecycle.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		try (ConfigurableApplicationContext context = new AnnotationConfigApplicationContext(Appconfig.class)) {


			// orderservice order = context.getBean(orderservice.class);
			// order.placeeorder();

			// Appconfig config = context.getBean(Appconfig.class);
			// 	config.demo();
			

			cartservice cart = context.getBean(cartservice.class);

			cart.afterPropertiesSet();

      }

	}

}
