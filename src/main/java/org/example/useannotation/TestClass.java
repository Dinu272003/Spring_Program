package org.example.useannotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class TestClass {
    public static void main(String[] args) {

        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(ConfigClass.class);
        Student student=applicationContext.getBean("getStudent", Student.class);
        System.out.println(student);
        student.show();
    }
}
