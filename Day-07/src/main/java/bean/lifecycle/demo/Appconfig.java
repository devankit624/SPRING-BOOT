package bean.lifecycle.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class Appconfig {

    public void demo(){
        System.out.println("AppConfig Done");
    }
    
}
