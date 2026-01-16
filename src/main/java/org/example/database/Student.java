package org.example.database;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class Student {

    private int id;
    private String fName;
    private String lName;
    private String address;

    public Student(){}

    public Student(int id,String fName,String lName,String address){
        this.id=id;
        this.fName=fName;
        this.lName=lName;
        this.address=address;

    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", fName='" + fName + '\'' +
                ", lName='" + lName + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}


