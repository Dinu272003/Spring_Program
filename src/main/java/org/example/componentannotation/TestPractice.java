package org.example.componentannotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class TestPractice
{
    public static void main(String[] args) {
        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(ConfigClass.class);
         Practice practice=applicationContext.getBean("practice",Practice.class);
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Id::");
        int id=sc.nextInt();
        practice.setId(id);
        System.out.println("Enter First Name::");
        String fName=sc.next();
        practice.setFName(fName);
        System.out.println("Enter Last Name::");
        String lastName=sc.next();
        practice.setLName(lastName);
        System.out.println("Enter Address::");
        String address=sc.next();
        practice.setAddress(address);

        System.out.println(practice);
    }
}
