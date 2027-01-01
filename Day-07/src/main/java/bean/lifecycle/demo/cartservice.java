package bean.lifecycle.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class cartservice implements InitializingBean{

    Map<Integer,String> map;

    cartservice(){
        map = new HashMap<>();
    }

    public void afterPropertiesSet(){
        System.out.println("Bean is Ready");
        map.put(1,"Alpha");
        map.put(2, "Spring");
    }

    public String getValue(int key){
        return map.get(key);
    }
    
}
