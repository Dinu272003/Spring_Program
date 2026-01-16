package org.example.useannotation;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class Student {
    private int id;
    private String fName;
    private String lName;
    private double fess;

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fName='" + fName + '\'' +
                ", lName='" + lName + '\'' +
                ", fess=" + fess +
                '}';
    }

    public void show(){
        System.out.println("Student Show Method...");
    }

}
