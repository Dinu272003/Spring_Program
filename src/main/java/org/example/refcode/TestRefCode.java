package org.example.refcode;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestRefCode {
    public static void main(String[] args) {
        ApplicationContext applicationContext= new ClassPathXmlApplicationContext("refcode.xml");
           Student student= (Student) applicationContext.getBean("studentInfo");
        System.out.println(student);
        System.out.println(student.getAddress().getVillageName());
        System.out.println(student.getAddress().getSubDistName());
        System.out.println(student.getAddress().getDistName());

    }
}
