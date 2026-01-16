package org.example.javaconfig;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestDemo {
    public static void main(String[] args) {
        ApplicationContext applicationContext=new AnnotationConfigApplicationContext(ConfigClass.class);
       Student student= applicationContext.getBean("student", Student.class);
       student.show();

      Emp emp1= applicationContext.getBean("emp",Emp.class);
      emp1.empMethod();
    }
}
