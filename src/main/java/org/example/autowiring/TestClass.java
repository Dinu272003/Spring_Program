package org.example.autowiring;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestClass {
    public static void main(String[] args) {
        AbstractApplicationContext applicationContext= new ClassPathXmlApplicationContext("autowiring.xml");

      Emp emp1=  applicationContext.getBean("emp1",Emp.class);
        System.out.println(emp1);

//      Emp emp2=applicationContext.getBean("emp2",Emp.class);
//      System.out.println(emp2);
    }
}
