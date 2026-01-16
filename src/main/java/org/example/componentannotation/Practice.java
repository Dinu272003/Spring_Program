package org.example.componentannotation;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Practice {

    private int id;
    private String fName;
    private String lName;
    private String address;

    @Override
    public String toString() {
        return this.getId()+"::"+this.getFName()+"::"+ this.getLName()+"::"+this.getAddress();

    }
}
