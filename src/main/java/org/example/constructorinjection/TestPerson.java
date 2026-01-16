package org.example.constructorinjection;

import org.springframework.aop.target.AbstractPoolingTargetSource;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestPerson {
    public static void main(String[] args) {
        AbstractApplicationContext context= new ClassPathXmlApplicationContext("constructorinjection.xml");

//        Pesrson pesrson= (Pesrson) context.getBean("person");
//        pesrson.show();


        System.out.println("-----------------------------");
//        Pesrson pesrson1= (Pesrson) context.getBean("person1");
//        System.out.println(pesrson1);

        // Ambiguity Bean..
        AmbigutyProblem ambiguity=(AmbigutyProblem) context.getBean("ambiguity");
        ambiguity.add();
        context.registerShutdownHook();

    }
}
