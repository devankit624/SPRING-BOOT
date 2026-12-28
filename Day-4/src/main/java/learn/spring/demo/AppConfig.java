package learn.spring.demo;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;


@Configuration
@ComponentScan("learn.spring.demo")
public class AppConfig {


    @Bean
    public paymentservice createpayment(){
        return new paymentservice();
    }
}
