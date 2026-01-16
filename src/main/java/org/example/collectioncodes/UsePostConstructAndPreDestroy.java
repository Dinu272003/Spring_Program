package org.example.collectioncodes;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UsePostConstructAndPreDestroy {
    public static void main(String[] args) {

        AbstractApplicationContext applicationContext=new ClassPathXmlApplicationContext("collectionconfig.xml");
       Pepsi pepsi= (Pepsi) applicationContext.getBean("annotation");
        System.out.println(pepsi);
        applicationContext.registerShutdownHook();
    }
}
