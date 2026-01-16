package org.example.useannotation;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("org.example.useannotation")
public class ConfigClass {

    @Bean
    public Student getStudent(){
        Student student=new Student();
        return student;
    }



}
