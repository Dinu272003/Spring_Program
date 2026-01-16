package org.example.javaconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigClass {

    @Bean(name = "student")
    public Student getBean(){
        Student student=new Student();
        return new Student();
    }

    @Bean(name = "emp")
    public Emp getConfigClass(){
        Emp emp=new Emp();
        return  new Emp();
    }


}
