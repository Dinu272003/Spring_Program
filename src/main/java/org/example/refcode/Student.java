package org.example.refcode;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private String name;
    private String lastName;

    private Address address;

    @Override
    public String toString() {
        return "Student{" +
                "name::" + name + "\n" +
                "lastName::" + lastName + "\n" +
                "address::" + address +
                '}';
    }





}
