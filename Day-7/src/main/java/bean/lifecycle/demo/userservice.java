package bean.lifecycle.demo;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.stereotype.Component;

@Component("userBean")
public class userservice implements BeanNameAware {
    public void service(){
        System.out.println("User Service Called");
    }

    @Override
    public void setBeanName(String name){
        System.out.println("Bean name" + name);
    }
}
