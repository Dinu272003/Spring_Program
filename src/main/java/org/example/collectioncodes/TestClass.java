package org.example.collectioncodes;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestClass {
    public static void main(String[] args) {
//        ApplicationContext applicationContext= new ClassPathXmlApplicationContext("collectionconfig.xml");
//       Emp emp1= (Emp) applicationContext.getBean("emp1");
//        System.out.println(emp1);

        //use for call init and destroy method..
//        AbstractApplicationContext applicationContext=new ClassPathXmlApplicationContext("collectionconfig.xml");
//        Emp emp= (Emp) applicationContext.getBean("emp1");
//        System.out.println(emp);
//        applicationContext.registerShutdownHook();

        // Call Interface Benas..
//        AbstractApplicationContext applicationContext=new ClassPathXmlApplicationContext("collectionconfig.xml");
//        ImplementsIntializeAndDisposaBean implemneted= (ImplementsIntializeAndDisposaBean) applicationContext.getBean("interface");
//        System.out.println(implemneted);
//        applicationContext.registerShutdownHook();

        // Test Dinesh CLASS
       ApplicationContext applicationContext= new ClassPathXmlApplicationContext("collectionconfig.xml");
        Dinesh dinesh=applicationContext.getBean("dinesh", Dinesh.class);
        System.out.println(dinesh);
//        System.out.println(dinesh.getFirendContact());

    }
}
