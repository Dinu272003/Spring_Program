package org.example.componentannotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class TestLaptop {
    public static void main(String[] args) {

//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter laptop id::");
//        int id=sc.nextInt();
//        System.out.println("Enter Laptop Company::");
//        String comp=sc.next();
//        System.out.println("Enter Price::");
//        double price=sc.nextDouble();


        ApplicationContext applicationContext= new ClassPathXmlApplicationContext("annotation.xml");
       Laptop laptop= applicationContext.getBean("laptop",Laptop.class);
//        Laptop laptop1=applicationContext.getBean("laptop",Laptop.class);

//       laptop.setLaptopId(id);
//       laptop.setName(comp);
//       laptop.setPrice(price);

        System.out.println(laptop);
//        System.out.println(laptop.hashCode());
//        System.out.println(laptop1.hashCode());
    }
}
