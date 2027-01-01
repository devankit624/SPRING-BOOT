package bean.scope.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoApplication {

	public static void main(String[] args) {
		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)) {
			
			

			orderservice order = context.getBean(orderservice.class);
			order.placeorder(); 
			// orderservice order2 = context.getBean(orderservice.class);


			// if(order == order2){
			// 	System.out.println("Same References");
			// }
			// else{
			// 	System.out.println("Not Same");
			// }
		}
	}

}