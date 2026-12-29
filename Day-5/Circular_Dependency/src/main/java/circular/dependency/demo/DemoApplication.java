package circular.dependency.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoApplication {

	public static void main(String[] args) {
		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {
			

			orderservice order = context.getBean(orderservice.class);
			order.placeorder();
		}
	}

}
